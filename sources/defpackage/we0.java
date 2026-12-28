package defpackage;
public final class we0 implements hc1 {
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
            ts3 ts3Var = ve0Var.f;
            if (ts3Var != null) {
                ts3Var.dispose();
            } else {
                uy5.f("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
