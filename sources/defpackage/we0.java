package defpackage;
public final class we0 implements ic1 {
    public final ve0[] a;

    public we0(ve0[] ve0VarArr) {
        this.a = ve0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ve0 ve0Var : this.a) {
            us3 us3Var = ve0Var.f;
            if (us3Var != null) {
                us3Var.dispose();
            } else {
                vy5.f("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
