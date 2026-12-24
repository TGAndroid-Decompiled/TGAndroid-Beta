package defpackage;
public final class zh6 extends hr7 {
    public final zmd l;
    public ma6 m;
    public t41 n;

    public zh6(zmd zmdVar) {
        this.l = zmdVar;
        if (zmdVar.a == null) {
            zmdVar.a = this;
        } else {
            cub.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        zmd zmdVar = this.l;
        zmdVar.b = true;
        zmdVar.d = false;
        zmdVar.c = false;
        zmdVar.i.drainPermits();
        zmdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(p08 p08Var) {
        super.h(p08Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        ma6 ma6Var = this.m;
        t41 t41Var = this.n;
        if (ma6Var != null && t41Var != null) {
            super.h(t41Var);
            d(ma6Var, t41Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
