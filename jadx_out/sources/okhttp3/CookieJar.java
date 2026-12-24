package okhttp3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public interface CookieJar {
    public static final CookieJar NO_COOKIES = new C17191();

    List<Cookie> loadForRequest(HttpUrl httpUrl);

    void saveFromResponse(HttpUrl httpUrl, List<Cookie> list);

    /* JADX INFO: renamed from: okhttp3.CookieJar$1 */
    final class C17191 implements CookieJar {
        C17191() {
        }

        @Override // okhttp3.CookieJar
        public void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
        }

        @Override // okhttp3.CookieJar
        public List<Cookie> loadForRequest(HttpUrl url) {
            return Collections.emptyList();
        }
    }
}
