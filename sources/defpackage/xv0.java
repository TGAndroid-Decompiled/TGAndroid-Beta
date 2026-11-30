package defpackage;
public final class xv0 implements m22, fw4, fd {
    public final xw0 a;

    public xv0(xw0 xw0Var) {
        this.a = xw0Var;
    }

    @Override
    public final void d(boolean z) {
        xw0 xw0Var = this.a;
        if (xw0Var.f0 && z) {
            return;
        }
        xw0Var.m(true);
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(id idVar, int i) {
        this.a.m(false);
    }
}
