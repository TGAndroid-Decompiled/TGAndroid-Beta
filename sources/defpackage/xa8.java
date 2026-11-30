package defpackage;

import android.view.KeyEvent;
public final class xa8 implements fv4, k8, hj {
    public final byte a;
    public final bb8 b;

    public xa8(bb8 bb8Var, byte b) {
        this.a = b;
        this.b = bb8Var;
    }

    @Override
    public final boolean c(uq6 uq6Var) {
        byte b = this.a;
        bb8 bb8Var = this.b;
        switch (b) {
            case 0:
                return bb8Var.b.containsValue(uq6Var);
            default:
                return bb8Var.b.containsValue(uq6Var);
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        bb8 bb8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (bb8Var = this.b).L) != null && m8Var.isShowing()) {
            bb8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        bb8 bb8Var = this.b;
        switch (b) {
            case 3:
                bb8Var.Z(bb8Var.b, bb8Var.c, z, i);
                bb8Var.finishFragment();
                return;
            default:
                bb8Var.Z(bb8Var.b, bb8Var.c, z, i);
                bb8Var.finishFragment();
                return;
        }
    }
}
