package me.iwf.photopicker.fragment;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.ListPopupWindow;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.C1695R;
import me.iwf.photopicker.PhotoPickerActivity;
import me.iwf.photopicker.adapter.PhotoGridAdapter;
import me.iwf.photopicker.adapter.PopupDirectoryListAdapter;
import me.iwf.photopicker.entity.Photo;
import me.iwf.photopicker.entity.PhotoDirectory;
import me.iwf.photopicker.event.OnPhotoClickListener;
import me.iwf.photopicker.utils.AndroidLifecycleUtils;
import me.iwf.photopicker.utils.ImageCaptureManager;
import me.iwf.photopicker.utils.MediaStoreHelper;
import me.iwf.photopicker.utils.PermissionsUtils;

/* JADX INFO: loaded from: classes50.dex */
public class PhotoPickerFragment extends Fragment {
    public static int COUNT_MAX = 4;
    private static final String EXTRA_CAMERA = "camera";
    private static final String EXTRA_COLUMN = "column";
    private static final String EXTRA_COUNT = "count";
    private static final String EXTRA_GIF = "gif";
    private static final String EXTRA_ORIGIN = "origin";
    private int SCROLL_THRESHOLD = 30;
    private ImageCaptureManager captureManager;
    int column;
    private List<PhotoDirectory> directories;
    private PopupDirectoryListAdapter listAdapter;
    private ListPopupWindow listPopupWindow;
    private RequestManager mGlideRequestManager;
    private ArrayList<String> originalPhotos;
    private PhotoGridAdapter photoGridAdapter;

    public static PhotoPickerFragment newInstance(boolean showCamera, boolean showGif, boolean previewEnable, int column, int maxCount, ArrayList<String> originalPhotos) {
        Bundle args = new Bundle();
        args.putBoolean("camera", showCamera);
        args.putBoolean("gif", showGif);
        args.putBoolean("PREVIEW_ENABLED", previewEnable);
        args.putInt("column", column);
        args.putInt("count", maxCount);
        args.putStringArrayList("origin", originalPhotos);
        PhotoPickerFragment fragment = new PhotoPickerFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        this.mGlideRequestManager = Glide.with(this);
        this.directories = new ArrayList();
        this.originalPhotos = getArguments().getStringArrayList("origin");
        this.column = getArguments().getInt("column", 3);
        boolean showCamera = getArguments().getBoolean("camera", true);
        boolean previewEnable = getArguments().getBoolean("PREVIEW_ENABLED", true);
        this.photoGridAdapter = new PhotoGridAdapter(getActivity(), this.mGlideRequestManager, this.directories, this.originalPhotos, this.column);
        this.photoGridAdapter.setShowCamera(showCamera);
        this.photoGridAdapter.setPreviewEnable(previewEnable);
        this.listAdapter = new PopupDirectoryListAdapter(this.mGlideRequestManager, this.directories);
        Bundle mediaStoreArgs = new Bundle();
        boolean showGif = getArguments().getBoolean("gif");
        mediaStoreArgs.putBoolean("SHOW_GIF", showGif);
        MediaStoreHelper.getPhotoDirs(getActivity(), mediaStoreArgs, new C17041());
        this.captureManager = new ImageCaptureManager(getActivity());
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.PhotoPickerFragment$1 */
    class C17041 implements MediaStoreHelper.PhotosResultCallback {
        C17041() {
        }

        @Override // me.iwf.photopicker.utils.MediaStoreHelper.PhotosResultCallback
        public void onResultCallback(List<PhotoDirectory> dirs) {
            PhotoPickerFragment.this.directories.clear();
            PhotoPickerFragment.this.directories.addAll(dirs);
            PhotoPickerFragment.this.photoGridAdapter.notifyDataSetChanged();
            PhotoPickerFragment.this.listAdapter.notifyDataSetChanged();
            PhotoPickerFragment.this.adjustHeight();
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(C1695R.layout.__picker_fragment_photo_picker, container, false);
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C1695R.id.rv_photos);
        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(this.column, 1);
        layoutManager.setGapStrategy(2);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(this.photoGridAdapter);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        Button btSwitchDirectory = (Button) rootView.findViewById(C1695R.id.button);
        this.listPopupWindow = new ListPopupWindow(getActivity());
        this.listPopupWindow.setWidth(-1);
        this.listPopupWindow.setAnchorView(btSwitchDirectory);
        this.listPopupWindow.setAdapter(this.listAdapter);
        this.listPopupWindow.setModal(true);
        this.listPopupWindow.setDropDownGravity(80);
        this.listPopupWindow.setOnItemClickListener(new C17052(btSwitchDirectory));
        this.photoGridAdapter.setOnPhotoClickListener(new C17063());
        this.photoGridAdapter.setOnCameraClickListener(new ViewOnClickListenerC17074());
        btSwitchDirectory.setOnClickListener(new ViewOnClickListenerC17085());
        recyclerView.addOnScrollListener(new C17096());
        return rootView;
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.PhotoPickerFragment$2 */
    class C17052 implements AdapterView.OnItemClickListener {
        final /* synthetic */ Button val$btSwitchDirectory;

        C17052(Button button) {
            this.val$btSwitchDirectory = button;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            PhotoPickerFragment.this.listPopupWindow.dismiss();
            PhotoDirectory directory = (PhotoDirectory) PhotoPickerFragment.this.directories.get(position);
            this.val$btSwitchDirectory.setText(directory.getName());
            PhotoPickerFragment.this.photoGridAdapter.setCurrentDirectoryIndex(position);
            PhotoPickerFragment.this.photoGridAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.PhotoPickerFragment$3 */
    class C17063 implements OnPhotoClickListener {
        C17063() {
        }

        @Override // me.iwf.photopicker.event.OnPhotoClickListener
        public void onClick(View v, int position, boolean showCamera) {
            int index = showCamera ? position - 1 : position;
            List<String> photos = PhotoPickerFragment.this.photoGridAdapter.getCurrentPhotoPaths();
            int[] screenLocation = new int[2];
            v.getLocationOnScreen(screenLocation);
            ImagePagerFragment imagePagerFragment = ImagePagerFragment.newInstance(photos, index, screenLocation, v.getWidth(), v.getHeight());
            ((PhotoPickerActivity) PhotoPickerFragment.this.getActivity()).addImagePagerFragment(imagePagerFragment);
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.PhotoPickerFragment$4 */
    class ViewOnClickListenerC17074 implements View.OnClickListener {
        ViewOnClickListenerC17074() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PermissionsUtils.checkCameraPermission(PhotoPickerFragment.this) && PermissionsUtils.checkWriteStoragePermission(PhotoPickerFragment.this)) {
                PhotoPickerFragment.this.openCamera();
            }
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.PhotoPickerFragment$5 */
    class ViewOnClickListenerC17085 implements View.OnClickListener {
        ViewOnClickListenerC17085() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (PhotoPickerFragment.this.listPopupWindow.isShowing()) {
                PhotoPickerFragment.this.listPopupWindow.dismiss();
            } else if (!PhotoPickerFragment.this.getActivity().isFinishing()) {
                PhotoPickerFragment.this.adjustHeight();
                PhotoPickerFragment.this.listPopupWindow.show();
            }
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.PhotoPickerFragment$6 */
    class C17096 extends RecyclerView.OnScrollListener {
        C17096() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            super.onScrolled(recyclerView, dx, dy);
            if (Math.abs(dy) > PhotoPickerFragment.this.SCROLL_THRESHOLD) {
                PhotoPickerFragment.this.mGlideRequestManager.pauseRequests();
            } else {
                PhotoPickerFragment.this.resumeRequestsIfNotDestroyed();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0) {
                PhotoPickerFragment.this.resumeRequestsIfNotDestroyed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCamera() {
        try {
            Intent intent = this.captureManager.dispatchTakePictureIntent();
            startActivityForResult(intent, 1);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1 && resultCode == -1) {
            if (this.captureManager == null) {
                FragmentActivity activity = getActivity();
                this.captureManager = new ImageCaptureManager(activity);
            }
            this.captureManager.galleryAddPic();
            if (this.directories.size() > 0) {
                String path = this.captureManager.getCurrentPhotoPath();
                PhotoDirectory directory = this.directories.get(0);
                directory.getPhotos().add(0, new Photo(path.hashCode(), path));
                directory.setCoverPath(path);
                this.photoGridAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (grantResults.length > 0 && grantResults[0] == 0) {
            switch (requestCode) {
                case 1:
                case 3:
                    if (PermissionsUtils.checkWriteStoragePermission(this) && PermissionsUtils.checkCameraPermission(this)) {
                        openCamera();
                        break;
                    }
                    break;
            }
        }
    }

    public PhotoGridAdapter getPhotoGridAdapter() {
        return this.photoGridAdapter;
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        this.captureManager.onSaveInstanceState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override // android.support.v4.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        this.captureManager.onRestoreInstanceState(savedInstanceState);
        super.onViewStateRestored(savedInstanceState);
    }

    public ArrayList<String> getSelectedPhotoPaths() {
        return this.photoGridAdapter.getSelectedPhotoPaths();
    }

    public void adjustHeight() {
        if (this.listAdapter != null) {
            int count = this.listAdapter.getCount();
            if (count >= COUNT_MAX) {
                count = COUNT_MAX;
            }
            if (this.listPopupWindow != null) {
                this.listPopupWindow.setHeight(getResources().getDimensionPixelOffset(C1695R.dimen.__picker_item_directory_height) * count);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.directories != null) {
            for (PhotoDirectory directory : this.directories) {
                directory.getPhotoPaths().clear();
                directory.getPhotos().clear();
                directory.setPhotos(null);
            }
            this.directories.clear();
            this.directories = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeRequestsIfNotDestroyed() {
        if (AndroidLifecycleUtils.canLoadImage(this)) {
            this.mGlideRequestManager.resumeRequests();
        }
    }
}
