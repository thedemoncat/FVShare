package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bp */
/* JADX INFO: compiled from: AdvertisingId.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1529bp {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bp$a */
    /* JADX INFO: compiled from: AdvertisingId.java */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final String f655a;

        /* JADX INFO: renamed from: b */
        private final boolean f656b;

        a(String str, boolean z) {
            this.f655a = str;
            this.f656b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public String m676b() {
            return this.f655a;
        }

        /* JADX INFO: renamed from: a */
        public boolean m677a() {
            return this.f656b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m673a(Context context) {
        try {
            a aVarM674b = m674b(context);
            if (aVarM674b == null) {
                return null;
            }
            return aVarM674b.m676b();
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static a m674b(Context context) throws Exception {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            b bVar = new b(null);
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                if (context.bindService(intent, bVar, 1)) {
                    try {
                        c cVar = new c(bVar.m678a());
                        a aVar = new a(cVar.m679a(), cVar.m680a(true));
                        context.unbindService(bVar);
                        return aVar;
                    } catch (Exception e) {
                        throw e;
                    }
                }
                throw new IOException("Google Play connection failed");
            } catch (Throwable th) {
                context.unbindService(bVar);
                throw th;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bp$b */
    /* JADX INFO: compiled from: AdvertisingId.java */
    private static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f657a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f658b;

        private b() {
            this.f657a = false;
            this.f658b = new LinkedBlockingQueue<>(1);
        }

        /* synthetic */ b(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f658b.put(iBinder);
            } catch (InterruptedException e) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        /* JADX INFO: renamed from: a */
        public IBinder m678a() throws InterruptedException {
            if (this.f657a) {
                throw new IllegalStateException();
            }
            this.f657a = true;
            return this.f658b.take();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bp$c */
    /* JADX INFO: compiled from: AdvertisingId.java */
    private static final class c implements IInterface {

        /* JADX INFO: renamed from: a */
        private IBinder f659a;

        public c(IBinder iBinder) {
            this.f659a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f659a;
        }

        /* JADX INFO: renamed from: a */
        public String m679a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f659a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m680a(boolean z) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z ? 1 : 0);
                this.f659a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
