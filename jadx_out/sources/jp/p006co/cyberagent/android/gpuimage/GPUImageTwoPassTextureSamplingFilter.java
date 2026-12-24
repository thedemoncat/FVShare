package jp.p006co.cyberagent.android.gpuimage;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes7.dex */
public class GPUImageTwoPassTextureSamplingFilter extends GPUImageTwoPassFilter {
    public GPUImageTwoPassTextureSamplingFilter(String firstVertexShader, String firstFragmentShader, String secondVertexShader, String secondFragmentShader) {
        super(firstVertexShader, firstFragmentShader, secondVertexShader, secondFragmentShader);
    }

    @Override // jp.p006co.cyberagent.android.gpuimage.GPUImageFilterGroup, jp.p006co.cyberagent.android.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        initTexelOffsets();
    }

    protected void initTexelOffsets() {
        float ratio = getHorizontalTexelOffsetRatio();
        GPUImageFilter filter = this.mFilters.get(0);
        int texelWidthOffsetLocation = GLES20.glGetUniformLocation(filter.getProgram(), "texelWidthOffset");
        int texelHeightOffsetLocation = GLES20.glGetUniformLocation(filter.getProgram(), "texelHeightOffset");
        filter.setFloat(texelWidthOffsetLocation, ratio / this.mOutputWidth);
        filter.setFloat(texelHeightOffsetLocation, 0.0f);
        float ratio2 = getVerticalTexelOffsetRatio();
        GPUImageFilter filter2 = this.mFilters.get(1);
        int texelWidthOffsetLocation2 = GLES20.glGetUniformLocation(filter2.getProgram(), "texelWidthOffset");
        int texelHeightOffsetLocation2 = GLES20.glGetUniformLocation(filter2.getProgram(), "texelHeightOffset");
        filter2.setFloat(texelWidthOffsetLocation2, 0.0f);
        filter2.setFloat(texelHeightOffsetLocation2, ratio2 / this.mOutputHeight);
    }

    @Override // jp.p006co.cyberagent.android.gpuimage.GPUImageFilterGroup, jp.p006co.cyberagent.android.gpuimage.GPUImageFilter
    public void onOutputSizeChanged(int width, int height) {
        super.onOutputSizeChanged(width, height);
        initTexelOffsets();
    }

    public float getVerticalTexelOffsetRatio() {
        return 1.0f;
    }

    public float getHorizontalTexelOffsetRatio() {
        return 1.0f;
    }
}
