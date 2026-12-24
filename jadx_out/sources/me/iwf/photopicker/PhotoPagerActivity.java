package me.iwf.photopicker;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.design.widget.Snackbar;
import android.support.v4.view.ViewPager;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.util.List;
import me.iwf.photopicker.fragment.ImagePagerFragment;

/* JADX INFO: loaded from: classes50.dex */
public class PhotoPagerActivity extends AppCompatActivity {
    private ActionBar actionBar;
    private ImagePagerFragment pagerFragment;
    private boolean showDelete;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C1695R.layout.__picker_activity_photo_pager);
        int currentItem = getIntent().getIntExtra("current_item", 0);
        List<String> paths = getIntent().getStringArrayListExtra("photos");
        this.showDelete = getIntent().getBooleanExtra("show_delete", true);
        if (this.pagerFragment == null) {
            this.pagerFragment = (ImagePagerFragment) getSupportFragmentManager().findFragmentById(C1695R.id.photoPagerFragment);
        }
        this.pagerFragment.setPhotos(paths, currentItem);
        Toolbar mToolbar = (Toolbar) findViewById(C1695R.id.toolbar);
        setSupportActionBar(mToolbar);
        this.actionBar = getSupportActionBar();
        if (this.actionBar != null) {
            this.actionBar.setDisplayHomeAsUpEnabled(true);
            updateActionBarTitle();
            if (Build.VERSION.SDK_INT >= 21) {
                this.actionBar.setElevation(25.0f);
            }
        }
        this.pagerFragment.getViewPager().addOnPageChangeListener(new C16891());
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.PhotoPagerActivity$1 */
    class C16891 extends ViewPager.SimpleOnPageChangeListener {
        C16891() {
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            PhotoPagerActivity.this.updateActionBarTitle();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.showDelete) {
            getMenuInflater().inflate(C1695R.menu.__picker_menu_preview, menu);
            return true;
        }
        return true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("SELECTED_PHOTOS", this.pagerFragment.getPaths());
        setResult(-1, intent);
        finish();
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (item.getItemId() == C1695R.id.delete) {
            int index = this.pagerFragment.getCurrentItem();
            String deletedPath = this.pagerFragment.getPaths().get(index);
            Snackbar snackbar = Snackbar.make(this.pagerFragment.getView(), C1695R.string.__picker_deleted_a_photo, 0);
            if (this.pagerFragment.getPaths().size() <= 1) {
                new AlertDialog.Builder(this).setTitle(C1695R.string.__picker_confirm_to_delete).setPositiveButton(C1695R.string.__picker_yes, new DialogInterfaceOnClickListenerC16913(index)).setNegativeButton(C1695R.string.__picker_cancel, new DialogInterfaceOnClickListenerC16902()).show();
            } else {
                snackbar.show();
                this.pagerFragment.getPaths().remove(index);
                this.pagerFragment.getViewPager().getAdapter().notifyDataSetChanged();
            }
            snackbar.setAction(C1695R.string.__picker_undo, new ViewOnClickListenerC16924(index, deletedPath));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.PhotoPagerActivity$3 */
    class DialogInterfaceOnClickListenerC16913 implements DialogInterface.OnClickListener {
        final /* synthetic */ int val$index;

        DialogInterfaceOnClickListenerC16913(int i) {
            this.val$index = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            PhotoPagerActivity.this.pagerFragment.getPaths().remove(this.val$index);
            PhotoPagerActivity.this.pagerFragment.getViewPager().getAdapter().notifyDataSetChanged();
            PhotoPagerActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.PhotoPagerActivity$2 */
    class DialogInterfaceOnClickListenerC16902 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC16902() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.PhotoPagerActivity$4 */
    class ViewOnClickListenerC16924 implements View.OnClickListener {
        final /* synthetic */ String val$deletedPath;
        final /* synthetic */ int val$index;

        ViewOnClickListenerC16924(int i, String str) {
            this.val$index = i;
            this.val$deletedPath = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PhotoPagerActivity.this.pagerFragment.getPaths().size() > 0) {
                PhotoPagerActivity.this.pagerFragment.getPaths().add(this.val$index, this.val$deletedPath);
            } else {
                PhotoPagerActivity.this.pagerFragment.getPaths().add(this.val$deletedPath);
            }
            PhotoPagerActivity.this.pagerFragment.getViewPager().getAdapter().notifyDataSetChanged();
            PhotoPagerActivity.this.pagerFragment.getViewPager().setCurrentItem(this.val$index, true);
        }
    }

    public void updateActionBarTitle() {
        if (this.actionBar != null) {
            this.actionBar.setTitle(getString(C1695R.string.__picker_image_index, new Object[]{Integer.valueOf(this.pagerFragment.getViewPager().getCurrentItem() + 1), Integer.valueOf(this.pagerFragment.getPaths().size())}));
        }
    }
}
