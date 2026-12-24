package me.iwf.photopicker.entity;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.utils.FileUtils;

/* JADX INFO: loaded from: classes50.dex */
public class PhotoDirectory {
    private String coverPath;
    private long dateAdded;

    /* JADX INFO: renamed from: id */
    private String f1189id;
    private String name;
    private List<Photo> photos = new ArrayList();

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PhotoDirectory)) {
            return false;
        }
        PhotoDirectory directory = (PhotoDirectory) o;
        boolean hasId = !TextUtils.isEmpty(this.f1189id);
        boolean otherHasId = !TextUtils.isEmpty(directory.f1189id);
        if (hasId && otherHasId && TextUtils.equals(this.f1189id, directory.f1189id)) {
            return TextUtils.equals(this.name, directory.name);
        }
        return false;
    }

    public int hashCode() {
        if (TextUtils.isEmpty(this.f1189id)) {
            if (TextUtils.isEmpty(this.name)) {
                return 0;
            }
            return this.name.hashCode();
        }
        int result = this.f1189id.hashCode();
        if (!TextUtils.isEmpty(this.name)) {
            return (result * 31) + this.name.hashCode();
        }
        return result;
    }

    public String getId() {
        return this.f1189id;
    }

    public void setId(String id) {
        this.f1189id = id;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String coverPath) {
        this.coverPath = coverPath;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getDateAdded() {
        return this.dateAdded;
    }

    public void setDateAdded(long dateAdded) {
        this.dateAdded = dateAdded;
    }

    public List<Photo> getPhotos() {
        return this.photos;
    }

    public void setPhotos(List<Photo> photos) {
        if (photos != null) {
            int j = 0;
            int num = photos.size();
            for (int i = 0; i < num; i++) {
                Photo p = photos.get(j);
                if (p == null || !FileUtils.fileIsExists(p.getPath())) {
                    photos.remove(j);
                } else {
                    j++;
                }
            }
            this.photos = photos;
        }
    }

    public List<String> getPhotoPaths() {
        List<String> paths = new ArrayList<>(this.photos.size());
        for (Photo photo : this.photos) {
            paths.add(photo.getPath());
        }
        return paths;
    }

    public void addPhoto(int id, String path) {
        if (FileUtils.fileIsExists(path)) {
            this.photos.add(new Photo(id, path));
        }
    }
}
