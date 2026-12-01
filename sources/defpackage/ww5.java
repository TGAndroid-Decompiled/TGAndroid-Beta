package defpackage;

import android.view.KeyEvent;
public final class ww5 implements k8 {
    public final byte a;
    public final hx5 b;

    public ww5(hx5 hx5Var, byte b) {
        this.a = b;
        this.b = hx5Var;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        bx5 bx5Var;
        bx5 bx5Var2;
        byte b = this.a;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (bx5Var = hx5Var.m) != null && bx5Var.isShowing()) {
                    hx5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (bx5Var2 = hx5Var.m) != null && bx5Var2.isShowing()) {
                    hx5Var.v();
                    return;
                }
                return;
        }
    }
}
