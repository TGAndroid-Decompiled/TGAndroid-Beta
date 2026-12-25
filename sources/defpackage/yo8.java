package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class yo8 implements we, cl, kn9, m8 {
    public final byte a;
    public final gp8 b;

    public yo8(gp8 gp8Var, byte b) {
        this.a = b;
        this.b = gp8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        gp8 gp8Var = this.b;
        switch (b) {
            case 1:
                gp8Var.q0(i, z);
                return;
            default:
                gp8Var.q0(i, z);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        gp8 gp8Var = this.b;
        if (gp8Var.c0) {
            gp8Var.m0(view, gp8Var.N.e.get(i));
            return true;
        } else if (view instanceof yn8) {
            zo9 zo9Var = gp8Var.Z;
            boolean z = !((yn8) view).d();
            gp8Var.b0 = z;
            zo9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        gp8 gp8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (gp8Var = this.b).q0) != null && o8Var.isShowing()) {
            gp8Var.q0.d(true);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        gp8 gp8Var = this.b;
        fp8 fp8Var = gp8Var.x0;
        if (fp8Var != null) {
            fp8Var.c();
        } else {
            gp8Var.j0();
        }
    }
}
