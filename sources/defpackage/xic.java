package defpackage;
public final class xic implements b03, c03 {
    public static final xic a = new Object();

    @Override
    public final Object fold(Object obj, ew4 ew4Var) {
        return ew4Var.invoke(obj, this);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return noe.a(this, c03Var);
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return noe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return noe.c(this, d03Var);
    }

    @Override
    public final c03 getKey() {
        return this;
    }
}
