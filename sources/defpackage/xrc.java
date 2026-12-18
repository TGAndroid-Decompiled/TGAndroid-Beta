package defpackage;
public final class xrc implements g13, h13 {
    public static final xrc a = new Object();

    @Override
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(obj, this);
    }

    @Override
    public final g13 get(h13 h13Var) {
        return f0f.a(this, h13Var);
    }

    @Override
    public final i13 minusKey(h13 h13Var) {
        return f0f.b(this, h13Var);
    }

    @Override
    public final i13 plus(i13 i13Var) {
        return f0f.c(this, i13Var);
    }

    @Override
    public final h13 getKey() {
        return this;
    }
}
