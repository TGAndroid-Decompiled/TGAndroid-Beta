package defpackage;

import android.view.KeyEvent;
public final class xw5 implements k8 {
    public final byte a;
    public final ix5 b;

    public xw5(ix5 ix5Var, byte b) {
        this.a = b;
        this.b = ix5Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        cx5 cx5Var;
        cx5 cx5Var2;
        byte b = this.a;
        ix5 ix5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cx5Var = ix5Var.m) != null && cx5Var.isShowing()) {
                    ix5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cx5Var2 = ix5Var.m) != null && cx5Var2.isShowing()) {
                    ix5Var.v();
                    return;
                }
                return;
        }
    }
}
