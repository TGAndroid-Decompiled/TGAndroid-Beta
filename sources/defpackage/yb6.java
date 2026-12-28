package defpackage;

import android.view.KeyEvent;
public final class yb6 implements k8, re {
    public final byte a;
    public final fc6 b;

    public yb6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            fc6 fc6Var = this.b;
            if (fc6Var.s.isShowing()) {
                fc6Var.s.d(true);
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 1:
                ec6 ec6Var = fc6Var.r;
                if (ec6Var != null) {
                    ec6Var.e();
                    return;
                }
                return;
            default:
                ec6 ec6Var2 = fc6Var.r;
                if (ec6Var2 != null) {
                    ec6Var2.m();
                    return;
                }
                return;
        }
    }
}
