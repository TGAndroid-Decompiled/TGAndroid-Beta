package defpackage;
public final class ywd {
    public static final ywd c;
    public static final ywd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (qxd.f) {
            d = null;
            c = null;
            return;
        }
        d = new ywd(false, null);
        c = new ywd(true, null);
    }

    public ywd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
