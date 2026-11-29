package defpackage;

import android.view.KeyEvent;
public final class z66 implements fe, k8 {
    public final byte a;
    public final g76 b;

    public z66(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            g76 g76Var = this.b;
            if (g76Var.s.isShowing()) {
                g76Var.s.d(true);
            }
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                f76 f76Var = g76Var.r;
                if (f76Var != null) {
                    f76Var.g();
                    return;
                }
                return;
            default:
                f76 f76Var2 = g76Var.r;
                if (f76Var2 != null) {
                    f76Var2.e();
                    return;
                }
                return;
        }
    }
}
