package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dp */
/* JADX INFO: compiled from: TIOStreamTransport.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1583dp extends AbstractC1585dr {

    /* JADX INFO: renamed from: a */
    protected InputStream f888a;

    /* JADX INFO: renamed from: b */
    protected OutputStream f889b;

    protected C1583dp() {
        this.f888a = null;
        this.f889b = null;
    }

    public C1583dp(InputStream inputStream) {
        this.f888a = null;
        this.f889b = null;
        this.f888a = inputStream;
    }

    public C1583dp(OutputStream outputStream) {
        this.f888a = null;
        this.f889b = null;
        this.f889b = outputStream;
    }

    public C1583dp(InputStream inputStream, OutputStream outputStream) {
        this.f888a = null;
        this.f889b = null;
        this.f888a = inputStream;
        this.f889b = outputStream;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: a */
    public boolean mo1014a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: b */
    public void mo1015b() throws C1586ds {
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: c */
    public void mo1017c() {
        if (this.f888a != null) {
            try {
                this.f888a.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f888a = null;
        }
        if (this.f889b != null) {
            try {
                this.f889b.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f889b = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: a */
    public int mo1013a(byte[] bArr, int i, int i2) throws C1586ds {
        if (this.f888a == null) {
            throw new C1586ds(1, "Cannot read from null inputStream");
        }
        try {
            int i3 = this.f888a.read(bArr, i, i2);
            if (i3 < 0) {
                throw new C1586ds(4);
            }
            return i3;
        } catch (IOException e) {
            throw new C1586ds(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: b */
    public void mo1016b(byte[] bArr, int i, int i2) throws C1586ds {
        if (this.f889b == null) {
            throw new C1586ds(1, "Cannot write to null outputStream");
        }
        try {
            this.f889b.write(bArr, i, i2);
        } catch (IOException e) {
            throw new C1586ds(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: d */
    public void mo1018d() throws C1586ds {
        if (this.f889b == null) {
            throw new C1586ds(1, "Cannot flush null outputStream");
        }
        try {
            this.f889b.flush();
        } catch (IOException e) {
            throw new C1586ds(0, e);
        }
    }
}
