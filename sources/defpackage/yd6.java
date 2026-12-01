package defpackage;
public final class yd6 extends cn7 {
    public final eed l;
    public l66 m;
    public z31 n;

    public yd6(eed eedVar) {
        this.l = eedVar;
        if (eedVar.a == null) {
            eedVar.a = this;
        } else {
            qmb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        eed eedVar = this.l;
        eedVar.b = true;
        eedVar.d = false;
        eedVar.c = false;
        eedVar.i.drainPermits();
        eedVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(jv7 jv7Var) {
        super.h(jv7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        l66 l66Var = this.m;
        z31 z31Var = this.n;
        if (l66Var != null && z31Var != null) {
            super.h(z31Var);
            d(l66Var, z31Var);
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
