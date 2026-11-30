package defpackage;
public final class xv0 implements m22, kv4, ed {
    public final xw0 a;

    public xv0(xw0 xw0Var) {
        this.a = xw0Var;
    }

    @Override
    public final void e(boolean z) {
        xw0 xw0Var = this.a;
        if (xw0Var.f0 && z) {
            return;
        }
        xw0Var.m(true);
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void w(hd hdVar, int i) {
        this.a.m(false);
    }
}
