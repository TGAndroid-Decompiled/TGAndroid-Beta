package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class wva implements aa5, s78, m8, ba5 {
    public final byte a;
    public final bxa b;

    public wva(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        WindowInsets g = w9fVar.g();
        bxa bxaVar = this.b;
        bxaVar.n0(g);
        t26 f = w9fVar.a.f(519);
        if (!bxaVar.A2.equals(f)) {
            bxaVar.A2 = f;
            bxaVar.c.requestLayout();
        }
        return w9f.b;
    }

    @Override
    public final int c() {
        return ord.u0(ord.X5, this.b.K0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = bxaVar.D2) != null && o8Var.isShowing()) {
                    bxaVar.D2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = bxaVar.D2) != null && o8Var2.isShowing()) {
                    bxaVar.D2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(int i) {
        bxa bxaVar = this.b;
        kx3 kx3Var = bxaVar.I2;
        if (Build.VERSION.SDK_INT >= 31 && kx3Var != null) {
            if (e1g.a(i, 4)) {
                kx3Var.h(bxaVar.Y0.e());
            }
            kx3Var.e(bxaVar.N2, bxaVar.b.getWidth(), bxaVar.b.getHeight());
        }
    }
}
