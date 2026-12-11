package defpackage;
public final class ye3 extends w74 {
    public static final ye3 d;
    public xz2 c;

    static {
        int i = hsb.c;
        int i2 = hsb.d;
        long j = hsb.e;
        String str = hsb.a;
        ?? tz2Var = new tz2();
        tz2Var.c = new xz2(i, j, str, i2);
        d = tz2Var;
    }

    @Override
    public final void c(qz2 qz2Var, Runnable runnable) {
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
