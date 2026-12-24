package butterknife.internal;

/* JADX INFO: loaded from: classes53.dex */
final class FieldResourceBinding {

    /* JADX INFO: renamed from: id */
    private final int f33id;
    private final String method;
    private final String name;

    FieldResourceBinding(int id, String name, String method) {
        this.f33id = id;
        this.name = name;
        this.method = method;
    }

    public int getId() {
        return this.f33id;
    }

    public String getName() {
        return this.name;
    }

    public String getMethod() {
        return this.method;
    }
}
