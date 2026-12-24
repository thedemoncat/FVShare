package okhttp3;

import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
abstract class EventListener {
    public static final EventListener NONE = new C17211();

    public interface Factory {
        EventListener create(Call call);
    }

    /* JADX INFO: renamed from: okhttp3.EventListener$1 */
    final class C17211 extends EventListener {
        C17211() {
        }
    }

    EventListener() {
    }

    /* JADX INFO: renamed from: okhttp3.EventListener$2 */
    final class C17222 implements Factory {
        C17222() {
        }

        @Override // okhttp3.EventListener.Factory
        public EventListener create(Call call) {
            return EventListener.this;
        }
    }

    static Factory factory(EventListener listener) {
        return listener.new C17222();
    }

    public void fetchStart(Call call) {
    }

    public void dnsStart(Call call, String domainName) {
    }

    public void dnsEnd(Call call, String domainName, List<InetAddress> inetAddressList, Throwable throwable) {
    }

    public void connectStart(Call call, InetAddress address, int port) {
    }

    public void secureConnectStart(Call call) {
    }

    public void secureConnectEnd(Call call, Handshake handshake, Throwable throwable) {
    }

    public void connectEnd(Call call, InetAddress address, int port, String protocol, Throwable throwable) {
    }

    public void requestHeadersStart(Call call) {
    }

    public void requestHeadersEnd(Call call, Throwable throwable) {
    }

    public void requestBodyStart(Call call) {
    }

    public void requestBodyEnd(Call call, Throwable throwable) {
    }

    public void responseHeadersStart(Call call) {
    }

    public void responseHeadersEnd(Call call, Throwable throwable) {
    }

    public void responseBodyStart(Call call) {
    }

    public void responseBodyEnd(Call call, Throwable throwable) {
    }

    public void fetchEnd(Call call, Throwable throwable) {
    }
}
