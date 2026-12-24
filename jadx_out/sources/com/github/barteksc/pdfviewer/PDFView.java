package com.github.barteksc.pdfviewer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.RelativeLayout;
import com.github.barteksc.pdfviewer.listener.OnDrawListener;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.github.barteksc.pdfviewer.listener.OnPageChangeListener;
import com.github.barteksc.pdfviewer.listener.OnPageScrollListener;
import com.github.barteksc.pdfviewer.listener.OnRenderListener;
import com.github.barteksc.pdfviewer.listener.OnTapListener;
import com.github.barteksc.pdfviewer.model.PagePart;
import com.github.barteksc.pdfviewer.scroll.ScrollHandle;
import com.github.barteksc.pdfviewer.source.AssetSource;
import com.github.barteksc.pdfviewer.source.ByteArraySource;
import com.github.barteksc.pdfviewer.source.DocumentSource;
import com.github.barteksc.pdfviewer.source.FileSource;
import com.github.barteksc.pdfviewer.source.InputStreamSource;
import com.github.barteksc.pdfviewer.source.UriSource;
import com.github.barteksc.pdfviewer.util.ArrayUtils;
import com.github.barteksc.pdfviewer.util.Constants;
import com.github.barteksc.pdfviewer.util.MathUtils;
import com.github.barteksc.pdfviewer.util.Util;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class PDFView extends RelativeLayout {
    public static final float DEFAULT_MAX_SCALE = 3.0f;
    public static final float DEFAULT_MID_SCALE = 1.75f;
    public static final float DEFAULT_MIN_SCALE = 1.0f;
    private static final String TAG = PDFView.class.getSimpleName();
    private AnimationManager animationManager;
    private boolean annotationRendering;
    private PaintFlagsDrawFilter antialiasFilter;
    private boolean bestQuality;
    CacheManager cacheManager;
    private int currentFilteredPage;
    private int currentPage;
    private float currentXOffset;
    private float currentYOffset;
    private Paint debugPaint;
    private DecodingAsyncTask decodingAsyncTask;
    private int defaultPage;
    private int documentPageCount;
    private DragPinchManager dragPinchManager;
    private boolean enableAntialiasing;
    private int[] filteredUserPageIndexes;
    private int[] filteredUserPages;
    private boolean isScrollHandleInit;
    private float maxZoom;
    private float midZoom;
    private float minZoom;
    private OnDrawListener onDrawAllListener;
    private OnDrawListener onDrawListener;
    private List<Integer> onDrawPagesNums;
    private OnErrorListener onErrorListener;
    private OnLoadCompleteListener onLoadCompleteListener;
    private OnPageChangeListener onPageChangeListener;
    private OnPageScrollListener onPageScrollListener;
    private OnRenderListener onRenderListener;
    private OnTapListener onTapListener;
    private float optimalPageHeight;
    private float optimalPageWidth;
    private int[] originalUserPages;
    private int pageHeight;
    private int pageWidth;
    private PagesLoader pagesLoader;
    private Paint paint;
    private PdfDocument pdfDocument;
    private PdfiumCore pdfiumCore;
    private boolean recycled;
    private boolean renderDuringScale;
    RenderingHandler renderingHandler;
    private final HandlerThread renderingHandlerThread;
    private ScrollDir scrollDir;
    private ScrollHandle scrollHandle;
    private int spacingPx;
    private State state;
    private boolean swipeVertical;
    private float zoom;

    enum ScrollDir {
        NONE,
        START,
        END
    }

    private enum State {
        DEFAULT,
        LOADED,
        SHOWN,
        ERROR
    }

    ScrollHandle getScrollHandle() {
        return this.scrollHandle;
    }

    public PDFView(Context context, AttributeSet set) {
        super(context, set);
        this.minZoom = 1.0f;
        this.midZoom = 1.75f;
        this.maxZoom = 3.0f;
        this.scrollDir = ScrollDir.NONE;
        this.currentXOffset = 0.0f;
        this.currentYOffset = 0.0f;
        this.zoom = 1.0f;
        this.recycled = true;
        this.state = State.DEFAULT;
        this.defaultPage = 0;
        this.swipeVertical = true;
        this.isScrollHandleInit = false;
        this.bestQuality = false;
        this.annotationRendering = false;
        this.renderDuringScale = false;
        this.enableAntialiasing = true;
        this.antialiasFilter = new PaintFlagsDrawFilter(0, 3);
        this.spacingPx = 0;
        this.onDrawPagesNums = new ArrayList(10);
        this.renderingHandlerThread = new HandlerThread("PDF renderer");
        if (!isInEditMode()) {
            this.cacheManager = new CacheManager();
            this.animationManager = new AnimationManager(this);
            this.dragPinchManager = new DragPinchManager(this, this.animationManager);
            this.paint = new Paint();
            this.debugPaint = new Paint();
            this.debugPaint.setStyle(Paint.Style.STROKE);
            this.pdfiumCore = new PdfiumCore(context);
            setWillNotDraw(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void load(DocumentSource docSource, String password, OnLoadCompleteListener listener, OnErrorListener onErrorListener) {
        load(docSource, password, listener, onErrorListener, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void load(DocumentSource docSource, String password, OnLoadCompleteListener onLoadCompleteListener, OnErrorListener onErrorListener, int[] userPages) {
        if (!this.recycled) {
            throw new IllegalStateException("Don't call load on a PDF View without recycling it first.");
        }
        if (userPages != null) {
            this.originalUserPages = userPages;
            this.filteredUserPages = ArrayUtils.deleteDuplicatedPages(this.originalUserPages);
            this.filteredUserPageIndexes = ArrayUtils.calculateIndexesInDuplicateArray(this.originalUserPages);
        }
        this.onLoadCompleteListener = onLoadCompleteListener;
        this.onErrorListener = onErrorListener;
        int firstPageIdx = 0;
        if (this.originalUserPages != null) {
            firstPageIdx = this.originalUserPages[0];
        }
        this.recycled = false;
        this.decodingAsyncTask = new DecodingAsyncTask(docSource, password, this, this.pdfiumCore, firstPageIdx);
        this.decodingAsyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void jumpTo(int page, boolean withAnimation) {
        float offset = -calculatePageOffset(page);
        if (this.swipeVertical) {
            if (withAnimation) {
                this.animationManager.startYAnimation(this.currentYOffset, offset);
            } else {
                moveTo(this.currentXOffset, offset);
            }
        } else if (withAnimation) {
            this.animationManager.startXAnimation(this.currentXOffset, offset);
        } else {
            moveTo(offset, this.currentYOffset);
        }
        showPage(page);
    }

    public void jumpTo(int page) {
        jumpTo(page, false);
    }

    void showPage(int pageNb) {
        if (!this.recycled) {
            int pageNb2 = determineValidPageNumberFrom(pageNb);
            this.currentPage = pageNb2;
            this.currentFilteredPage = pageNb2;
            if (this.filteredUserPageIndexes != null && pageNb2 >= 0 && pageNb2 < this.filteredUserPageIndexes.length) {
                this.currentFilteredPage = this.filteredUserPageIndexes[pageNb2];
            }
            loadPages();
            if (this.scrollHandle != null && !documentFitsView()) {
                this.scrollHandle.setPageNum(this.currentPage + 1);
            }
            if (this.onPageChangeListener != null) {
                this.onPageChangeListener.onPageChanged(this.currentPage, getPageCount());
            }
        }
    }

    public float getPositionOffset() {
        float offset;
        if (this.swipeVertical) {
            offset = (-this.currentYOffset) / (calculateDocLength() - getHeight());
        } else {
            offset = (-this.currentXOffset) / (calculateDocLength() - getWidth());
        }
        return MathUtils.limit(offset, 0.0f, 1.0f);
    }

    public void setPositionOffset(float progress, boolean moveHandle) {
        if (this.swipeVertical) {
            moveTo(this.currentXOffset, ((-calculateDocLength()) + getHeight()) * progress, moveHandle);
        } else {
            moveTo(((-calculateDocLength()) + getWidth()) * progress, this.currentYOffset, moveHandle);
        }
        loadPageByOffset();
    }

    public void setPositionOffset(float progress) {
        setPositionOffset(progress, true);
    }

    private float calculatePageOffset(int page) {
        return this.swipeVertical ? toCurrentScale((page * this.optimalPageHeight) + (this.spacingPx * page)) : toCurrentScale((page * this.optimalPageWidth) + (this.spacingPx * page));
    }

    float calculateDocLength() {
        int pageCount = getPageCount();
        return this.swipeVertical ? toCurrentScale((pageCount * this.optimalPageHeight) + ((pageCount - 1) * this.spacingPx)) : toCurrentScale((pageCount * this.optimalPageWidth) + ((pageCount - 1) * this.spacingPx));
    }

    public void stopFling() {
        this.animationManager.stopFling();
    }

    public int getPageCount() {
        return this.originalUserPages != null ? this.originalUserPages.length : this.documentPageCount;
    }

    public void enableSwipe(boolean enableSwipe) {
        this.dragPinchManager.setSwipeEnabled(enableSwipe);
    }

    public void enableDoubletap(boolean enableDoubletap) {
        this.dragPinchManager.enableDoubletap(enableDoubletap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.onPageChangeListener = onPageChangeListener;
    }

    OnPageChangeListener getOnPageChangeListener() {
        return this.onPageChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnPageScrollListener(OnPageScrollListener onPageScrollListener) {
        this.onPageScrollListener = onPageScrollListener;
    }

    OnPageScrollListener getOnPageScrollListener() {
        return this.onPageScrollListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnRenderListener(OnRenderListener onRenderListener) {
        this.onRenderListener = onRenderListener;
    }

    OnRenderListener getOnRenderListener() {
        return this.onRenderListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnTapListener(OnTapListener onTapListener) {
        this.onTapListener = onTapListener;
    }

    OnTapListener getOnTapListener() {
        return this.onTapListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnDrawListener(OnDrawListener onDrawListener) {
        this.onDrawListener = onDrawListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnDrawAllListener(OnDrawListener onDrawAllListener) {
        this.onDrawAllListener = onDrawAllListener;
    }

    public void recycle() {
        this.animationManager.stopAll();
        if (this.renderingHandler != null) {
            this.renderingHandler.stop();
            this.renderingHandler.removeMessages(1);
        }
        if (this.decodingAsyncTask != null) {
            this.decodingAsyncTask.cancel(true);
        }
        this.cacheManager.recycle();
        if (this.scrollHandle != null && this.isScrollHandleInit) {
            this.scrollHandle.destroyLayout();
        }
        if (this.pdfiumCore != null && this.pdfDocument != null) {
            this.pdfiumCore.closeDocument(this.pdfDocument);
        }
        this.renderingHandler = null;
        this.originalUserPages = null;
        this.filteredUserPages = null;
        this.filteredUserPageIndexes = null;
        this.pdfDocument = null;
        this.scrollHandle = null;
        this.isScrollHandleInit = false;
        this.currentYOffset = 0.0f;
        this.currentXOffset = 0.0f;
        this.zoom = 1.0f;
        this.recycled = true;
        this.state = State.DEFAULT;
    }

    public boolean isRecycled() {
        return this.recycled;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        this.animationManager.computeFling();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        recycle();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (!isInEditMode() && this.state == State.SHOWN) {
            this.animationManager.stopAll();
            calculateOptimalWidthAndHeight();
            if (this.swipeVertical) {
                moveTo(this.currentXOffset, -calculatePageOffset(this.currentPage));
            } else {
                moveTo(-calculatePageOffset(this.currentPage), this.currentYOffset);
            }
            loadPageByOffset();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (!isInEditMode()) {
            if (this.enableAntialiasing) {
                canvas.setDrawFilter(this.antialiasFilter);
            }
            Drawable bg = getBackground();
            if (bg == null) {
                canvas.drawColor(-1);
            } else {
                bg.draw(canvas);
            }
            if (!this.recycled && this.state == State.SHOWN) {
                float currentXOffset = this.currentXOffset;
                float currentYOffset = this.currentYOffset;
                canvas.translate(currentXOffset, currentYOffset);
                Iterator<PagePart> it = this.cacheManager.getThumbnails().iterator();
                while (it.hasNext()) {
                    drawPart(canvas, it.next());
                }
                for (PagePart part : this.cacheManager.getPageParts()) {
                    drawPart(canvas, part);
                    if (this.onDrawAllListener != null && !this.onDrawPagesNums.contains(Integer.valueOf(part.getUserPage()))) {
                        this.onDrawPagesNums.add(Integer.valueOf(part.getUserPage()));
                    }
                }
                for (Integer page : this.onDrawPagesNums) {
                    drawWithListener(canvas, page.intValue(), this.onDrawAllListener);
                }
                this.onDrawPagesNums.clear();
                drawWithListener(canvas, this.currentPage, this.onDrawListener);
                canvas.translate(-currentXOffset, -currentYOffset);
            }
        }
    }

    private void drawWithListener(Canvas canvas, int page, OnDrawListener listener) {
        float translateY;
        float translateX;
        if (listener != null) {
            if (this.swipeVertical) {
                translateX = 0.0f;
                translateY = calculatePageOffset(page);
            } else {
                translateY = 0.0f;
                translateX = calculatePageOffset(page);
            }
            canvas.translate(translateX, translateY);
            listener.onLayerDrawn(canvas, toCurrentScale(this.optimalPageWidth), toCurrentScale(this.optimalPageHeight), page);
            canvas.translate(-translateX, -translateY);
        }
    }

    private void drawPart(Canvas canvas, PagePart part) {
        RectF pageRelativeBounds = part.getPageRelativeBounds();
        Bitmap renderedBitmap = part.getRenderedBitmap();
        if (!renderedBitmap.isRecycled()) {
            float localTranslationX = 0.0f;
            float localTranslationY = 0.0f;
            if (this.swipeVertical) {
                localTranslationY = calculatePageOffset(part.getUserPage());
            } else {
                localTranslationX = calculatePageOffset(part.getUserPage());
            }
            canvas.translate(localTranslationX, localTranslationY);
            Rect srcRect = new Rect(0, 0, renderedBitmap.getWidth(), renderedBitmap.getHeight());
            float offsetX = toCurrentScale(pageRelativeBounds.left * this.optimalPageWidth);
            float offsetY = toCurrentScale(pageRelativeBounds.top * this.optimalPageHeight);
            float width = toCurrentScale(pageRelativeBounds.width() * this.optimalPageWidth);
            float height = toCurrentScale(pageRelativeBounds.height() * this.optimalPageHeight);
            RectF dstRect = new RectF((int) offsetX, (int) offsetY, (int) (offsetX + width), (int) (offsetY + height));
            float translationX = this.currentXOffset + localTranslationX;
            float translationY = this.currentYOffset + localTranslationY;
            if (dstRect.left + translationX >= getWidth() || dstRect.right + translationX <= 0.0f || dstRect.top + translationY >= getHeight() || dstRect.bottom + translationY <= 0.0f) {
                canvas.translate(-localTranslationX, -localTranslationY);
                return;
            }
            canvas.drawBitmap(renderedBitmap, srcRect, dstRect, this.paint);
            if (Constants.DEBUG_MODE) {
                this.debugPaint.setColor(part.getUserPage() % 2 == 0 ? -65536 : -16776961);
                canvas.drawRect(dstRect, this.debugPaint);
            }
            canvas.translate(-localTranslationX, -localTranslationY);
        }
    }

    public void loadPages() {
        if (this.optimalPageWidth != 0.0f && this.optimalPageHeight != 0.0f && this.renderingHandler != null) {
            this.renderingHandler.removeMessages(1);
            this.cacheManager.makeANewSet();
            this.pagesLoader.loadPages();
            redraw();
        }
    }

    void loadComplete(PdfDocument pdfDocument, int pageWidth, int pageHeight) {
        this.state = State.LOADED;
        this.documentPageCount = this.pdfiumCore.getPageCount(pdfDocument);
        this.pdfDocument = pdfDocument;
        this.pageWidth = pageWidth;
        this.pageHeight = pageHeight;
        calculateOptimalWidthAndHeight();
        this.pagesLoader = new PagesLoader(this);
        if (!this.renderingHandlerThread.isAlive()) {
            this.renderingHandlerThread.start();
        }
        this.renderingHandler = new RenderingHandler(this.renderingHandlerThread.getLooper(), this, this.pdfiumCore, pdfDocument);
        this.renderingHandler.start();
        if (this.scrollHandle != null) {
            this.scrollHandle.setupLayout(this);
            this.isScrollHandleInit = true;
        }
        if (this.onLoadCompleteListener != null) {
            this.onLoadCompleteListener.loadComplete(this.documentPageCount);
        }
        jumpTo(this.defaultPage, false);
    }

    void loadError(Throwable t) {
        this.state = State.ERROR;
        recycle();
        invalidate();
        if (this.onErrorListener != null) {
            this.onErrorListener.onError(t);
        } else {
            Log.e("PDFView", "load pdf error", t);
        }
    }

    void redraw() {
        invalidate();
    }

    public void onBitmapRendered(PagePart part) {
        if (this.state == State.LOADED) {
            this.state = State.SHOWN;
            if (this.onRenderListener != null) {
                this.onRenderListener.onInitiallyRendered(getPageCount(), this.optimalPageWidth, this.optimalPageHeight);
            }
        }
        if (part.isThumbnail()) {
            this.cacheManager.cacheThumbnail(part);
        } else {
            this.cacheManager.cachePart(part);
        }
        redraw();
    }

    private int determineValidPageNumberFrom(int userPage) {
        if (userPage <= 0) {
            return 0;
        }
        if (this.originalUserPages != null) {
            if (userPage >= this.originalUserPages.length) {
                return this.originalUserPages.length - 1;
            }
            return userPage;
        }
        if (userPage >= this.documentPageCount) {
            return this.documentPageCount - 1;
        }
        return userPage;
    }

    private float calculateCenterOffsetForPage(int pageNb) {
        if (this.swipeVertical) {
            float imageY = -((pageNb * this.optimalPageHeight) + (this.spacingPx * pageNb));
            return imageY + ((getHeight() / 2) - (this.optimalPageHeight / 2.0f));
        }
        float imageX = -((pageNb * this.optimalPageWidth) + (this.spacingPx * pageNb));
        return imageX + ((getWidth() / 2) - (this.optimalPageWidth / 2.0f));
    }

    private void calculateOptimalWidthAndHeight() {
        if (this.state != State.DEFAULT && getWidth() != 0) {
            float maxWidth = getWidth();
            float maxHeight = getHeight();
            float w = this.pageWidth;
            float ratio = w / this.pageHeight;
            float w2 = maxWidth;
            float h = (float) Math.floor(maxWidth / ratio);
            if (h > maxHeight) {
                h = maxHeight;
                w2 = (float) Math.floor(maxHeight * ratio);
            }
            this.optimalPageWidth = w2;
            this.optimalPageHeight = h;
        }
    }

    public void moveTo(float offsetX, float offsetY) {
        moveTo(offsetX, offsetY, true);
    }

    public void moveTo(float offsetX, float offsetY, boolean moveHandle) {
        if (this.swipeVertical) {
            float scaledPageWidth = toCurrentScale(this.optimalPageWidth);
            if (scaledPageWidth < getWidth()) {
                offsetX = (getWidth() / 2) - (scaledPageWidth / 2.0f);
            } else if (offsetX > 0.0f) {
                offsetX = 0.0f;
            } else if (offsetX + scaledPageWidth < getWidth()) {
                offsetX = getWidth() - scaledPageWidth;
            }
            float contentHeight = calculateDocLength();
            if (contentHeight < getHeight()) {
                offsetY = (getHeight() - contentHeight) / 2.0f;
            } else if (offsetY > 0.0f) {
                offsetY = 0.0f;
            } else if (offsetY + contentHeight < getHeight()) {
                offsetY = (-contentHeight) + getHeight();
            }
            if (offsetY < this.currentYOffset) {
                this.scrollDir = ScrollDir.END;
            } else if (offsetY > this.currentYOffset) {
                this.scrollDir = ScrollDir.START;
            } else {
                this.scrollDir = ScrollDir.NONE;
            }
        } else {
            float scaledPageHeight = toCurrentScale(this.optimalPageHeight);
            if (scaledPageHeight < getHeight()) {
                offsetY = (getHeight() / 2) - (scaledPageHeight / 2.0f);
            } else if (offsetY > 0.0f) {
                offsetY = 0.0f;
            } else if (offsetY + scaledPageHeight < getHeight()) {
                offsetY = getHeight() - scaledPageHeight;
            }
            float contentWidth = calculateDocLength();
            if (contentWidth < getWidth()) {
                offsetX = (getWidth() - contentWidth) / 2.0f;
            } else if (offsetX > 0.0f) {
                offsetX = 0.0f;
            } else if (offsetX + contentWidth < getWidth()) {
                offsetX = (-contentWidth) + getWidth();
            }
            if (offsetX < this.currentXOffset) {
                this.scrollDir = ScrollDir.END;
            } else if (offsetX > this.currentXOffset) {
                this.scrollDir = ScrollDir.START;
            } else {
                this.scrollDir = ScrollDir.NONE;
            }
        }
        this.currentXOffset = offsetX;
        this.currentYOffset = offsetY;
        float positionOffset = getPositionOffset();
        if (moveHandle && this.scrollHandle != null && !documentFitsView()) {
            this.scrollHandle.setScroll(positionOffset);
        }
        if (this.onPageScrollListener != null) {
            this.onPageScrollListener.onPageScrolled(getCurrentPage(), positionOffset);
        }
        redraw();
    }

    ScrollDir getScrollDir() {
        return this.scrollDir;
    }

    void loadPageByOffset() {
        float offset;
        float optimal;
        float screenCenter;
        if (getPageCount() != 0) {
            float spacingPerPage = this.spacingPx - (this.spacingPx / getPageCount());
            if (this.swipeVertical) {
                offset = this.currentYOffset;
                optimal = this.optimalPageHeight + spacingPerPage;
                screenCenter = getHeight() / 2.0f;
            } else {
                offset = this.currentXOffset;
                optimal = this.optimalPageWidth + spacingPerPage;
                screenCenter = getWidth() / 2.0f;
            }
            int page = (int) Math.floor((Math.abs(offset) + screenCenter) / toCurrentScale(optimal));
            if (page >= 0 && page <= getPageCount() - 1 && page != getCurrentPage()) {
                showPage(page);
            } else {
                loadPages();
            }
        }
    }

    int[] getFilteredUserPages() {
        return this.filteredUserPages;
    }

    int[] getOriginalUserPages() {
        return this.originalUserPages;
    }

    int[] getFilteredUserPageIndexes() {
        return this.filteredUserPageIndexes;
    }

    int getDocumentPageCount() {
        return this.documentPageCount;
    }

    public void moveRelativeTo(float dx, float dy) {
        moveTo(this.currentXOffset + dx, this.currentYOffset + dy);
    }

    public void zoomTo(float zoom) {
        this.zoom = zoom;
    }

    public void zoomCenteredTo(float zoom, PointF pivot) {
        float dzoom = zoom / this.zoom;
        zoomTo(zoom);
        float baseX = this.currentXOffset * dzoom;
        float baseY = this.currentYOffset * dzoom;
        moveTo(baseX + (pivot.x - (pivot.x * dzoom)), baseY + (pivot.y - (pivot.y * dzoom)));
    }

    public void zoomCenteredRelativeTo(float dzoom, PointF pivot) {
        zoomCenteredTo(this.zoom * dzoom, pivot);
    }

    public boolean documentFitsView() {
        int pageCount = getPageCount();
        int spacing = (pageCount - 1) * this.spacingPx;
        if (this.swipeVertical) {
            return (((float) pageCount) * this.optimalPageHeight) + ((float) spacing) < ((float) getHeight());
        }
        return (((float) pageCount) * this.optimalPageWidth) + ((float) spacing) < ((float) getWidth());
    }

    public void fitToWidth(int page) {
        if (this.state != State.SHOWN) {
            Log.e(TAG, "Cannot fit, document not rendered yet");
        } else {
            fitToWidth();
            jumpTo(page);
        }
    }

    public void fitToWidth() {
        if (this.state != State.SHOWN) {
            Log.e(TAG, "Cannot fit, document not rendered yet");
        } else {
            zoomTo(getWidth() / this.optimalPageWidth);
            setPositionOffset(0.0f);
        }
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public float getCurrentXOffset() {
        return this.currentXOffset;
    }

    public float getCurrentYOffset() {
        return this.currentYOffset;
    }

    public float toRealScale(float size) {
        return size / this.zoom;
    }

    public float toCurrentScale(float size) {
        return this.zoom * size;
    }

    public float getZoom() {
        return this.zoom;
    }

    public boolean isZooming() {
        return this.zoom != this.minZoom;
    }

    public float getOptimalPageWidth() {
        return this.optimalPageWidth;
    }

    public float getOptimalPageHeight() {
        return this.optimalPageHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPage(int defaultPage) {
        this.defaultPage = defaultPage;
    }

    public void resetZoom() {
        zoomTo(this.minZoom);
    }

    public void resetZoomWithAnimation() {
        zoomWithAnimation(this.minZoom);
    }

    public void zoomWithAnimation(float centerX, float centerY, float scale) {
        this.animationManager.startZoomAnimation(centerX, centerY, this.zoom, scale);
    }

    public void zoomWithAnimation(float scale) {
        this.animationManager.startZoomAnimation(getWidth() / 2, getHeight() / 2, this.zoom, scale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollHandle(ScrollHandle scrollHandle) {
        this.scrollHandle = scrollHandle;
    }

    public int getPageAtPositionOffset(float positionOffset) {
        int page = (int) Math.floor(getPageCount() * positionOffset);
        return page == getPageCount() ? page - 1 : page;
    }

    public float getMinZoom() {
        return this.minZoom;
    }

    public void setMinZoom(float minZoom) {
        this.minZoom = minZoom;
    }

    public float getMidZoom() {
        return this.midZoom;
    }

    public void setMidZoom(float midZoom) {
        this.midZoom = midZoom;
    }

    public float getMaxZoom() {
        return this.maxZoom;
    }

    public void setMaxZoom(float maxZoom) {
        this.maxZoom = maxZoom;
    }

    public void useBestQuality(boolean bestQuality) {
        this.bestQuality = bestQuality;
    }

    public boolean isBestQuality() {
        return this.bestQuality;
    }

    public boolean isSwipeVertical() {
        return this.swipeVertical;
    }

    public void setSwipeVertical(boolean swipeVertical) {
        this.swipeVertical = swipeVertical;
    }

    public void enableAnnotationRendering(boolean annotationRendering) {
        this.annotationRendering = annotationRendering;
    }

    public boolean isAnnotationRendering() {
        return this.annotationRendering;
    }

    public void enableRenderDuringScale(boolean renderDuringScale) {
        this.renderDuringScale = renderDuringScale;
    }

    public boolean isAntialiasing() {
        return this.enableAntialiasing;
    }

    public void enableAntialiasing(boolean enableAntialiasing) {
        this.enableAntialiasing = enableAntialiasing;
    }

    int getSpacingPx() {
        return this.spacingPx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpacing(int spacing) {
        this.spacingPx = Util.getDP(getContext(), spacing);
    }

    public boolean doRenderDuringScale() {
        return this.renderDuringScale;
    }

    public PdfDocument.Meta getDocumentMeta() {
        if (this.pdfDocument == null) {
            return null;
        }
        return this.pdfiumCore.getDocumentMeta(this.pdfDocument);
    }

    public List<PdfDocument.Bookmark> getTableOfContents() {
        return this.pdfDocument == null ? new ArrayList() : this.pdfiumCore.getTableOfContents(this.pdfDocument);
    }

    public Configurator fromAsset(String assetName) {
        return new Configurator(this, new AssetSource(assetName), null);
    }

    public Configurator fromFile(File file) {
        return new Configurator(this, new FileSource(file), null);
    }

    public Configurator fromUri(Uri uri) {
        return new Configurator(this, new UriSource(uri), null);
    }

    public Configurator fromBytes(byte[] bytes) {
        return new Configurator(this, new ByteArraySource(bytes), null);
    }

    public Configurator fromStream(InputStream stream) {
        return new Configurator(this, new InputStreamSource(stream), null);
    }

    public Configurator fromSource(DocumentSource docSource) {
        return new Configurator(this, docSource, null);
    }

    public class Configurator {
        private boolean annotationRendering;
        private boolean antialiasing;
        private int defaultPage;
        private final DocumentSource documentSource;
        private boolean enableDoubletap;
        private boolean enableSwipe;
        private OnDrawListener onDrawAllListener;
        private OnDrawListener onDrawListener;
        private OnErrorListener onErrorListener;
        private OnLoadCompleteListener onLoadCompleteListener;
        private OnPageChangeListener onPageChangeListener;
        private OnPageScrollListener onPageScrollListener;
        private OnRenderListener onRenderListener;
        private OnTapListener onTapListener;
        private int[] pageNumbers;
        private String password;
        private ScrollHandle scrollHandle;
        private int spacing;
        private boolean swipeHorizontal;

        /* synthetic */ Configurator(PDFView x0, DocumentSource x1, C11851 x2) {
            this(x1);
        }

        private Configurator(DocumentSource documentSource) {
            this.pageNumbers = null;
            this.enableSwipe = true;
            this.enableDoubletap = true;
            this.defaultPage = 0;
            this.swipeHorizontal = false;
            this.annotationRendering = false;
            this.password = null;
            this.scrollHandle = null;
            this.antialiasing = true;
            this.spacing = 0;
            this.documentSource = documentSource;
        }

        public Configurator pages(int... pageNumbers) {
            this.pageNumbers = pageNumbers;
            return this;
        }

        public Configurator enableSwipe(boolean enableSwipe) {
            this.enableSwipe = enableSwipe;
            return this;
        }

        public Configurator enableDoubletap(boolean enableDoubletap) {
            this.enableDoubletap = enableDoubletap;
            return this;
        }

        public Configurator enableAnnotationRendering(boolean annotationRendering) {
            this.annotationRendering = annotationRendering;
            return this;
        }

        public Configurator onDraw(OnDrawListener onDrawListener) {
            this.onDrawListener = onDrawListener;
            return this;
        }

        public Configurator onDrawAll(OnDrawListener onDrawAllListener) {
            this.onDrawAllListener = onDrawAllListener;
            return this;
        }

        public Configurator onLoad(OnLoadCompleteListener onLoadCompleteListener) {
            this.onLoadCompleteListener = onLoadCompleteListener;
            return this;
        }

        public Configurator onPageScroll(OnPageScrollListener onPageScrollListener) {
            this.onPageScrollListener = onPageScrollListener;
            return this;
        }

        public Configurator onError(OnErrorListener onErrorListener) {
            this.onErrorListener = onErrorListener;
            return this;
        }

        public Configurator onPageChange(OnPageChangeListener onPageChangeListener) {
            this.onPageChangeListener = onPageChangeListener;
            return this;
        }

        public Configurator onRender(OnRenderListener onRenderListener) {
            this.onRenderListener = onRenderListener;
            return this;
        }

        public Configurator onTap(OnTapListener onTapListener) {
            this.onTapListener = onTapListener;
            return this;
        }

        public Configurator defaultPage(int defaultPage) {
            this.defaultPage = defaultPage;
            return this;
        }

        public Configurator swipeHorizontal(boolean swipeHorizontal) {
            this.swipeHorizontal = swipeHorizontal;
            return this;
        }

        public Configurator password(String password) {
            this.password = password;
            return this;
        }

        public Configurator scrollHandle(ScrollHandle scrollHandle) {
            this.scrollHandle = scrollHandle;
            return this;
        }

        public Configurator enableAntialiasing(boolean antialiasing) {
            this.antialiasing = antialiasing;
            return this;
        }

        public Configurator spacing(int spacing) {
            this.spacing = spacing;
            return this;
        }

        public void load() {
            PDFView.this.recycle();
            PDFView.this.setOnDrawListener(this.onDrawListener);
            PDFView.this.setOnDrawAllListener(this.onDrawAllListener);
            PDFView.this.setOnPageChangeListener(this.onPageChangeListener);
            PDFView.this.setOnPageScrollListener(this.onPageScrollListener);
            PDFView.this.setOnRenderListener(this.onRenderListener);
            PDFView.this.setOnTapListener(this.onTapListener);
            PDFView.this.enableSwipe(this.enableSwipe);
            PDFView.this.enableDoubletap(this.enableDoubletap);
            PDFView.this.setDefaultPage(this.defaultPage);
            PDFView.this.setSwipeVertical(!this.swipeHorizontal);
            PDFView.this.enableAnnotationRendering(this.annotationRendering);
            PDFView.this.setScrollHandle(this.scrollHandle);
            PDFView.this.enableAntialiasing(this.antialiasing);
            PDFView.this.setSpacing(this.spacing);
            PDFView.this.dragPinchManager.setSwipeVertical(PDFView.this.swipeVertical);
            if (this.pageNumbers != null) {
                PDFView.this.load(this.documentSource, this.password, this.onLoadCompleteListener, this.onErrorListener, this.pageNumbers);
            } else {
                PDFView.this.load(this.documentSource, this.password, this.onLoadCompleteListener, this.onErrorListener);
            }
        }
    }
}
