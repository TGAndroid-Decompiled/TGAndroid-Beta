package defpackage;
public final class yn7 implements ub1, ruc {
    public final wb1 a;
    public final zn7 b;

    public yn7(zn7 zn7Var, wb1 wb1Var) {
        this.b = zn7Var;
        this.a = wb1Var;
    }

    @Override
    public final void a(s4a s4aVar, int i) {
        this.a.a(s4aVar, i);
    }

    @Override
    public final ju5 b(Object obj, dv4 dv4Var) {
        zn7 zn7Var = this.b;
        vb1 vb1Var = new vb1(zn7Var, this);
        ju5 E = this.a.E((gfc) obj, vb1Var);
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
    public final kz2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
