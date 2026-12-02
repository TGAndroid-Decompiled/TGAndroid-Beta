package defpackage;
public final class yn7 implements tb1, ruc {
    public final vb1 a;
    public final zn7 b;

    public yn7(zn7 zn7Var, vb1 vb1Var) {
        this.b = zn7Var;
        this.a = vb1Var;
    }

    @Override
    public final void a(s4a s4aVar, int i) {
        this.a.a(s4aVar, i);
    }

    @Override
    public final iu5 b(Object obj, cv4 cv4Var) {
        zn7 zn7Var = this.b;
        ub1 ub1Var = new ub1(zn7Var, this);
        iu5 E = this.a.E((gfc) obj, ub1Var);
        if (E != null) {
            zn7.h.set(zn7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final jz2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
