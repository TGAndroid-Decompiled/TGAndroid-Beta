package defpackage;
public final class xd6 extends bn7 {
    public final bed l;
    public k66 m;
    public z31 n;

    public xd6(bed bedVar) {
        this.l = bedVar;
        if (bedVar.a == null) {
            bedVar.a = this;
        } else {
            nmb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        bed bedVar = this.l;
        bedVar.b = true;
        bedVar.d = false;
        bedVar.c = false;
        bedVar.i.drainPermits();
        bedVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(gv7 gv7Var) {
        super.h(gv7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        k66 k66Var = this.m;
        z31 z31Var = this.n;
        if (k66Var != null && z31Var != null) {
            super.h(z31Var);
            d(k66Var, z31Var);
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
