package defpackage;

import android.view.View;
public final class yg2 implements wm7, re, rg9, sg9 {
    public final byte a;
    public final vh2 b;

    public yg2(vh2 vh2Var, byte b) {
        this.a = b;
        this.b = vh2Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override
    public final boolean f(int i, View view) {
        vh2 vh2Var = this.b;
        if (vh2Var.getParentActivity() != null) {
            gh9 adapter = vh2Var.c.getAdapter();
            rh2 rh2Var = vh2Var.a;
            if (adapter == rh2Var) {
                return vh2Var.q0(rh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        vh2 vh2Var = this.b;
        switch (b) {
            case 1:
                vh2Var.G0();
                return;
            default:
                vh2Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
