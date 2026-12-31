package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class xga implements f35, lx7, m8, g35 {
    public final byte a;
    public final bia b;

    public xga(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        WindowInsets g = qbgVar.g();
        bia biaVar = this.b;
        biaVar.m0(g);
        ut5 f = qbgVar.a.f(519);
        if (!biaVar.A2.equals(f)) {
            biaVar.A2 = f;
            biaVar.c.requestLayout();
        }
        return qbg.b;
    }

    @Override
    public final int h() {
        return ave.u0(ave.X5, this.b.K0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = biaVar.D2) != null && o8Var.isShowing()) {
                    biaVar.D2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = biaVar.D2) != null && o8Var2.isShowing()) {
                    biaVar.D2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(int i) {
        bia biaVar = this.b;
        ts3 ts3Var = biaVar.I2;
        if (Build.VERSION.SDK_INT >= 31 && ts3Var != null) {
            if (o3h.a(i, 4)) {
                ts3Var.h(biaVar.Y0.e());
            }
            ts3Var.e(biaVar.N2, biaVar.b.getWidth(), biaVar.b.getHeight());
        }
    }
}
