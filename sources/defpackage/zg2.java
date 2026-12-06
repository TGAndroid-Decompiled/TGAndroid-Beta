package defpackage;

import android.view.View;
public final class zg2 implements ak7, td, rd9, sd9 {
    public final byte a;
    public final wh2 b;

    public zg2(wh2 wh2Var, byte b) {
        this.a = b;
        this.b = wh2Var;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override
    public final boolean d(int i, View view) {
        wh2 wh2Var = this.b;
        if (wh2Var.getParentActivity() != null) {
            ie9 adapter = wh2Var.c.getAdapter();
            sh2 sh2Var = wh2Var.a;
            if (adapter == sh2Var) {
                return wh2Var.i0(sh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        wh2 wh2Var = this.b;
        switch (b) {
            case 1:
                wh2Var.y0();
                return;
            default:
                wh2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
