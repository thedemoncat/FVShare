package com.freevisiontech.fvmobile.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVAboutAppActivity;
import com.freevisiontech.fvmobile.utility.DataCleanManager;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleUpgradeUtil;
import java.io.File;

/* JADX INFO: loaded from: classes33.dex */
public class FVSettingFragment extends Fragment {
    private FirstSettingAdapter firstSettingAdapter;

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756129})
    ImageView img_right;

    @Bind({2131755794})
    ListView listViewFirst;

    @Bind({2131756127})
    TextView tv_center_title;

    @Bind({2131756128})
    TextView tv_right;
    private int[] stringone = {2131296313, 2131296753, 2131296278};
    private int[] imagesone = {2130903370, 2130903392, 2130903084};

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968723, container, false);
        ButterKnife.bind(this, view);
        initTitle();
        initView();
        return view;
    }

    private void initView() {
        this.firstSettingAdapter = new FirstSettingAdapter(getActivity(), this.stringone, this.imagesone);
        this.listViewFirst.setAdapter((ListAdapter) this.firstSettingAdapter);
        this.listViewFirst.setOnItemClickListener(new C08421());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVSettingFragment$1 */
    class C08421 implements AdapterView.OnItemClickListener {
        C08421() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
            switch (i) {
                case 0:
                    FVSettingFragment.this.cleanDialog();
                    break;
                case 1:
                    FVSettingFragment.openBrowser(FVSettingFragment.this.getActivity(), "");
                    break;
                case 2:
                    Intent intent = new Intent(FVSettingFragment.this.getActivity(), (Class<?>) FVAboutAppActivity.class);
                    FVSettingFragment.this.startActivity(intent);
                    break;
            }
        }
    }

    public static void openBrowser(Context context, String url) {
        String url2;
        if (Util.isZh(context)) {
            if (Util.isZhFanTi(context)) {
                url2 = "http://www.freevisiontech.com:8080/oss/help/SelectModelFanti.html";
            } else {
                url2 = "http://www.freevisiontech.com:8080/oss/help/SelectModel.html";
            }
        } else {
            url2 = "http://www.freevisiontech.com:8080/oss/help/SelectModelEnglish.html";
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(url2));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            intent.resolveActivity(context.getPackageManager());
            context.startActivity(Intent.createChooser(intent, context.getString(2131296450)));
        } else {
            Toast.makeText(context.getApplicationContext(), context.getString(2131296449), 0).show();
        }
    }

    private void initTitle() {
        this.img_back.setVisibility(8);
        this.tv_center_title.setVisibility(0);
        this.tv_center_title.setText(getResources().getString(2131296277));
        this.tv_right.setVisibility(8);
        this.img_right.setVisibility(8);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ButterKnife.unbind(this);
    }

    private class FirstSettingAdapter extends BaseAdapter {
        private Context context;
        private int[] img;
        private int[] str;

        FirstSettingAdapter(Context context, int[] string, int[] image) {
            this.context = context;
            this.str = string;
            this.img = image;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (this.str == null) {
                return 0;
            }
            return this.str.length;
        }

        @Override // android.widget.Adapter
        public String getItem(int position) {
            if (this.str == null) {
                return null;
            }
            return FVSettingFragment.this.getString(this.str[position]);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;
            if (convertView != null) {
                holder = (ViewHolder) convertView.getTag();
            } else {
                convertView = View.inflate(this.context, 2130968669, null);
                holder = new ViewHolder();
                convertView.setTag(holder);
                holder.txt_mode = (TextView) convertView.findViewById(2131755562);
                holder.txt_info = (TextView) convertView.findViewById(2131755564);
                holder.img_scan = (ImageView) convertView.findViewById(2131755561);
            }
            holder.txt_mode.setText(FVSettingFragment.this.getString(this.str[position]));
            holder.img_scan.setImageResource(this.img[position]);
            if (position == 0) {
                try {
                    String cacheSize = DataCleanManager.getTotalCacheSize(FVSettingFragment.this.getActivity());
                    if (!Util.isEmpty(cacheSize)) {
                        holder.txt_info.setText(cacheSize);
                        holder.txt_info.setVisibility(0);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                holder.txt_info.setVisibility(0);
            }
            return convertView;
        }

        class ViewHolder {
            ImageView img_scan;
            TextView txt_info;
            TextView txt_mode;

            ViewHolder() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(2131296652);
        builder.setNegativeButton(2131296474, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC08432());
        builder.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVSettingFragment$2 */
    class DialogInterfaceOnClickListenerC08432 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC08432() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DataCleanManager.clearAllCache(FVSettingFragment.this.getActivity());
            FVSettingFragment.this.firstSettingAdapter.notifyDataSetChanged();
            FVSettingFragment.this.cleanAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanAd() {
        String adPath = new BleUpgradeUtil().getFileDir() + "ad/ad.jpg";
        File adFile = new File(adPath);
        if (adFile.exists()) {
            adFile.delete();
        }
    }
}
