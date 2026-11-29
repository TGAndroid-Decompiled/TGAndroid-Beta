package defpackage;
public final class xd0 implements tb1 {
    public final wd0[] a;

    public xd0(wd0[] wd0VarArr) {
        this.a = wd0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (wd0 wd0Var : this.a) {
            lq3 lq3Var = wd0Var.f;
            if (lq3Var != null) {
                lq3Var.dispose();
            } else {
                pt5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
