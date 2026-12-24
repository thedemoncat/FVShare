package jp.p006co.cyberagent.android.gpuimage.util;

import jp.p006co.cyberagent.android.gpuimage.Rotation;

/* JADX INFO: loaded from: classes7.dex */
public class TextureRotationUtil {
    public static final float[] TEXTURE_NO_ROTATION = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public static final float[] TEXTURE_ROTATED_90 = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    public static final float[] TEXTURE_ROTATED_180 = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    public static final float[] TEXTURE_ROTATED_270 = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    private TextureRotationUtil() {
    }

    public static float[] getRotation(Rotation rotation, boolean flipHorizontal, boolean flipVertical) {
        float[] rotatedTex;
        switch (rotation) {
            case ROTATION_90:
                float[] rotatedTex2 = TEXTURE_ROTATED_90;
                rotatedTex = rotatedTex2;
                break;
            case ROTATION_180:
                float[] rotatedTex3 = TEXTURE_ROTATED_180;
                rotatedTex = rotatedTex3;
                break;
            case ROTATION_270:
                float[] rotatedTex4 = TEXTURE_ROTATED_270;
                rotatedTex = rotatedTex4;
                break;
            default:
                float[] rotatedTex5 = TEXTURE_NO_ROTATION;
                rotatedTex = rotatedTex5;
                break;
        }
        if (flipHorizontal) {
            rotatedTex = new float[]{flip(rotatedTex[0]), rotatedTex[1], flip(rotatedTex[2]), rotatedTex[3], flip(rotatedTex[4]), rotatedTex[5], flip(rotatedTex[6]), rotatedTex[7]};
        }
        return flipVertical ? new float[]{rotatedTex[0], flip(rotatedTex[1]), rotatedTex[2], flip(rotatedTex[3]), rotatedTex[4], flip(rotatedTex[5]), rotatedTex[6], flip(rotatedTex[7])} : rotatedTex;
    }

    private static float flip(float i) {
        return i == 0.0f ? 1.0f : 0.0f;
    }
}
