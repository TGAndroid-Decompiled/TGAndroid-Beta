package defpackage;

import android.view.KeyEvent;
public final class yv5 implements k8 {
    public final byte a;
    public final jw5 b;

    public yv5(jw5 jw5Var, byte b) {
        this.a = b;
        this.b = jw5Var;
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        dw5 dw5Var;
        dw5 dw5Var2;
        byte b = this.a;
        jw5 jw5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (dw5Var = jw5Var.m) != null && dw5Var.isShowing()) {
                    jw5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (dw5Var2 = jw5Var.m) != null && dw5Var2.isShowing()) {
                    jw5Var.v();
                    return;
                }
                return;
        }
    }
}
