package defpackage;

import android.view.View;
public final class xg2 implements rl7, re, ze9, af9 {
    public final byte a;
    public final uh2 b;

    public xg2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override
    public final boolean f(int i, View view) {
        uh2 uh2Var = this.b;
        if (uh2Var.getParentActivity() != null) {
            of9 adapter = uh2Var.c.getAdapter();
            qh2 qh2Var = uh2Var.a;
            if (adapter == qh2Var) {
                return uh2Var.q0(qh2Var.E(i), false, view);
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
        uh2 uh2Var = this.b;
        switch (b) {
            case 1:
                uh2Var.G0();
                return;
            default:
                uh2Var.finishFragment();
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
