package defpackage;
public final class yj6 implements dz5 {
    public static final yj6 a = new Object();
    public static final cp8 b = new cp8("kotlin.Long", bp8.e);

    @Override
    public final void b(c40 c40Var, Object obj) {
        c40Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(hof hofVar) {
        return Long.valueOf(hofVar.g());
    }

    @Override
    public final hba d() {
        return b;
    }
}
