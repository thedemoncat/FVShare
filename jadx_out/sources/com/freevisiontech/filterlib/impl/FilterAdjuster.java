package com.freevisiontech.filterlib.impl;

import android.opengl.Matrix;
import com.freevisiontech.filterlib.myfilter.GPUImageBeautyFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImage3x3TextureSamplingFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageBilateralFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageBrightnessFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageBulgeDistortionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageColorBalanceFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageContrastFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageCrosshatchFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageDissolveBlendFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageEmbossFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageExposureFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageGammaFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageGaussianBlurFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageGlassSphereFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHazeFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHighlightShadowFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageHueFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageLevelsFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageMonochromeFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageOpacityFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImagePixelationFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImagePosterizeFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageRGBFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSaturationFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSepiaFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSharpenFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSobelEdgeDetection;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSphereRefractionFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageSwirlFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageTransformFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageVignetteFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageWhiteBalanceFilter;

/* JADX INFO: loaded from: classes33.dex */
public class FilterAdjuster {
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
            return;
        }
        if (filter instanceof GPUImageTransformFilter) {
            this.adjuster = new RotateAdjuster(this, null).filter(filter);
        } else if (filter instanceof GPUImageBeautyFilter) {
            this.adjuster = new BeautyAdjuster(this, null).filter(filter);
        } else {
            this.adjuster = null;
        }
    }

    public boolean canAdjust() {
        return this.adjuster != null;
    }

    public Adjuster getAdjuster() {
        return this.adjuster;
    }

    public void adjust(int percentage) {
        if (this.adjuster != null) {
            this.adjuster.adjust(percentage);
        }
    }

    public abstract class Adjuster<T extends GPUImageFilter> {
        private T filter;

        public abstract void adjust(int i);

        public Adjuster() {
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
            super();
        }

        /* synthetic */ SharpnessAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setSharpness(range(percentage, -4.0f, 4.0f));
        }
    }

    private class PixelationAdjuster extends Adjuster<GPUImagePixelationFilter> {
        private PixelationAdjuster() {
            super();
        }

        /* synthetic */ PixelationAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setPixel(range(percentage, 1.0f, 100.0f));
        }
    }

    private class HueAdjuster extends Adjuster<GPUImageHueFilter> {
        private HueAdjuster() {
            super();
        }

        /* synthetic */ HueAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setHue(range(percentage, 0.0f, 360.0f));
        }
    }

    private class ContrastAdjuster extends Adjuster<GPUImageContrastFilter> {
        private ContrastAdjuster() {
            super();
        }

        /* synthetic */ ContrastAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setContrast(range(percentage, 0.0f, 2.0f));
        }
    }

    private class GammaAdjuster extends Adjuster<GPUImageGammaFilter> {
        private GammaAdjuster() {
            super();
        }

        /* synthetic */ GammaAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setGamma(range(percentage, 0.0f, 3.0f));
        }
    }

    private class BrightnessAdjuster extends Adjuster<GPUImageBrightnessFilter> {
        private BrightnessAdjuster() {
            super();
        }

        /* synthetic */ BrightnessAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setBrightness(range(percentage, -1.0f, 1.0f));
        }
    }

    private class SepiaAdjuster extends Adjuster<GPUImageSepiaFilter> {
        private SepiaAdjuster() {
            super();
        }

        /* synthetic */ SepiaAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setIntensity(range(percentage, 0.0f, 2.0f));
        }
    }

    private class SobelAdjuster extends Adjuster<GPUImageSobelEdgeDetection> {
        private SobelAdjuster() {
            super();
        }

        /* synthetic */ SobelAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setLineSize(range(percentage, 0.0f, 5.0f));
        }
    }

    private class EmbossAdjuster extends Adjuster<GPUImageEmbossFilter> {
        private EmbossAdjuster() {
            super();
        }

        /* synthetic */ EmbossAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setIntensity(range(percentage, 0.0f, 4.0f));
        }
    }

    private class PosterizeAdjuster extends Adjuster<GPUImagePosterizeFilter> {
        private PosterizeAdjuster() {
            super();
        }

        /* synthetic */ PosterizeAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setColorLevels(range(percentage, 1, 50));
        }
    }

    private class GPU3x3TextureAdjuster extends Adjuster<GPUImage3x3TextureSamplingFilter> {
        private GPU3x3TextureAdjuster() {
            super();
        }

        /* synthetic */ GPU3x3TextureAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setLineSize(range(percentage, 0.0f, 5.0f));
        }
    }

    private class SaturationAdjuster extends Adjuster<GPUImageSaturationFilter> {
        private SaturationAdjuster() {
            super();
        }

        /* synthetic */ SaturationAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setSaturation(range(percentage, 0.0f, 2.0f));
        }
    }

    private class ExposureAdjuster extends Adjuster<GPUImageExposureFilter> {
        private ExposureAdjuster() {
            super();
        }

        /* synthetic */ ExposureAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setExposure(range(percentage, -10.0f, 10.0f));
        }
    }

    private class HighlightShadowAdjuster extends Adjuster<GPUImageHighlightShadowFilter> {
        private HighlightShadowAdjuster() {
            super();
        }

        /* synthetic */ HighlightShadowAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setShadows(range(percentage, 0.0f, 1.0f));
            getFilter().setHighlights(range(percentage, 0.0f, 1.0f));
        }
    }

    private class MonochromeAdjuster extends Adjuster<GPUImageMonochromeFilter> {
        private MonochromeAdjuster() {
            super();
        }

        /* synthetic */ MonochromeAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setIntensity(range(percentage, 0.0f, 1.0f));
        }
    }

    private class OpacityAdjuster extends Adjuster<GPUImageOpacityFilter> {
        private OpacityAdjuster() {
            super();
        }

        /* synthetic */ OpacityAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setOpacity(range(percentage, 0.0f, 1.0f));
        }
    }

    private class RGBAdjuster extends Adjuster<GPUImageRGBFilter> {
        private RGBAdjuster() {
            super();
        }

        /* synthetic */ RGBAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setRed(range(percentage, 0.0f, 1.0f));
        }
    }

    private class WhiteBalanceAdjuster extends Adjuster<GPUImageWhiteBalanceFilter> {
        private WhiteBalanceAdjuster() {
            super();
        }

        /* synthetic */ WhiteBalanceAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setTemperature(range(percentage, 2000.0f, 8000.0f));
        }
    }

    private class VignetteAdjuster extends Adjuster<GPUImageVignetteFilter> {
        private VignetteAdjuster() {
            super();
        }

        /* synthetic */ VignetteAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setVignetteStart(range(percentage, 0.0f, 1.0f));
        }
    }

    private class DissolveBlendAdjuster extends Adjuster<GPUImageDissolveBlendFilter> {
        private DissolveBlendAdjuster() {
            super();
        }

        /* synthetic */ DissolveBlendAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setMix(range(percentage, 0.0f, 1.0f));
        }
    }

    private class GaussianBlurAdjuster extends Adjuster<GPUImageGaussianBlurFilter> {
        private GaussianBlurAdjuster() {
            super();
        }

        /* synthetic */ GaussianBlurAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setBlurSize(range(percentage, 0.0f, 1.0f));
        }
    }

    private class CrosshatchBlurAdjuster extends Adjuster<GPUImageCrosshatchFilter> {
        private CrosshatchBlurAdjuster() {
            super();
        }

        /* synthetic */ CrosshatchBlurAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setCrossHatchSpacing(range(percentage, 0.0f, 0.06f));
            getFilter().setLineWidth(range(percentage, 0.0f, 0.006f));
        }
    }

    private class BulgeDistortionAdjuster extends Adjuster<GPUImageBulgeDistortionFilter> {
        private BulgeDistortionAdjuster() {
            super();
        }

        /* synthetic */ BulgeDistortionAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setRadius(range(percentage, 0.0f, 1.0f));
            getFilter().setScale(range(percentage, -1.0f, 1.0f));
        }
    }

    private class GlassSphereAdjuster extends Adjuster<GPUImageGlassSphereFilter> {
        private GlassSphereAdjuster() {
            super();
        }

        /* synthetic */ GlassSphereAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setRadius(range(percentage, 0.0f, 1.0f));
        }
    }

    private class HazeAdjuster extends Adjuster<GPUImageHazeFilter> {
        private HazeAdjuster() {
            super();
        }

        /* synthetic */ HazeAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setDistance(range(percentage, -0.3f, 0.3f));
            getFilter().setSlope(range(percentage, -0.3f, 0.3f));
        }
    }

    private class SphereRefractionAdjuster extends Adjuster<GPUImageSphereRefractionFilter> {
        private SphereRefractionAdjuster() {
            super();
        }

        /* synthetic */ SphereRefractionAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setRadius(range(percentage, 0.0f, 1.0f));
        }
    }

    private class SwirlAdjuster extends Adjuster<GPUImageSwirlFilter> {
        private SwirlAdjuster() {
            super();
        }

        /* synthetic */ SwirlAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setAngle(range(percentage, 0.0f, 2.0f));
        }
    }

    private class ColorBalanceAdjuster extends Adjuster<GPUImageColorBalanceFilter> {
        private ColorBalanceAdjuster() {
            super();
        }

        /* synthetic */ ColorBalanceAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setMidtones(new float[]{range(percentage, 0.0f, 1.0f), range(percentage / 2, 0.0f, 1.0f), range(percentage / 3, 0.0f, 1.0f)});
        }
    }

    private class LevelsMinMidAdjuster extends Adjuster<GPUImageLevelsFilter> {
        private LevelsMinMidAdjuster() {
            super();
        }

        /* synthetic */ LevelsMinMidAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setMin(0.0f, range(percentage, 0.0f, 1.0f), 1.0f);
        }
    }

    private class BilateralAdjuster extends Adjuster<GPUImageBilateralFilter> {
        private BilateralAdjuster() {
            super();
        }

        /* synthetic */ BilateralAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            getFilter().setDistanceNormalizationFactor(range(percentage, 0.0f, 15.0f));
        }
    }

    private class RotateAdjuster extends Adjuster<GPUImageTransformFilter> {
        private RotateAdjuster() {
            super();
        }

        /* synthetic */ RotateAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            float[] transform = new float[16];
            Matrix.setRotateM(transform, 0, (percentage * 360) / 100, 0.0f, 0.0f, 1.0f);
            getFilter().setTransform3D(transform);
        }
    }

    private class BeautyAdjuster extends Adjuster<GPUImageBeautyFilter> {
        private BeautyAdjuster() {
            super();
        }

        /* synthetic */ BeautyAdjuster(FilterAdjuster x0, C05231 x1) {
            this();
        }

        @Override // com.freevisiontech.filterlib.impl.FilterAdjuster.Adjuster
        public void adjust(int percentage) {
            int level;
            if (percentage < 20) {
                level = 1;
            } else if (20 <= percentage && percentage < 40) {
                level = 2;
            } else if (40 <= percentage && percentage < 60) {
                level = 3;
            } else if (60 <= percentage && percentage < 80) {
                level = 4;
            } else {
                level = 5;
            }
            getFilter().setBeautyLevel(level);
        }
    }
}
