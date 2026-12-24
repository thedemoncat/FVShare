package me.iwf.photopicker;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.entity.Photo;
import me.iwf.photopicker.event.OnItemCheckListener;
import me.iwf.photopicker.fragment.ImagePagerFragment;
import me.iwf.photopicker.fragment.PhotoPickerFragment;

/* JADX INFO: loaded from: classes50.dex */
public class PhotoPickerActivity extends AppCompatActivity {
    static final /* synthetic */ boolean $assertionsDisabled;
    private ImagePagerFragment imagePagerFragment;
    private MenuItem menuDoneItem;
    private PhotoPickerFragment pickerFragment;
    private int maxCount = 9;
    private boolean menuIsInflated = false;
    private boolean showGif = false;
    private int columnNumber = 3;
    private ArrayList<String> originalPhotos = null;

    static {
        $assertionsDisabled = !PhotoPickerActivity.class.desiredAssertionStatus();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boolean showCamera = getIntent().getBooleanExtra("SHOW_CAMERA", true);
        boolean showGif = getIntent().getBooleanExtra("SHOW_GIF", false);
        boolean previewEnabled = getIntent().getBooleanExtra("PREVIEW_ENABLED", true);
        setShowGif(showGif);
        setContentView(C1695R.layout.__picker_activity_photo_picker);
        Toolbar mToolbar = (Toolbar) findViewById(C1695R.id.toolbar);
        setSupportActionBar(mToolbar);
        setTitle(C1695R.string.__picker_title);
        ActionBar actionBar = getSupportActionBar();
        if (!$assertionsDisabled && actionBar == null) {
            throw new AssertionError();
        }
        actionBar.setDisplayHomeAsUpEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            actionBar.setElevation(25.0f);
        }
        this.maxCount = getIntent().getIntExtra("MAX_COUNT", 9);
        this.columnNumber = getIntent().getIntExtra("column", 3);
        this.originalPhotos = getIntent().getStringArrayListExtra("ORIGINAL_PHOTOS");
        this.pickerFragment = (PhotoPickerFragment) getSupportFragmentManager().findFragmentByTag("tag");
        if (this.pickerFragment == null) {
            this.pickerFragment = PhotoPickerFragment.newInstance(showCamera, showGif, previewEnabled, this.columnNumber, this.maxCount, this.originalPhotos);
            getSupportFragmentManager().beginTransaction().replace(C1695R.id.container, this.pickerFragment, "tag").commit();
            getSupportFragmentManager().executePendingTransactions();
        }
        this.pickerFragment.getPhotoGridAdapter().setOnItemCheckListener(new C16931());
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.PhotoPickerActivity$1 */
    class C16931 implements OnItemCheckListener {
        C16931() {
        }

        @Override // me.iwf.photopicker.event.OnItemCheckListener
        public boolean onItemCheck(int position, Photo photo, int selectedItemCount) {
            PhotoPickerActivity.this.menuDoneItem.setEnabled(selectedItemCount > 0);
            if (PhotoPickerActivity.this.maxCount <= 1) {
                List<String> photos = PhotoPickerActivity.this.pickerFragment.getPhotoGridAdapter().getSelectedPhotos();
                if (photos.contains(photo.getPath())) {
                    return true;
                }
                photos.clear();
                PhotoPickerActivity.this.pickerFragment.getPhotoGridAdapter().notifyDataSetChanged();
                return true;
            }
            if (selectedItemCount <= PhotoPickerActivity.this.maxCount) {
                PhotoPickerActivity.this.menuDoneItem.setTitle(PhotoPickerActivity.this.getString(C1695R.string.__picker_done_with_count, new Object[]{Integer.valueOf(selectedItemCount), Integer.valueOf(PhotoPickerActivity.this.maxCount)}));
                return true;
            }
            Toast.makeText(PhotoPickerActivity.this.getActivity(), PhotoPickerActivity.this.getString(C1695R.string.__picker_over_max_count_tips, new Object[]{Integer.valueOf(PhotoPickerActivity.this.maxCount)}), 1).show();
            return false;
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.PhotoPickerActivity$2 */
    class RunnableC16942 implements Runnable {
        RunnableC16942() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PhotoPickerActivity.this.getSupportFragmentManager().getBackStackEntryCount() > 0) {
                PhotoPickerActivity.this.getSupportFragmentManager().popBackStack();
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.imagePagerFragment != null && this.imagePagerFragment.isVisible()) {
            this.imagePagerFragment.runExitAnimation(new RunnableC16942());
        } else {
            super.onBackPressed();
        }
    }

    public void addImagePagerFragment(ImagePagerFragment imagePagerFragment) {
        this.imagePagerFragment = imagePagerFragment;
        getSupportFragmentManager().beginTransaction().replace(C1695R.id.container, this.imagePagerFragment).addToBackStack(null).commit();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.menuIsInflated) {
            return false;
        }
        getMenuInflater().inflate(C1695R.menu.__picker_menu_picker, menu);
        this.menuDoneItem = menu.findItem(C1695R.id.done);
        if (this.originalPhotos != null && this.originalPhotos.size() > 0) {
            this.menuDoneItem.setEnabled(true);
            this.menuDoneItem.setTitle(getString(C1695R.string.__picker_done_with_count, new Object[]{Integer.valueOf(this.originalPhotos.size()), Integer.valueOf(this.maxCount)}));
        } else {
            this.menuDoneItem.setEnabled(false);
        }
        this.menuIsInflated = true;
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == 16908332) {
            super.onBackPressed();
            return true;
        }
        if (item.getItemId() == C1695R.id.done) {
            Intent intent = new Intent();
            ArrayList<String> selectedPhotos = this.pickerFragment.getPhotoGridAdapter().getSelectedPhotoPaths();
            intent.putStringArrayListExtra("SELECTED_PHOTOS", selectedPhotos);
            setResult(-1, intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public PhotoPickerActivity getActivity() {
        return this;
    }

    public boolean isShowGif() {
        return this.showGif;
    }

    public void setShowGif(boolean showGif) {
        this.showGif = showGif;
    }
}
