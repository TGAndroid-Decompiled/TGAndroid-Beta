package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class zha implements f15, rv7, k8, g15 {
    public final byte a;
    public final fja b;

    public zha(fja fjaVar, byte b) {
        this.a = b;
        this.b = fjaVar;
    }

    @Override
    public final int g() {
        return zsb.v0(zsb.d6, this.b.H0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        fja fjaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = fjaVar.A2) != null && m8Var.isShowing()) {
                    fjaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = fjaVar.A2) != null && m8Var2.isShowing()) {
                    fjaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(int i) {
        fja fjaVar = this.b;
        as3 as3Var = fjaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (xyd.a(i, 4)) {
                as3Var.h(fjaVar.V0.e());
            }
            as3Var.e(fjaVar.K2, fjaVar.b.getWidth(), fjaVar.b.getHeight());
        }
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        WindowInsets g = b8dVar.g();
        fja fjaVar = this.b;
        fjaVar.m0(g);
        kt5 f = b8dVar.a.f(519);
        if (!fjaVar.x2.equals(f)) {
            fjaVar.x2 = f;
            fjaVar.c.requestLayout();
        }
        return b8d.b;
    }
}
