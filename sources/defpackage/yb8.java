package defpackage;

import android.view.KeyEvent;
public final class yb8 implements bw4, k8, gj {
    public final byte a;
    public final cc8 b;

    public yb8(cc8 cc8Var, byte b) {
        this.a = b;
        this.b = cc8Var;
    }

    @Override
    public final boolean c(rr6 rr6Var) {
        byte b = this.a;
        cc8 cc8Var = this.b;
        switch (b) {
            case 0:
                return cc8Var.b.containsValue(rr6Var);
            default:
                return cc8Var.b.containsValue(rr6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        cc8 cc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (cc8Var = this.b).L) != null && m8Var.isShowing()) {
            cc8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        cc8 cc8Var = this.b;
        switch (b) {
            case 3:
                cc8Var.Z(cc8Var.b, cc8Var.c, z, i);
                cc8Var.finishFragment();
                return;
            default:
                cc8Var.Z(cc8Var.b, cc8Var.c, z, i);
                cc8Var.finishFragment();
                return;
        }
    }
}
