package defpackage;
public final class zc3 extends x54 {
    public static final zc3 d;
    public cy2 c;

    static {
        int i = omb.c;
        int i2 = omb.d;
        long j = omb.e;
        String str = omb.a;
        ?? yx2Var = new yx2();
        yx2Var.c = new cy2(i, j, str, i2);
        d = yx2Var;
    }

    @Override
    public final void c(vx2 vx2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
