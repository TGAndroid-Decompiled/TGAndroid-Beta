package defpackage;

import android.view.KeyEvent;
public final class z86 implements md, k8 {
    public final byte a;
    public final g96 b;

    public z86(g96 g96Var, byte b) {
        this.a = b;
        this.b = g96Var;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            g96 g96Var = this.b;
            if (g96Var.s.isShowing()) {
                g96Var.s.d(true);
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        g96 g96Var = this.b;
        switch (b) {
            case 0:
                f96 f96Var = g96Var.r;
                if (f96Var != null) {
                    f96Var.i();
                    return;
                }
                return;
            default:
                f96 f96Var2 = g96Var.r;
                if (f96Var2 != null) {
                    f96Var2.e();
                    return;
                }
                return;
        }
    }
}
