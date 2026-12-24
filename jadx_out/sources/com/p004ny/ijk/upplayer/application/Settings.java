package com.p004ny.ijk.upplayer.application;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.p004ny.ijk.upplayer.C1437R;

/* JADX INFO: loaded from: classes39.dex */
public class Settings {
    public static final int PV_PLAYER__AndroidMediaPlayer = 1;
    public static final int PV_PLAYER__Auto = 0;
    public static final int PV_PLAYER__IjkExoMediaPlayer = 3;
    public static final int PV_PLAYER__IjkMediaPlayer = 2;
    private Context mAppContext;
    private SharedPreferences mSharedPreferences;

    public Settings(Context context) {
        this.mAppContext = context.getApplicationContext();
        this.mSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mAppContext);
    }

    public boolean getEnableBackgroundPlay() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_enable_background_play);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public int getPlayer() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_player);
        int value = this.mSharedPreferences.getInt(key, 2);
        return value;
    }

    public boolean getUsingMediaCodec() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_using_media_codec);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public boolean getUsingMediaCodecAutoRotate() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_using_media_codec_auto_rotate);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public boolean getMediaCodecHandleResolutionChange() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_media_codec_handle_resolution_change);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public boolean getUsingOpenSLES() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_using_opensl_es);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public String getPixelFormat() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_pixel_format);
        return this.mSharedPreferences.getString(key, "");
    }

    public boolean getEnableNoView() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_enable_no_view);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public boolean getEnableSurfaceView() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_enable_surface_view);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public boolean getEnableTextureView() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_enable_texture_view);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public boolean getEnableDetachedSurfaceTextureView() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_enable_detached_surface_texture);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public boolean getUsingMediaDataSource() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_using_mediadatasource);
        return this.mSharedPreferences.getBoolean(key, false);
    }

    public String getLastDirectory() {
        String key = this.mAppContext.getString(C1437R.string.pref_key_last_directory);
        return this.mSharedPreferences.getString(key, "/");
    }

    public void setLastDirectory(String path) {
        String key = this.mAppContext.getString(C1437R.string.pref_key_last_directory);
        this.mSharedPreferences.edit().putString(key, path).apply();
    }
}
