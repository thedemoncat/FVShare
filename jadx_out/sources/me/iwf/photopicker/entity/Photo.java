package me.iwf.photopicker.entity;

/* JADX INFO: loaded from: classes50.dex */
public class Photo {

    /* JADX INFO: renamed from: id */
    private int f1188id;
    private String path;

    public Photo(int id, String path) {
        this.f1188id = id;
        this.path = path;
    }

    public Photo() {
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Photo)) {
            return false;
        }
        Photo photo = (Photo) o;
        return this.f1188id == photo.f1188id;
    }

    public int hashCode() {
        return this.f1188id;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getId() {
        return this.f1188id;
    }

    public void setId(int id) {
        this.f1188id = id;
    }
}
