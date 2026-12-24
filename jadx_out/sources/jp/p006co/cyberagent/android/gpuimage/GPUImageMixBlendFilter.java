package jp.p006co.cyberagent.android.gpuimage;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes7.dex */
public class GPUImageMixBlendFilter extends GPUImageTwoInputFilter {
    private float mMix;
    private int mMixLocation;

    public GPUImageMixBlendFilter(String fragmentShader) {
        this(fragmentShader, 0.5f);
    }

    public GPUImageMixBlendFilter(String fragmentShader, float mix) {
        super(fragmentShader);
        this.mMix = mix;
    }

    @Override // jp.p006co.cyberagent.android.gpuimage.GPUImageTwoInputFilter, jp.p006co.cyberagent.android.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        this.mMixLocation = GLES20.glGetUniformLocation(getProgram(), "mixturePercent");
    }

    @Override // jp.p006co.cyberagent.android.gpuimage.GPUImageFilter
    public void onInitialized() {
        super.onInitialized();
        setMix(this.mMix);
    }

    public void setMix(float mix) {
        this.mMix = mix;
        setFloat(this.mMixLocation, this.mMix);
    }
}
