package defpackage;
public final class yj9 extends fz5 {
    public final gz5 e;

    public yj9(gz5 gz5Var) {
        this.e = gz5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof or2;
        gz5 gz5Var = this.e;
        if (z) {
            gz5Var.resumeWith(k4f.a(((or2) v).a));
        } else {
            gz5Var.resumeWith(wld.a(v));
        }
    }
}
