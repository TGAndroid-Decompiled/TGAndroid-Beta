package defpackage;
public final class zh9 extends d4 {
    public final boolean m(ib6 ib6Var) {
        x3 x3Var;
        Object obj = this.a;
        if (obj == null) {
            if (ib6Var.isDone()) {
                if (d4.f.b(this, null, d4.h(ib6Var))) {
                    d4.e(this);
                    return true;
                }
                return false;
            }
            a4 a4Var = new a4(this, ib6Var);
            if (d4.f.b(this, null, a4Var)) {
                try {
                    ib6Var.b(a4Var, oq3.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        x3Var = new x3(th);
                    } catch (Throwable unused) {
                        x3Var = x3.b;
                    }
                    d4.f.b(this, a4Var, x3Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof v3) {
            ib6Var.cancel(((v3) obj).a);
        }
        return false;
    }
}
