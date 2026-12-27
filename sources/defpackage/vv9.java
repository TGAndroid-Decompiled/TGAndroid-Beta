package defpackage;
public final class vv9 extends d86 {
    public final e86 e;

    public vv9(e86 e86Var) {
        this.e = e86Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ju2;
        e86 e86Var = this.e;
        if (z) {
            e86Var.resumeWith(q5h.a(((ju2) v).a));
        } else {
            e86Var.resumeWith(mmf.a(v));
        }
    }
}
