package defpackage;
public final class ww0 implements i32, fw4, fe {
    public final wx0 a;

    public ww0(wx0 wx0Var) {
        this.a = wx0Var;
    }

    @Override
    public final void d(boolean z) {
        wx0 wx0Var = this.a;
        if (wx0Var.f0 && z) {
            return;
        }
        wx0Var.m(true);
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void v(ie ieVar, int i) {
        this.a.m(false);
    }
}
