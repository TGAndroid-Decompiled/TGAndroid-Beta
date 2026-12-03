package defpackage;

import android.view.KeyEvent;
public final class y86 implements md, k8 {
    public final byte a;
    public final f96 b;

    public y86(f96 f96Var, byte b) {
        this.a = b;
        this.b = f96Var;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            f96 f96Var = this.b;
            if (f96Var.s.isShowing()) {
                f96Var.s.d(true);
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        f96 f96Var = this.b;
        switch (b) {
            case 0:
                e96 e96Var = f96Var.r;
                if (e96Var != null) {
                    e96Var.i();
                    return;
                }
                return;
            default:
                e96 e96Var2 = f96Var.r;
                if (e96Var2 != null) {
                    e96Var2.e();
                    return;
                }
                return;
        }
    }
}
