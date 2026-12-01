package defpackage;
public final class wd3 extends v64 {
    public static final wd3 d;
    public xy2 c;

    static {
        int i = cpb.c;
        int i2 = cpb.d;
        long j = cpb.e;
        String str = cpb.a;
        ?? ty2Var = new ty2();
        ty2Var.c = new xy2(i, j, str, i2);
        d = ty2Var;
    }

    @Override
    public final void c(qy2 qy2Var, Runnable runnable) {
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
