package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class yfa implements k05, st7, k8, l05 {
    public final byte a;
    public final dha b;

    public yfa(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        WindowInsets g = t5dVar.g();
        dha dhaVar = this.b;
        dhaVar.r0(g);
        gs5 f = t5dVar.a.f(519);
        if (!dhaVar.B2.equals(f)) {
            dhaVar.B2 = f;
            dhaVar.c.requestLayout();
        }
        return t5d.b;
    }

    @Override
    public final int i() {
        return brb.v0(brb.d6, this.b.J0);
    }

    @Override
    public final void p(int i) {
        dha dhaVar = this.b;
        as3 as3Var = dhaVar.J2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (nwd.a(i, 4)) {
                as3Var.h(dhaVar.X0.e());
            }
            as3Var.e(dhaVar.O2, dhaVar.b.getWidth(), dhaVar.b.getHeight());
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        dha dhaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = dhaVar.E2) != null && m8Var.isShowing()) {
                    dhaVar.E2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = dhaVar.E2) != null && m8Var2.isShowing()) {
                    dhaVar.E2.d(true);
                    return;
                }
                return;
        }
    }
}
