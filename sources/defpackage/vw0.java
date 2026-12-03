package defpackage;
public final class vw0 implements q32, xx4, nd {
    public final vx0 a;

    public vw0(vx0 vx0Var) {
        this.a = vx0Var;
    }

    @Override
    public final void c(boolean z) {
        vx0 vx0Var = this.a;
        if (vx0Var.f0 && z) {
            return;
        }
        vx0Var.m(true);
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void n(qd qdVar, int i) {
        this.a.m(false);
    }
}
