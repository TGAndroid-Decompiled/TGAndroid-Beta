package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class yga implements j05, qu7, k8, k05 {
    public final byte a;
    public final dia b;

    public yga(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        WindowInsets g = a7dVar.g();
        dia diaVar = this.b;
        diaVar.r0(g);
        os5 f = a7dVar.a.f(519);
        if (!diaVar.B2.equals(f)) {
            diaVar.B2 = f;
            diaVar.c.requestLayout();
        }
        return a7d.b;
    }

    @Override
    public final int g() {
        return xrb.v0(xrb.d6, this.b.J0);
    }

    @Override
    public final void j(int i) {
        dia diaVar = this.b;
        gr3 gr3Var = diaVar.J2;
        if (Build.VERSION.SDK_INT >= 31 && gr3Var != null) {
            if (uxd.a(i, 4)) {
                gr3Var.h(diaVar.X0.e());
            }
            gr3Var.e(diaVar.O2, diaVar.b.getWidth(), diaVar.b.getHeight());
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        dia diaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = diaVar.E2) != null && m8Var.isShowing()) {
                    diaVar.E2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = diaVar.E2) != null && m8Var2.isShowing()) {
                    diaVar.E2.d(true);
                    return;
                }
                return;
        }
    }
}
