package defpackage;
public final class zbe {
    public static final zbe c;
    public static final zbe d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (rce.f) {
            d = null;
            c = null;
            return;
        }
        d = new zbe(false, null);
        c = new zbe(true, null);
    }

    public zbe(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
