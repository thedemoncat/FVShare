package com.umeng.analytics.social;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public abstract class UMSocialService {

    /* JADX INFO: renamed from: com.umeng.analytics.social.UMSocialService$b */
    public interface InterfaceC1622b {
        /* JADX INFO: renamed from: a */
        void m1201a();

        /* JADX INFO: renamed from: a */
        void m1202a(C1625c c1625c, UMPlatformData... uMPlatformDataArr);
    }

    /* JADX INFO: renamed from: a */
    private static void m1198a(Context context, InterfaceC1622b interfaceC1622b, String str, UMPlatformData... uMPlatformDataArr) {
        if (uMPlatformDataArr != null) {
            try {
                for (UMPlatformData uMPlatformData : uMPlatformDataArr) {
                    if (!uMPlatformData.isValid()) {
                        throw new C1623a("parameter is not valid.");
                    }
                }
            } catch (Exception e) {
                return;
            }
        }
        new AsyncTaskC1621a(AbstractC1627e.m1217a(context, str, uMPlatformDataArr), interfaceC1622b, uMPlatformDataArr).execute(new Void[0]);
    }

    public static void share(Context context, String str, UMPlatformData... uMPlatformDataArr) {
        m1198a(context, null, str, uMPlatformDataArr);
    }

    public static void share(Context context, UMPlatformData... uMPlatformDataArr) {
        m1198a(context, null, null, uMPlatformDataArr);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.social.UMSocialService$a */
    private static class AsyncTaskC1621a extends AsyncTask<Void, Void, C1625c> {

        /* JADX INFO: renamed from: a */
        String f1147a;

        /* JADX INFO: renamed from: b */
        String f1148b;

        /* JADX INFO: renamed from: c */
        InterfaceC1622b f1149c;

        /* JADX INFO: renamed from: d */
        UMPlatformData[] f1150d;

        public AsyncTaskC1621a(String[] strArr, InterfaceC1622b interfaceC1622b, UMPlatformData[] uMPlatformDataArr) {
            this.f1147a = strArr[0];
            this.f1148b = strArr[1];
            this.f1149c = interfaceC1622b;
            this.f1150d = uMPlatformDataArr;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            if (this.f1149c != null) {
                this.f1149c.m1201a();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1625c doInBackground(Void... voidArr) throws Throwable {
            String strM1206a;
            if (TextUtils.isEmpty(this.f1148b)) {
                strM1206a = AbstractC1624b.m1205a(this.f1147a);
            } else {
                strM1206a = AbstractC1624b.m1206a(this.f1147a, this.f1148b);
            }
            try {
                JSONObject jSONObject = new JSONObject(strM1206a);
                int iOptInt = jSONObject.optInt("st");
                C1625c c1625c = new C1625c(iOptInt == 0 ? -404 : iOptInt);
                String strOptString = jSONObject.optString("msg");
                if (!TextUtils.isEmpty(strOptString)) {
                    c1625c.m1209a(strOptString);
                }
                String strOptString2 = jSONObject.optString("data");
                if (!TextUtils.isEmpty(strOptString2)) {
                    c1625c.m1211b(strOptString2);
                    return c1625c;
                }
                return c1625c;
            } catch (Exception e) {
                return new C1625c(-99, e);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(C1625c c1625c) {
            if (this.f1149c != null) {
                this.f1149c.m1202a(c1625c, this.f1150d);
            }
        }
    }
}
