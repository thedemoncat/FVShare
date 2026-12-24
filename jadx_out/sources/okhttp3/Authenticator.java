package okhttp3;

import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes30.dex */
public interface Authenticator {
    public static final Authenticator NONE = new C17121();

    @Nullable
    Request authenticate(Route route, Response response) throws IOException;

    /* JADX INFO: renamed from: okhttp3.Authenticator$1 */
    final class C17121 implements Authenticator {
        C17121() {
        }

        @Override // okhttp3.Authenticator
        public Request authenticate(Route route, Response response) {
            return null;
        }
    }
}
