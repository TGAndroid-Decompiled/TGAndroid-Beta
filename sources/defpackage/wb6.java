package defpackage;
public final class wb6 extends al7 {
    public final jbd l;
    public k46 m;
    public o31 n;

    public wb6(jbd jbdVar) {
        this.l = jbdVar;
        if (jbdVar.a == null) {
            jbdVar.a = this;
        } else {
            wtb.i("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        jbd jbdVar = this.l;
        jbdVar.b = true;
        jbdVar.d = false;
        jbdVar.c = false;
        jbdVar.i.drainPermits();
        jbdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(xs7 xs7Var) {
        super.h(xs7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        k46 k46Var = this.m;
        o31 o31Var = this.n;
        if (k46Var != null && o31Var != null) {
            super.h(o31Var);
            d(k46Var, o31Var);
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
