package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class xp8 implements we, cl, ko9, m8 {
    public final byte a;
    public final gq8 b;

    public xp8(gq8 gq8Var, byte b) {
        this.a = b;
        this.b = gq8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        gq8 gq8Var = this.b;
        switch (b) {
            case 1:
                gq8Var.q0(i, z);
                return;
            default:
                gq8Var.q0(i, z);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        gq8 gq8Var = this.b;
        if (gq8Var.c0) {
            gq8Var.m0(view, gq8Var.N.e.get(i));
            return true;
        } else if (view instanceof yo8) {
            zp9 zp9Var = gq8Var.Z;
            boolean z = !((yo8) view).d();
            gq8Var.b0 = z;
            zp9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        gq8 gq8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (gq8Var = this.b).q0) != null && o8Var.isShowing()) {
            gq8Var.q0.d(true);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        gq8 gq8Var = this.b;
        fq8 fq8Var = gq8Var.x0;
        if (fq8Var != null) {
            fq8Var.c();
        } else {
            gq8Var.j0();
        }
    }
}
