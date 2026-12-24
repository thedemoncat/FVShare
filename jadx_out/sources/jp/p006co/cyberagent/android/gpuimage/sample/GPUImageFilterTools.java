package jp.p006co.cyberagent.android.gpuimage.sample;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.opengl.Matrix;
import com.freevisiontech.filterlib.FVFilterManager;
import com.freevisiontech.filterlib.FilterType;
import java.util.LinkedList;
import java.util.List;
import jp.p006co.cyberagent.android.gpuimage.GPUImage3x3ConvolutionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImage3x3TextureSamplingFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageAddBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageAlphaBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageBilateralFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageBoxBlurFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageBrightnessFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageBulgeDistortionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageCGAColorspaceFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageChromaKeyBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageColorBalanceFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageColorBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageColorBurnBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageColorDodgeBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageColorInvertFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageContrastFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageCrosshatchFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageDarkenBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageDifferenceBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageDilationFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageDirectionalSobelEdgeDetectionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageDissolveBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageDivideBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageEmbossFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageExclusionBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageExposureFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageFalseColorFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageFilterGroup;
import jp.p006co.cyberagent.android.gpuimage.GPUImageGammaFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageGaussianBlurFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageGlassSphereFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageGrayscaleFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHalftoneFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHardLightBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHazeFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHighlightShadowFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHueBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHueFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageKuwaharaFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageLaplacianFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageLevelsFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageLightenBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageLinearBurnBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageLookupFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageLuminosityBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageMonochromeFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageMultiplyBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageNonMaximumSuppressionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageNormalBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageOpacityFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageOverlayBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImagePixelationFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImagePosterizeFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageRGBDilationFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageRGBFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSaturationBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSaturationFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageScreenBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSepiaFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSharpenFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSketchFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSmoothToonFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSobelEdgeDetection;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSoftLightBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSourceOverBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSphereRefractionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSubtractBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSwirlFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageToneCurveFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageToonFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageTransformFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageTwoInputFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageVignetteFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageWeakPixelInclusionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageWhiteBalanceFilter;

/* JADX INFO: loaded from: classes33.dex */
public class GPUImageFilterTools {

    public interface OnGpuImageFilterChosenListener {
        void onGpuImageFilterChosenListener(FilterType filterType);

        void onGpuImageFilterChosenListener(GPUImageFilter gPUImageFilter);
    }

    public static void showDialog(Context context, OnGpuImageFilterChosenListener listener) {
        FilterList filters = new FilterList(null);
        filters.addFilter("Contrast", FilterType.CONTRAST);
        filters.addFilter("Invert", FilterType.INVERT);
        filters.addFilter("Pixelation", FilterType.PIXELATION);
        filters.addFilter("Hue", FilterType.HUE);
        filters.addFilter("Gamma", FilterType.GAMMA);
        filters.addFilter("Brightness", FilterType.BRIGHTNESS);
        filters.addFilter("Sepia", FilterType.SEPIA);
        filters.addFilter("Grayscale", FilterType.GRAYSCALE);
        filters.addFilter("Sharpness", FilterType.SHARPEN);
        filters.addFilter("Sobel Edge Detection", FilterType.SOBEL_EDGE_DETECTION);
        filters.addFilter("3x3 Convolution", FilterType.THREE_X_THREE_CONVOLUTION);
        filters.addFilter("Emboss", FilterType.EMBOSS);
        filters.addFilter("Posterize", FilterType.POSTERIZE);
        filters.addFilter("Grouped filters", FilterType.FILTER_GROUP);
        filters.addFilter("Saturation", FilterType.SATURATION);
        filters.addFilter("Exposure", FilterType.EXPOSURE);
        filters.addFilter("Highlight Shadow", FilterType.HIGHLIGHT_SHADOW);
        filters.addFilter("Monochrome", FilterType.MONOCHROME);
        filters.addFilter("Opacity", FilterType.OPACITY);
        filters.addFilter("RGB", FilterType.RGB);
        filters.addFilter("White Balance", FilterType.WHITE_BALANCE);
        filters.addFilter("Vignette", FilterType.VIGNETTE);
        filters.addFilter("ToneCurve", FilterType.TONE_CURVE);
        filters.addFilter("Blend (Difference)", FilterType.BLEND_DIFFERENCE);
        filters.addFilter("Blend (Source Over)", FilterType.BLEND_SOURCE_OVER);
        filters.addFilter("Blend (Color Burn)", FilterType.BLEND_COLOR_BURN);
        filters.addFilter("Blend (Color Dodge)", FilterType.BLEND_COLOR_DODGE);
        filters.addFilter("Blend (Darken)", FilterType.BLEND_DARKEN);
        filters.addFilter("Blend (Dissolve)", FilterType.BLEND_DISSOLVE);
        filters.addFilter("Blend (Exclusion)", FilterType.BLEND_EXCLUSION);
        filters.addFilter("Blend (Hard Light)", FilterType.BLEND_HARD_LIGHT);
        filters.addFilter("Blend (Lighten)", FilterType.BLEND_LIGHTEN);
        filters.addFilter("Blend (Add)", FilterType.BLEND_ADD);
        filters.addFilter("Blend (Divide)", FilterType.BLEND_DIVIDE);
        filters.addFilter("Blend (Multiply)", FilterType.BLEND_MULTIPLY);
        filters.addFilter("Blend (Overlay)", FilterType.BLEND_OVERLAY);
        filters.addFilter("Blend (Screen)", FilterType.BLEND_SCREEN);
        filters.addFilter("Blend (Alpha)", FilterType.BLEND_ALPHA);
        filters.addFilter("Blend (Color)", FilterType.BLEND_COLOR);
        filters.addFilter("Blend (Hue)", FilterType.BLEND_HUE);
        filters.addFilter("Blend (Saturation)", FilterType.BLEND_SATURATION);
        filters.addFilter("Blend (Luminosity)", FilterType.BLEND_LUMINOSITY);
        filters.addFilter("Blend (Linear Burn)", FilterType.BLEND_LINEAR_BURN);
        filters.addFilter("Blend (Soft Light)", FilterType.BLEND_SOFT_LIGHT);
        filters.addFilter("Blend (Subtract)", FilterType.BLEND_SUBTRACT);
        filters.addFilter("Blend (Chroma Key)", FilterType.BLEND_CHROMA_KEY);
        filters.addFilter("Blend (Normal)", FilterType.BLEND_NORMAL);
        filters.addFilter("Lookup (Amatorka)", FilterType.LOOKUP_AMATORKA);
        filters.addFilter("Gaussian Blur", FilterType.GAUSSIAN_BLUR);
        filters.addFilter("Crosshatch", FilterType.CROSSHATCH);
        filters.addFilter("Box Blur", FilterType.BOX_BLUR);
        filters.addFilter("CGA Color Space", FilterType.CGA_COLORSPACE);
        filters.addFilter("Dilation", FilterType.DILATION);
        filters.addFilter("Kuwahara", FilterType.KUWAHARA);
        filters.addFilter("RGB Dilation", FilterType.RGB_DILATION);
        filters.addFilter("Sketch", FilterType.SKETCH);
        filters.addFilter("Toon", FilterType.TOON);
        filters.addFilter("Smooth Toon", FilterType.SMOOTH_TOON);
        filters.addFilter("Halftone", FilterType.HALFTONE);
        filters.addFilter("Bulge Distortion", FilterType.BULGE_DISTORTION);
        filters.addFilter("Glass Sphere", FilterType.GLASS_SPHERE);
        filters.addFilter("Haze", FilterType.HAZE);
        filters.addFilter("Laplacian", FilterType.LAPLACIAN);
        filters.addFilter("Non Maximum Suppression", FilterType.NON_MAXIMUM_SUPPRESSION);
        filters.addFilter("Sphere Refraction", FilterType.SPHERE_REFRACTION);
        filters.addFilter("Swirl", FilterType.SWIRL);
        filters.addFilter("Weak Pixel Inclusion", FilterType.WEAK_PIXEL_INCLUSION);
        filters.addFilter("False Color", FilterType.FALSE_COLOR);
        filters.addFilter("Color Balance", FilterType.COLOR_BALANCE);
        filters.addFilter("Levels Min (Mid Adjust)", FilterType.LEVELS_FILTER_MIN);
        filters.addFilter("Bilateral Blur", FilterType.BILATERAL_BLUR);
        filters.addFilter("Transform (2-D)", FilterType.TRANSFORM2D);
        filters.addFilter("Saturation", FilterType.SATURATION);
        filters.addFilter("Beautify", FilterType.BEAUTY);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Choose a filter");
        builder.setItems((CharSequence[]) filters.names.toArray(new String[filters.names.size()]), new DialogInterfaceOnClickListenerC16861(listener, context, filters));
        builder.create().show();
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools$1 */
    static class DialogInterfaceOnClickListenerC16861 implements DialogInterface.OnClickListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ FilterList val$filters;
        final /* synthetic */ OnGpuImageFilterChosenListener val$listener;

        DialogInterfaceOnClickListenerC16861(OnGpuImageFilterChosenListener onGpuImageFilterChosenListener, Context context, FilterList filterList) {
            this.val$listener = onGpuImageFilterChosenListener;
            this.val$context = context;
            this.val$filters = filterList;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int item) {
            this.val$listener.onGpuImageFilterChosenListener(GPUImageFilterTools.createFilterForType(this.val$context, this.val$filters.filters.get(item)));
            this.val$listener.onGpuImageFilterChosenListener(this.val$filters.filters.get(item));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GPUImageFilter createFilterForType(Context context, FilterType type) {
        switch (type) {
            case CONTRAST:
                return new GPUImageContrastFilter(2.0f);
            case GAMMA:
                return new GPUImageGammaFilter(2.0f);
            case INVERT:
                return new GPUImageColorInvertFilter();
            case PIXELATION:
                return new GPUImagePixelationFilter();
            case HUE:
                return new GPUImageHueFilter(90.0f);
            case BRIGHTNESS:
                return new GPUImageBrightnessFilter(1.5f);
            case GRAYSCALE:
                return new GPUImageGrayscaleFilter();
            case SEPIA:
                return new GPUImageSepiaFilter();
            case SHARPEN:
                GPUImageSharpenFilter sharpness = new GPUImageSharpenFilter();
                sharpness.setSharpness(2.0f);
                return sharpness;
            case SOBEL_EDGE_DETECTION:
                return new GPUImageSobelEdgeDetection();
            case THREE_X_THREE_CONVOLUTION:
                GPUImage3x3ConvolutionFilter convolution = new GPUImage3x3ConvolutionFilter();
                convolution.setConvolutionKernel(new float[]{-1.0f, 0.0f, 1.0f, -2.0f, 0.0f, 2.0f, -1.0f, 0.0f, 1.0f});
                return convolution;
            case EMBOSS:
                return new GPUImageEmbossFilter();
            case POSTERIZE:
                return new GPUImagePosterizeFilter();
            case FILTER_GROUP:
                List<GPUImageFilter> filters = new LinkedList<>();
                filters.add(new GPUImageContrastFilter());
                filters.add(new GPUImageDirectionalSobelEdgeDetectionFilter());
                filters.add(new GPUImageGrayscaleFilter());
                return new GPUImageFilterGroup(filters);
            case SATURATION:
                return new GPUImageSaturationFilter(1.0f);
            case EXPOSURE:
                return new GPUImageExposureFilter(0.0f);
            case HIGHLIGHT_SHADOW:
                return new GPUImageHighlightShadowFilter(0.0f, 1.0f);
            case MONOCHROME:
                return new GPUImageMonochromeFilter(1.0f, new float[]{0.6f, 0.45f, 0.3f, 1.0f});
            case OPACITY:
                return new GPUImageOpacityFilter(1.0f);
            case RGB:
                return new GPUImageRGBFilter(1.0f, 1.0f, 1.0f);
            case WHITE_BALANCE:
                return new GPUImageWhiteBalanceFilter(5000.0f, 0.0f);
            case VIGNETTE:
                PointF centerPoint = new PointF();
                centerPoint.x = 0.5f;
                centerPoint.y = 0.5f;
                return new GPUImageVignetteFilter(centerPoint, new float[]{0.0f, 0.0f, 0.0f}, 0.3f, 0.75f);
            case TONE_CURVE:
                GPUImageToneCurveFilter toneCurveFilter = new GPUImageToneCurveFilter();
                toneCurveFilter.setFromCurveFileInputStream(context.getResources().openRawResource(2131230722));
                return toneCurveFilter;
            case BLEND_DIFFERENCE:
                return createBlendFilter(context, GPUImageDifferenceBlendFilter.class);
            case BLEND_SOURCE_OVER:
                return createBlendFilter(context, GPUImageSourceOverBlendFilter.class);
            case BLEND_COLOR_BURN:
                return createBlendFilter(context, GPUImageColorBurnBlendFilter.class);
            case BLEND_COLOR_DODGE:
                return createBlendFilter(context, GPUImageColorDodgeBlendFilter.class);
            case BLEND_DARKEN:
                return createBlendFilter(context, GPUImageDarkenBlendFilter.class);
            case BLEND_DISSOLVE:
                return createBlendFilter(context, GPUImageDissolveBlendFilter.class);
            case BLEND_EXCLUSION:
                return createBlendFilter(context, GPUImageExclusionBlendFilter.class);
            case BLEND_HARD_LIGHT:
                return createBlendFilter(context, GPUImageHardLightBlendFilter.class);
            case BLEND_LIGHTEN:
                return createBlendFilter(context, GPUImageLightenBlendFilter.class);
            case BLEND_ADD:
                return createBlendFilter(context, GPUImageAddBlendFilter.class);
            case BLEND_DIVIDE:
                return createBlendFilter(context, GPUImageDivideBlendFilter.class);
            case BLEND_MULTIPLY:
                return createBlendFilter(context, GPUImageMultiplyBlendFilter.class);
            case BLEND_OVERLAY:
                return createBlendFilter(context, GPUImageOverlayBlendFilter.class);
            case BLEND_SCREEN:
                return createBlendFilter(context, GPUImageScreenBlendFilter.class);
            case BLEND_ALPHA:
                return createBlendFilter(context, GPUImageAlphaBlendFilter.class);
            case BLEND_COLOR:
                return createBlendFilter(context, GPUImageColorBlendFilter.class);
            case BLEND_HUE:
                return createBlendFilter(context, GPUImageHueBlendFilter.class);
            case BLEND_SATURATION:
                return createBlendFilter(context, GPUImageSaturationBlendFilter.class);
            case BLEND_LUMINOSITY:
                return createBlendFilter(context, GPUImageLuminosityBlendFilter.class);
            case BLEND_LINEAR_BURN:
                return createBlendFilter(context, GPUImageLinearBurnBlendFilter.class);
            case BLEND_SOFT_LIGHT:
                return createBlendFilter(context, GPUImageSoftLightBlendFilter.class);
            case BLEND_SUBTRACT:
                return createBlendFilter(context, GPUImageSubtractBlendFilter.class);
            case BLEND_CHROMA_KEY:
                return createBlendFilter(context, GPUImageChromaKeyBlendFilter.class);
            case BLEND_NORMAL:
                return createBlendFilter(context, GPUImageNormalBlendFilter.class);
            case LOOKUP_AMATORKA:
                GPUImageLookupFilter amatorka = new GPUImageLookupFilter();
                amatorka.setBitmap(BitmapFactory.decodeResource(context.getResources(), 2130837732));
                return amatorka;
            case GAUSSIAN_BLUR:
                return new GPUImageGaussianBlurFilter();
            case CROSSHATCH:
                return new GPUImageCrosshatchFilter();
            case BOX_BLUR:
                return new GPUImageBoxBlurFilter();
            case CGA_COLORSPACE:
                return new GPUImageCGAColorspaceFilter();
            case DILATION:
                return new GPUImageDilationFilter();
            case KUWAHARA:
                return new GPUImageKuwaharaFilter();
            case RGB_DILATION:
                return new GPUImageRGBDilationFilter();
            case SKETCH:
                return new GPUImageSketchFilter();
            case TOON:
                return new GPUImageToonFilter();
            case SMOOTH_TOON:
                return new GPUImageSmoothToonFilter();
            case BULGE_DISTORTION:
                return new GPUImageBulgeDistortionFilter();
            case GLASS_SPHERE:
                return new GPUImageGlassSphereFilter();
            case HAZE:
                return new GPUImageHazeFilter();
            case LAPLACIAN:
                return new GPUImageLaplacianFilter();
            case NON_MAXIMUM_SUPPRESSION:
                return new GPUImageNonMaximumSuppressionFilter();
            case SPHERE_REFRACTION:
                return new GPUImageSphereRefractionFilter();
            case SWIRL:
                return new GPUImageSwirlFilter();
            case WEAK_PIXEL_INCLUSION:
                return new GPUImageWeakPixelInclusionFilter();
            case FALSE_COLOR:
                return new GPUImageFalseColorFilter();
            case COLOR_BALANCE:
                return new GPUImageColorBalanceFilter();
            case LEVELS_FILTER_MIN:
                GPUImageLevelsFilter levelsFilter = new GPUImageLevelsFilter();
                levelsFilter.setMin(0.0f, 3.0f, 1.0f);
                return levelsFilter;
            case HALFTONE:
                return new GPUImageHalftoneFilter();
            case BILATERAL_BLUR:
                return new GPUImageBilateralFilter();
            case TRANSFORM2D:
                return new GPUImageTransformFilter();
            case BEAUTY:
                return FVFilterManager.createGPUImageFilterForType(context, FilterType.BEAUTY);
            default:
                throw new IllegalStateException("No filter of that type!");
        }
    }

    private static GPUImageFilter createBlendFilter(Context context, Class<? extends GPUImageTwoInputFilter> filterClass) {
        try {
            GPUImageTwoInputFilter filter = filterClass.newInstance();
            filter.setBitmap(BitmapFactory.decodeResource(context.getResources(), 2130837675));
            return filter;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static class FilterList {
        public List<FilterType> filters;
        public List<String> names;

        private FilterList() {
            this.names = new LinkedList();
            this.filters = new LinkedList();
        }

        /* synthetic */ FilterList(DialogInterfaceOnClickListenerC16861 x0) {
            this();
        }

        public void addFilter(String name, FilterType filter) {
            this.names.add(name);
            this.filters.add(filter);
        }
    }

    public static class FilterAdjuster {
        private final Adjuster<? extends GPUImageFilter> adjuster;

        public FilterAdjuster(GPUImageFilter filter) {
            if (filter instanceof GPUImageSharpenFilter) {
                this.adjuster = new SharpnessAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageSepiaFilter) {
                this.adjuster = new SepiaAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageContrastFilter) {
                this.adjuster = new ContrastAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageGammaFilter) {
                this.adjuster = new GammaAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageBrightnessFilter) {
                this.adjuster = new BrightnessAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageSobelEdgeDetection) {
                this.adjuster = new SobelAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageEmbossFilter) {
                this.adjuster = new EmbossAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImage3x3TextureSamplingFilter) {
                this.adjuster = new GPU3x3TextureAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageHueFilter) {
                this.adjuster = new HueAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImagePosterizeFilter) {
                this.adjuster = new PosterizeAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImagePixelationFilter) {
                this.adjuster = new PixelationAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageSaturationFilter) {
                this.adjuster = new SaturationAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageExposureFilter) {
                this.adjuster = new ExposureAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageHighlightShadowFilter) {
                this.adjuster = new HighlightShadowAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageMonochromeFilter) {
                this.adjuster = new MonochromeAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageOpacityFilter) {
                this.adjuster = new OpacityAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageRGBFilter) {
                this.adjuster = new RGBAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageWhiteBalanceFilter) {
                this.adjuster = new WhiteBalanceAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageVignetteFilter) {
                this.adjuster = new VignetteAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageDissolveBlendFilter) {
                this.adjuster = new DissolveBlendAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageGaussianBlurFilter) {
                this.adjuster = new GaussianBlurAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageCrosshatchFilter) {
                this.adjuster = new CrosshatchBlurAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageBulgeDistortionFilter) {
                this.adjuster = new BulgeDistortionAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageGlassSphereFilter) {
                this.adjuster = new GlassSphereAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageHazeFilter) {
                this.adjuster = new HazeAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageSphereRefractionFilter) {
                this.adjuster = new SphereRefractionAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageSwirlFilter) {
                this.adjuster = new SwirlAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageColorBalanceFilter) {
                this.adjuster = new ColorBalanceAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageLevelsFilter) {
                this.adjuster = new LevelsMinMidAdjuster(this, null).filter(filter);
                return;
            }
            if (filter instanceof GPUImageBilateralFilter) {
                this.adjuster = new BilateralAdjuster(this, null).filter(filter);
            } else if (filter instanceof GPUImageTransformFilter) {
                this.adjuster = new RotateAdjuster(this, null).filter(filter);
            } else {
                this.adjuster = null;
            }
        }

        public boolean canAdjust() {
            return this.adjuster != null;
        }

        public void adjust(int percentage) {
            if (this.adjuster != null) {
                this.adjuster.adjust(percentage);
            }
        }

        private abstract class Adjuster<T extends GPUImageFilter> {
            private T filter;

            public abstract void adjust(int i);

            private Adjuster() {
            }

            /* synthetic */ Adjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Adjuster<T> filter(GPUImageFilter gPUImageFilter) {
                this.filter = gPUImageFilter;
                return this;
            }

            public T getFilter() {
                return this.filter;
            }

            protected float range(int percentage, float start, float end) {
                return (((end - start) * percentage) / 100.0f) + start;
            }

            protected int range(int percentage, int start, int end) {
                return (((end - start) * percentage) / 100) + start;
            }
        }

        private class SharpnessAdjuster extends Adjuster<GPUImageSharpenFilter> {
            private SharpnessAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ SharpnessAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setSharpness(range(percentage, -4.0f, 4.0f));
            }
        }

        private class PixelationAdjuster extends Adjuster<GPUImagePixelationFilter> {
            private PixelationAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ PixelationAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setPixel(range(percentage, 1.0f, 100.0f));
            }
        }

        private class HueAdjuster extends Adjuster<GPUImageHueFilter> {
            private HueAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ HueAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setHue(range(percentage, 0.0f, 360.0f));
            }
        }

        private class ContrastAdjuster extends Adjuster<GPUImageContrastFilter> {
            private ContrastAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ ContrastAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setContrast(range(percentage, 0.0f, 2.0f));
            }
        }

        private class GammaAdjuster extends Adjuster<GPUImageGammaFilter> {
            private GammaAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ GammaAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setGamma(range(percentage, 0.0f, 3.0f));
            }
        }

        private class BrightnessAdjuster extends Adjuster<GPUImageBrightnessFilter> {
            private BrightnessAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ BrightnessAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setBrightness(range(percentage, -1.0f, 1.0f));
            }
        }

        private class SepiaAdjuster extends Adjuster<GPUImageSepiaFilter> {
            private SepiaAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ SepiaAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setIntensity(range(percentage, 0.0f, 2.0f));
            }
        }

        private class SobelAdjuster extends Adjuster<GPUImageSobelEdgeDetection> {
            private SobelAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ SobelAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setLineSize(range(percentage, 0.0f, 5.0f));
            }
        }

        private class EmbossAdjuster extends Adjuster<GPUImageEmbossFilter> {
            private EmbossAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ EmbossAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setIntensity(range(percentage, 0.0f, 4.0f));
            }
        }

        private class PosterizeAdjuster extends Adjuster<GPUImagePosterizeFilter> {
            private PosterizeAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ PosterizeAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setColorLevels(range(percentage, 1, 50));
            }
        }

        private class GPU3x3TextureAdjuster extends Adjuster<GPUImage3x3TextureSamplingFilter> {
            private GPU3x3TextureAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ GPU3x3TextureAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setLineSize(range(percentage, 0.0f, 5.0f));
            }
        }

        private class SaturationAdjuster extends Adjuster<GPUImageSaturationFilter> {
            private SaturationAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ SaturationAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setSaturation(range(percentage, 0.0f, 2.0f));
            }
        }

        private class ExposureAdjuster extends Adjuster<GPUImageExposureFilter> {
            private ExposureAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ ExposureAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setExposure(range(percentage, -10.0f, 10.0f));
            }
        }

        private class HighlightShadowAdjuster extends Adjuster<GPUImageHighlightShadowFilter> {
            private HighlightShadowAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ HighlightShadowAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setShadows(range(percentage, 0.0f, 1.0f));
                getFilter().setHighlights(range(percentage, 0.0f, 1.0f));
            }
        }

        private class MonochromeAdjuster extends Adjuster<GPUImageMonochromeFilter> {
            private MonochromeAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ MonochromeAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setIntensity(range(percentage, 0.0f, 1.0f));
            }
        }

        private class OpacityAdjuster extends Adjuster<GPUImageOpacityFilter> {
            private OpacityAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ OpacityAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setOpacity(range(percentage, 0.0f, 1.0f));
            }
        }

        private class RGBAdjuster extends Adjuster<GPUImageRGBFilter> {
            private RGBAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ RGBAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setRed(range(percentage, 0.0f, 1.0f));
            }
        }

        private class WhiteBalanceAdjuster extends Adjuster<GPUImageWhiteBalanceFilter> {
            private WhiteBalanceAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ WhiteBalanceAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setTemperature(range(percentage, 2000.0f, 8000.0f));
            }
        }

        private class VignetteAdjuster extends Adjuster<GPUImageVignetteFilter> {
            private VignetteAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ VignetteAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setVignetteStart(range(percentage, 0.0f, 1.0f));
            }
        }

        private class DissolveBlendAdjuster extends Adjuster<GPUImageDissolveBlendFilter> {
            private DissolveBlendAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ DissolveBlendAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setMix(range(percentage, 0.0f, 1.0f));
            }
        }

        private class GaussianBlurAdjuster extends Adjuster<GPUImageGaussianBlurFilter> {
            private GaussianBlurAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ GaussianBlurAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setBlurSize(range(percentage, 0.0f, 1.0f));
            }
        }

        private class CrosshatchBlurAdjuster extends Adjuster<GPUImageCrosshatchFilter> {
            private CrosshatchBlurAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ CrosshatchBlurAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setCrossHatchSpacing(range(percentage, 0.0f, 0.06f));
                getFilter().setLineWidth(range(percentage, 0.0f, 0.006f));
            }
        }

        private class BulgeDistortionAdjuster extends Adjuster<GPUImageBulgeDistortionFilter> {
            private BulgeDistortionAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ BulgeDistortionAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setRadius(range(percentage, 0.0f, 1.0f));
                getFilter().setScale(range(percentage, -1.0f, 1.0f));
            }
        }

        private class GlassSphereAdjuster extends Adjuster<GPUImageGlassSphereFilter> {
            private GlassSphereAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ GlassSphereAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setRadius(range(percentage, 0.0f, 1.0f));
            }
        }

        private class HazeAdjuster extends Adjuster<GPUImageHazeFilter> {
            private HazeAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ HazeAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setDistance(range(percentage, -0.3f, 0.3f));
                getFilter().setSlope(range(percentage, -0.3f, 0.3f));
            }
        }

        private class SphereRefractionAdjuster extends Adjuster<GPUImageSphereRefractionFilter> {
            private SphereRefractionAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ SphereRefractionAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setRadius(range(percentage, 0.0f, 1.0f));
            }
        }

        private class SwirlAdjuster extends Adjuster<GPUImageSwirlFilter> {
            private SwirlAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ SwirlAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setAngle(range(percentage, 0.0f, 2.0f));
            }
        }

        private class ColorBalanceAdjuster extends Adjuster<GPUImageColorBalanceFilter> {
            private ColorBalanceAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ ColorBalanceAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setMidtones(new float[]{range(percentage, 0.0f, 1.0f), range(percentage / 2, 0.0f, 1.0f), range(percentage / 3, 0.0f, 1.0f)});
            }
        }

        private class LevelsMinMidAdjuster extends Adjuster<GPUImageLevelsFilter> {
            private LevelsMinMidAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ LevelsMinMidAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setMin(0.0f, range(percentage, 0.0f, 1.0f), 1.0f);
            }
        }

        private class BilateralAdjuster extends Adjuster<GPUImageBilateralFilter> {
            private BilateralAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ BilateralAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                getFilter().setDistanceNormalizationFactor(range(percentage, 0.0f, 15.0f));
            }
        }

        private class RotateAdjuster extends Adjuster<GPUImageTransformFilter> {
            private RotateAdjuster() {
                super(FilterAdjuster.this, null);
            }

            /* synthetic */ RotateAdjuster(FilterAdjuster x0, DialogInterfaceOnClickListenerC16861 x1) {
                this();
            }

            @Override // jp.co.cyberagent.android.gpuimage.sample.GPUImageFilterTools.FilterAdjuster.Adjuster
            public void adjust(int percentage) {
                float[] transform = new float[16];
                Matrix.setRotateM(transform, 0, (percentage * 360) / 100, 0.0f, 0.0f, 1.0f);
                getFilter().setTransform3D(transform);
            }
        }
    }
}
