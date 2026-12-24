package com.freevisiontech.fvmobile.bean;

/* JADX INFO: loaded from: classes33.dex */
public class SceneModeBean {
    private boolean isChecked = false;
    private int resourceId;
    private String sceneMode;
    private String sceneName;

    public SceneModeBean(String sceneName, int resourceId, String sceneMode) {
        this.sceneName = sceneName;
        this.resourceId = resourceId;
        this.sceneMode = sceneMode;
    }

    public String getSceneName() {
        return this.sceneName;
    }

    public void setText(String sceneName) {
        this.sceneName = sceneName;
    }

    public int getResourceId() {
        return this.resourceId;
    }

    public void setResourceId(int resourceId) {
        this.resourceId = resourceId;
    }

    public String getSceneMode() {
        return this.sceneMode;
    }

    public void setSceneMode(String sceneMode) {
        this.sceneMode = sceneMode;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean checked) {
        this.isChecked = checked;
    }
}
