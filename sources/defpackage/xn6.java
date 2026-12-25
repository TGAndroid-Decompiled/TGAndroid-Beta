package defpackage;
public final class xn6 extends bx7 {
    public final jvd l;
    public kg6 m;
    public l61 n;

    public xn6(jvd jvdVar) {
        this.l = jvdVar;
        if (jvdVar.a == null) {
            jvdVar.a = this;
        } else {
            qac.g("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        jvd jvdVar = this.l;
        jvdVar.b = true;
        jvdVar.d = false;
        jvdVar.c = false;
        jvdVar.i.drainPermits();
        jvdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(n68 n68Var) {
        super.h(n68Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        kg6 kg6Var = this.m;
        l61 l61Var = this.n;
        if (kg6Var != null && l61Var != null) {
            super.h(l61Var);
            d(kg6Var, l61Var);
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
