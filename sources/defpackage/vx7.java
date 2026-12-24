package defpackage;
public final class vx7 implements xd1, zbd {
    public final zd1 a;
    public final wx7 b;

    public vx7(wx7 wx7Var, zd1 zd1Var) {
        this.b = wx7Var;
        this.a = zd1Var;
    }

    @Override
    public final void a(rha rhaVar, int i) {
        this.a.a(rhaVar, i);
    }

    @Override
    public final e36 b(Object obj, s15 s15Var) {
        wx7 wx7Var = this.b;
        yd1 yd1Var = new yd1(wx7Var, this);
        e36 E = this.a.E((nuc) obj, yd1Var);
        if (E != null) {
            wx7.h.set(wx7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final k23 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
