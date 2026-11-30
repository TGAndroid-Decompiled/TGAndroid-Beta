package defpackage;
public final class xg9 extends jw5 {
    public final kw5 e;

    public xg9(kw5 kw5Var) {
        this.e = kw5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof hq2;
        kw5 kw5Var = this.e;
        if (z) {
            kw5Var.resumeWith(k0f.a(((hq2) v).a));
        } else {
            kw5Var.resumeWith(vhd.a(v));
        }
    }
}
