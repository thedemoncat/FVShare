package android.support.v4.provider;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import android.support.annotation.GuardedBy;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.annotation.RestrictTo;
import android.support.annotation.VisibleForTesting;
import android.support.v4.content.res.FontResourcesParserCompat;
import android.support.v4.graphics.TypefaceCompat;
import android.support.v4.graphics.TypefaceCompatUtil;
import android.support.v4.util.LruCache;
import android.support.v4.util.Preconditions;
import android.support.v4.util.SimpleArrayMap;
import android.widget.TextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes36.dex */
public class FontsContractCompat {
    private static final int BACKGROUND_THREAD_KEEP_ALIVE_DURATION_MS = 10000;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String PARCEL_FONT_RESULTS = "font_results";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final int RESULT_CODE_PROVIDER_NOT_FOUND = -1;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final int RESULT_CODE_WRONG_CERTIFICATES = -2;
    private static final String TAG = "FontsContractCompat";
    private static final LruCache<String, Typeface> sTypefaceCache = new LruCache<>(16);
    private static final SelfDestructiveThread sBackgroundThread = new SelfDestructiveThread("fonts", 10, 10000);
    private static final Object sLock = new Object();

    @GuardedBy("sLock")
    private static final SimpleArrayMap<String, ArrayList<SelfDestructiveThread.ReplyCallback<Typeface>>> sPendingReplies = new SimpleArrayMap<>();
    private static final Comparator<byte[]> sByteArrayComparator = new C02215();

    public static final class Columns implements BaseColumns {
        public static final String FILE_ID = "file_id";
        public static final String ITALIC = "font_italic";
        public static final String RESULT_CODE = "result_code";
        public static final int RESULT_CODE_FONT_NOT_FOUND = 1;
        public static final int RESULT_CODE_FONT_UNAVAILABLE = 2;
        public static final int RESULT_CODE_MALFORMED_QUERY = 3;
        public static final int RESULT_CODE_OK = 0;
        public static final String TTC_INDEX = "font_ttc_index";
        public static final String VARIATION_SETTINGS = "font_variation_settings";
        public static final String WEIGHT = "font_weight";
    }

    private FontsContractCompat() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Typeface getFontInternal(Context context, FontRequest request, int style) throws Throwable {
        try {
            FontFamilyResult result = fetchFonts(context, null, request);
            if (result.getStatusCode() == 0) {
                return TypefaceCompat.createFromFontInfo(context, null, result.getFonts(), style);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Typeface getFontSync(Context context, FontRequest request, @Nullable TextView targetView, int strategy, int timeout, int style) {
        Typeface cached;
        String id = request.getIdentifier() + "-" + style;
        Typeface cached2 = sTypefaceCache.get(id);
        if (cached2 == null) {
            boolean isBlockingFetch = strategy == 0;
            if (isBlockingFetch && timeout == -1) {
                return getFontInternal(context, request, style);
            }
            CallableC02171 callableC02171 = new CallableC02171(context, request, style, id);
            if (isBlockingFetch) {
                try {
                    return (Typeface) sBackgroundThread.postAndWait(callableC02171, timeout);
                } catch (InterruptedException e) {
                    return null;
                }
            }
            WeakReference<TextView> textViewWeak = new WeakReference<>(targetView);
            SelfDestructiveThread.ReplyCallback<Typeface> reply = new C02182(textViewWeak, targetView, style);
            synchronized (sLock) {
                if (sPendingReplies.containsKey(id)) {
                    sPendingReplies.get(id).add(reply);
                    cached = null;
                } else {
                    ArrayList<SelfDestructiveThread.ReplyCallback<Typeface>> pendingReplies = new ArrayList<>();
                    pendingReplies.add(reply);
                    sPendingReplies.put(id, pendingReplies);
                    sBackgroundThread.postAndReply(callableC02171, new C02193(id));
                    cached = null;
                }
            }
            return cached;
        }
        return cached2;
    }

    /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$1 */
    static class CallableC02171 implements Callable<Typeface> {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$id;
        final /* synthetic */ FontRequest val$request;
        final /* synthetic */ int val$style;

        CallableC02171(Context context, FontRequest fontRequest, int i, String str) {
            this.val$context = context;
            this.val$request = fontRequest;
            this.val$style = i;
            this.val$id = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Typeface call() throws Exception {
            Typeface typeface = FontsContractCompat.getFontInternal(this.val$context, this.val$request, this.val$style);
            if (typeface != null) {
                FontsContractCompat.sTypefaceCache.put(this.val$id, typeface);
            }
            return typeface;
        }
    }

    /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$2 */
    static class C02182 implements SelfDestructiveThread.ReplyCallback<Typeface> {
        final /* synthetic */ int val$style;
        final /* synthetic */ TextView val$targetView;
        final /* synthetic */ WeakReference val$textViewWeak;

        C02182(WeakReference weakReference, TextView textView, int i) {
            this.val$textViewWeak = weakReference;
            this.val$targetView = textView;
            this.val$style = i;
        }

        @Override // android.support.v4.provider.SelfDestructiveThread.ReplyCallback
        public void onReply(Typeface typeface) {
            TextView textView = (TextView) this.val$textViewWeak.get();
            if (textView != null) {
                this.val$targetView.setTypeface(typeface, this.val$style);
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$3 */
    static class C02193 implements SelfDestructiveThread.ReplyCallback<Typeface> {
        final /* synthetic */ String val$id;

        C02193(String str) {
            this.val$id = str;
        }

        @Override // android.support.v4.provider.SelfDestructiveThread.ReplyCallback
        public void onReply(Typeface typeface) {
            ArrayList<SelfDestructiveThread.ReplyCallback<Typeface>> replies;
            synchronized (FontsContractCompat.sLock) {
                replies = (ArrayList) FontsContractCompat.sPendingReplies.get(this.val$id);
                FontsContractCompat.sPendingReplies.remove(this.val$id);
            }
            for (int i = 0; i < replies.size(); i++) {
                replies.get(i).onReply(typeface);
            }
        }
    }

    public static class FontInfo {
        private final boolean mItalic;
        private final int mResultCode;
        private final int mTtcIndex;
        private final Uri mUri;
        private final int mWeight;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public FontInfo(@NonNull Uri uri, @IntRange(from = 0) int ttcIndex, @IntRange(from = 1, m1to = 1000) int weight, boolean italic, int resultCode) {
            this.mUri = (Uri) Preconditions.checkNotNull(uri);
            this.mTtcIndex = ttcIndex;
            this.mWeight = weight;
            this.mItalic = italic;
            this.mResultCode = resultCode;
        }

        @NonNull
        public Uri getUri() {
            return this.mUri;
        }

        @IntRange(from = 0)
        public int getTtcIndex() {
            return this.mTtcIndex;
        }

        @IntRange(from = 1, m1to = 1000)
        public int getWeight() {
            return this.mWeight;
        }

        public boolean isItalic() {
            return this.mItalic;
        }

        public int getResultCode() {
            return this.mResultCode;
        }
    }

    public static class FontFamilyResult {
        public static final int STATUS_OK = 0;
        public static final int STATUS_UNEXPECTED_DATA_PROVIDED = 2;
        public static final int STATUS_WRONG_CERTIFICATES = 1;
        private final FontInfo[] mFonts;
        private final int mStatusCode;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @interface FontResultStatus {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public FontFamilyResult(int statusCode, @Nullable FontInfo[] fonts) {
            this.mStatusCode = statusCode;
            this.mFonts = fonts;
        }

        public int getStatusCode() {
            return this.mStatusCode;
        }

        public FontInfo[] getFonts() {
            return this.mFonts;
        }
    }

    public static class FontRequestCallback {
        public static final int FAIL_REASON_FONT_LOAD_ERROR = -3;
        public static final int FAIL_REASON_FONT_NOT_FOUND = 1;
        public static final int FAIL_REASON_FONT_UNAVAILABLE = 2;
        public static final int FAIL_REASON_MALFORMED_QUERY = 3;
        public static final int FAIL_REASON_PROVIDER_NOT_FOUND = -1;
        public static final int FAIL_REASON_WRONG_CERTIFICATES = -2;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @interface FontRequestFailReason {
        }

        public void onTypefaceRetrieved(Typeface typeface) {
        }

        public void onTypefaceRequestFailed(int reason) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4 */
    static class RunnableC02204 implements Runnable {
        final /* synthetic */ FontRequestCallback val$callback;
        final /* synthetic */ Handler val$callerThreadHandler;
        final /* synthetic */ Context val$context;
        final /* synthetic */ FontRequest val$request;

        RunnableC02204(Context context, FontRequest fontRequest, Handler handler, FontRequestCallback fontRequestCallback) {
            this.val$context = context;
            this.val$request = fontRequest;
            this.val$callerThreadHandler = handler;
            this.val$callback = fontRequestCallback;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                FontFamilyResult result = FontsContractCompat.fetchFonts(this.val$context, null, this.val$request);
                if (result.getStatusCode() != 0) {
                    switch (result.getStatusCode()) {
                        case 1:
                            this.val$callerThreadHandler.post(new AnonymousClass2());
                            break;
                        case 2:
                            this.val$callerThreadHandler.post(new AnonymousClass3());
                            break;
                        default:
                            this.val$callerThreadHandler.post(new AnonymousClass4());
                            break;
                    }
                    return;
                }
                FontInfo[] fonts = result.getFonts();
                if (fonts == null || fonts.length == 0) {
                    this.val$callerThreadHandler.post(new AnonymousClass5());
                    return;
                }
                for (FontInfo font : fonts) {
                    if (font.getResultCode() != 0) {
                        int resultCode = font.getResultCode();
                        if (resultCode < 0) {
                            this.val$callerThreadHandler.post(new AnonymousClass6());
                            return;
                        } else {
                            this.val$callerThreadHandler.post(new AnonymousClass7(resultCode));
                            return;
                        }
                    }
                }
                Typeface typeface = FontsContractCompat.buildTypeface(this.val$context, null, fonts);
                if (typeface == null) {
                    this.val$callerThreadHandler.post(new AnonymousClass8());
                } else {
                    this.val$callerThreadHandler.post(new AnonymousClass9(typeface));
                }
            } catch (PackageManager.NameNotFoundException e) {
                this.val$callerThreadHandler.post(new AnonymousClass1());
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(-1);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(-2);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(-3);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(-3);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$5, reason: invalid class name */
        class AnonymousClass5 implements Runnable {
            AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(1);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$6, reason: invalid class name */
        class AnonymousClass6 implements Runnable {
            AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(-3);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$7, reason: invalid class name */
        class AnonymousClass7 implements Runnable {
            final /* synthetic */ int val$resultCode;

            AnonymousClass7(int i) {
                this.val$resultCode = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(this.val$resultCode);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$8, reason: invalid class name */
        class AnonymousClass8 implements Runnable {
            AnonymousClass8() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRequestFailed(-3);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$4$9, reason: invalid class name */
        class AnonymousClass9 implements Runnable {
            final /* synthetic */ Typeface val$typeface;

            AnonymousClass9(Typeface typeface) {
                this.val$typeface = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC02204.this.val$callback.onTypefaceRetrieved(this.val$typeface);
            }
        }
    }

    public static void requestFont(@NonNull Context context, @NonNull FontRequest request, @NonNull FontRequestCallback callback, @NonNull Handler handler) {
        Handler callerThreadHandler = new Handler();
        handler.post(new RunnableC02204(context, request, callerThreadHandler, callback));
    }

    public static Typeface buildTypeface(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontInfo[] fonts) {
        return TypefaceCompat.createFromFontInfo(context, cancellationSignal, fonts, 0);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Map<Uri, ByteBuffer> prepareFontData(Context context, FontInfo[] fonts, CancellationSignal cancellationSignal) {
        HashMap<Uri, ByteBuffer> out = new HashMap<>();
        for (FontInfo font : fonts) {
            if (font.getResultCode() == 0) {
                Uri uri = font.getUri();
                if (!out.containsKey(uri)) {
                    ByteBuffer buffer = TypefaceCompatUtil.mmap(context, cancellationSignal, uri);
                    out.put(uri, buffer);
                }
            }
        }
        return Collections.unmodifiableMap(out);
    }

    @NonNull
    public static FontFamilyResult fetchFonts(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontRequest request) throws Throwable {
        ProviderInfo providerInfo = getProvider(context.getPackageManager(), request, context.getResources());
        if (providerInfo == null) {
            return new FontFamilyResult(1, null);
        }
        FontInfo[] fonts = getFontFromProvider(context, request, providerInfo.authority, cancellationSignal);
        return new FontFamilyResult(0, fonts);
    }

    @VisibleForTesting
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static ProviderInfo getProvider(@NonNull PackageManager packageManager, @NonNull FontRequest request, @Nullable Resources resources) throws PackageManager.NameNotFoundException {
        String providerAuthority = request.getProviderAuthority();
        ProviderInfo info = packageManager.resolveContentProvider(providerAuthority, 0);
        if (info == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + providerAuthority);
        }
        if (!info.packageName.equals(request.getProviderPackage())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + providerAuthority + ", but package was not " + request.getProviderPackage());
        }
        PackageInfo packageInfo = packageManager.getPackageInfo(info.packageName, 64);
        List<byte[]> signatures = convertToByteArrayList(packageInfo.signatures);
        Collections.sort(signatures, sByteArrayComparator);
        List<List<byte[]>> requestCertificatesList = getCertificates(request, resources);
        for (int i = 0; i < requestCertificatesList.size(); i++) {
            List<byte[]> requestSignatures = new ArrayList<>(requestCertificatesList.get(i));
            Collections.sort(requestSignatures, sByteArrayComparator);
            if (equalsByteArrayList(signatures, requestSignatures)) {
                return info;
            }
        }
        return null;
    }

    private static List<List<byte[]>> getCertificates(FontRequest request, Resources resources) {
        if (request.getCertificates() != null) {
            return request.getCertificates();
        }
        int resourceId = request.getCertificatesArrayResId();
        return FontResourcesParserCompat.readCerts(resources, resourceId);
    }

    /* JADX INFO: renamed from: android.support.v4.provider.FontsContractCompat$5 */
    static class C02215 implements Comparator<byte[]> {
        C02215() {
        }

        @Override // java.util.Comparator
        public int compare(byte[] l, byte[] r) {
            if (l.length != r.length) {
                return l.length - r.length;
            }
            for (int i = 0; i < l.length; i++) {
                if (l[i] != r[i]) {
                    return l[i] - r[i];
                }
            }
            return 0;
        }
    }

    private static boolean equalsByteArrayList(List<byte[]> signatures, List<byte[]> requestSignatures) {
        if (signatures.size() != requestSignatures.size()) {
            return false;
        }
        for (int i = 0; i < signatures.size(); i++) {
            if (!Arrays.equals(signatures.get(i), requestSignatures.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static List<byte[]> convertToByteArrayList(Signature[] signatures) {
        List<byte[]> shas = new ArrayList<>();
        for (Signature signature : signatures) {
            shas.add(signature.toByteArray());
        }
        return shas;
    }

    @VisibleForTesting
    @NonNull
    static FontInfo[] getFontFromProvider(Context context, FontRequest request, String authority, CancellationSignal cancellationSignal) throws Throwable {
        Uri fileUri;
        ArrayList<FontInfo> result = new ArrayList<>();
        Uri uri = new Uri.Builder().scheme("content").authority(authority).build();
        Uri fileBaseUri = new Uri.Builder().scheme("content").authority(authority).appendPath("file").build();
        Cursor cursor = null;
        try {
            if (Build.VERSION.SDK_INT > 16) {
                cursor = context.getContentResolver().query(uri, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{request.getQuery()}, null, cancellationSignal);
            } else {
                cursor = context.getContentResolver().query(uri, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{request.getQuery()}, null);
            }
            if (cursor != null && cursor.getCount() > 0) {
                int resultCodeColumnIndex = cursor.getColumnIndex("result_code");
                ArrayList<FontInfo> result2 = new ArrayList<>();
                try {
                    int idColumnIndex = cursor.getColumnIndex("_id");
                    int fileIdColumnIndex = cursor.getColumnIndex("file_id");
                    int ttcIndexColumnIndex = cursor.getColumnIndex("font_ttc_index");
                    int weightColumnIndex = cursor.getColumnIndex("font_weight");
                    int italicColumnIndex = cursor.getColumnIndex("font_italic");
                    while (cursor.moveToNext()) {
                        int resultCode = resultCodeColumnIndex != -1 ? cursor.getInt(resultCodeColumnIndex) : 0;
                        int ttcIndex = ttcIndexColumnIndex != -1 ? cursor.getInt(ttcIndexColumnIndex) : 0;
                        if (fileIdColumnIndex == -1) {
                            long id = cursor.getLong(idColumnIndex);
                            fileUri = ContentUris.withAppendedId(uri, id);
                        } else {
                            long id2 = cursor.getLong(fileIdColumnIndex);
                            fileUri = ContentUris.withAppendedId(fileBaseUri, id2);
                        }
                        int weight = weightColumnIndex != -1 ? cursor.getInt(weightColumnIndex) : 400;
                        boolean italic = italicColumnIndex != -1 && cursor.getInt(italicColumnIndex) == 1;
                        result2.add(new FontInfo(fileUri, ttcIndex, weight, italic, resultCode));
                    }
                    result = result2;
                } catch (Throwable th) {
                    th = th;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return (FontInfo[]) result.toArray(new FontInfo[0]);
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
