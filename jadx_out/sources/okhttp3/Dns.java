package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public interface Dns {
    public static final Dns SYSTEM = new C17201();

    List<InetAddress> lookup(String str) throws UnknownHostException;

    /* JADX INFO: renamed from: okhttp3.Dns$1 */
    final class C17201 implements Dns {
        C17201() {
        }

        @Override // okhttp3.Dns
        public List<InetAddress> lookup(String hostname) throws UnknownHostException {
            if (hostname == null) {
                throw new UnknownHostException("hostname == null");
            }
            return Arrays.asList(InetAddress.getAllByName(hostname));
        }
    }
}
