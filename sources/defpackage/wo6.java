package defpackage;
public final class wo6 implements d46 {
    public static final wo6 a = new Object();
    public static final cv8 b = new cv8("kotlin.Long", bv8.e);

    @Override
    public final void b(d50 d50Var, Object obj) {
        d50Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(iii iiiVar) {
        return Long.valueOf(iiiVar.f());
    }

    @Override
    public final uga d() {
        return b;
    }
}
