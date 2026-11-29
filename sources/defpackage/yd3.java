package defpackage;
public final class yd3 extends s64 {
    public static final yd3 d;
    public zy2 c;

    static {
        int i = anb.c;
        int i2 = anb.d;
        long j = anb.e;
        String str = anb.a;
        ?? vy2Var = new vy2();
        vy2Var.c = new zy2(i, j, str, i2);
        d = vy2Var;
    }

    @Override
    public final void c(sy2 sy2Var, Runnable runnable) {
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
