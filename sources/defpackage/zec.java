package defpackage;
public final class zec implements iz2, jz2 {
    public static final zec a = new Object();

    @Override
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    @Override
    public final iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override
    public final kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    @Override
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }

    @Override
    public final jz2 getKey() {
        return this;
    }
}
