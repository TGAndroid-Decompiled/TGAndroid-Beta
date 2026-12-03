package defpackage;
public final class xj9 extends ez5 {
    public final fz5 e;

    public xj9(fz5 fz5Var) {
        this.e = fz5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof or2;
        fz5 fz5Var = this.e;
        if (z) {
            fz5Var.resumeWith(j4f.a(((or2) v).a));
        } else {
            fz5Var.resumeWith(vld.a(v));
        }
    }
}
