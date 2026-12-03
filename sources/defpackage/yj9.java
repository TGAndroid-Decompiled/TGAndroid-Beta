package defpackage;
public final class yj9 extends gz5 {
    public final hz5 e;

    public yj9(hz5 hz5Var) {
        this.e = hz5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof pr2;
        hz5 hz5Var = this.e;
        if (z) {
            hz5Var.resumeWith(j4f.a(((pr2) v).a));
        } else {
            hz5Var.resumeWith(vld.a(v));
        }
    }
}
