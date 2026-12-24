package com.freevisiontech.cameralib.impl.Camera2;

import android.graphics.Rect;
import android.hardware.camera2.params.ColorSpaceTransform;
import android.hardware.camera2.params.RggbChannelVector;
import android.util.Range;

/* JADX INFO: loaded from: classes33.dex */
public class Camera2States {
    Integer awbmode = null;
    Integer afmode = null;
    Integer aemode = null;
    Integer controlmode = null;
    Integer flashmode = null;
    Integer scenemode = null;
    Integer afstate = null;
    Integer aestate = null;
    Integer awbstate = null;
    Integer flashstate = null;
    Integer lenstate = null;
    Integer iso = null;
    Long exposuretime = null;

    /* JADX INFO: renamed from: ev */
    Integer f63ev = null;
    Float focusdistance = null;
    Float focalLen = null;
    RggbChannelVector gain = null;
    ColorSpaceTransform cst = null;
    Integer colorcorrectmode = null;
    Range<Integer> fpsranges = null;
    Long frameduration = null;
    Rect zoom = null;
    Integer opticalvideostabmode = 0;
    Integer digitalvideostabmode = 0;

    public void clear() {
        this.awbmode = null;
        this.afmode = null;
        this.aemode = null;
        this.controlmode = null;
        this.flashmode = null;
        this.scenemode = null;
        this.afstate = null;
        this.aestate = null;
        this.awbstate = null;
        this.flashstate = null;
        this.lenstate = null;
        this.fpsranges = null;
        this.frameduration = null;
        this.iso = null;
        this.exposuretime = null;
        this.f63ev = null;
        this.focusdistance = null;
        this.zoom = null;
        this.focalLen = null;
        this.gain = null;
        this.cst = null;
        this.colorcorrectmode = null;
        this.opticalvideostabmode = 0;
        this.digitalvideostabmode = 0;
    }
}
