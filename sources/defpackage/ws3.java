package defpackage;
public final class ws3 implements kz2 {
    public final kz2 a;
    public final Throwable b;

    public ws3(kz2 kz2Var, Throwable th) {
        this.a = kz2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, bv4 bv4Var) {
        return this.a.fold(obj, bv4Var);
    }

    @Override
    public final iz2 get(jz2 jz2Var) {
        return this.a.get(jz2Var);
    }

    @Override
    public final kz2 minusKey(jz2 jz2Var) {
        return this.a.minusKey(jz2Var);
    }

    @Override
    public final kz2 plus(kz2 kz2Var) {
        return this.a.plus(kz2Var);
    }
}
