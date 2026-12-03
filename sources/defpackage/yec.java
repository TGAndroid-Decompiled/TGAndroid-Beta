package defpackage;
public final class yec implements hz2, iz2 {
    public static final yec a = new Object();

    @Override
    public final Object fold(Object obj, zu4 zu4Var) {
        return zu4Var.invoke(obj, this);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return jke.a(this, iz2Var);
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        return jke.b(this, iz2Var);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return jke.c(this, jz2Var);
    }

    @Override
    public final iz2 getKey() {
        return this;
    }
}
