package defpackage;

import android.view.View;
public final class wq9 extends bbf {
    public final er9 a;
    public final gr9 b;

    public wq9(gr9 gr9Var, er9 er9Var) {
        this.b = gr9Var;
        this.a = er9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.n();
        gr9 gr9Var = this.b;
        if (z) {
            uq9 uq9Var = gr9Var.w3;
            gr9Var.y3 = uq9Var.B0;
            gr9Var.z3 = uq9Var.C0;
            gr9Var.A3 = uq9Var.D0;
            gr9Var.setEditTextsLocked(true);
            gr9Var.q3();
            gr9Var.Y2();
            return;
        }
        final int i = gr9Var.y3;
        final int i2 = gr9Var.z3;
        final int i3 = gr9Var.A3;
        gr9Var.y3 = -1;
        gr9Var.z3 = -1;
        gr9Var.A3 = 0;
        boolean z2 = gr9Var.B3;
        final float f = gr9Var.C3;
        final float f2 = gr9Var.D3;
        gr9Var.B3 = false;
        gr9Var.setEditTextsLocked(false);
        gr9Var.Y2();
        if (z2) {
            gr9Var.post(new Runnable() {
                @Override
                public final void run() {
                    gr9 gr9Var2 = wq9.this.b;
                    for (int i4 = 0; i4 < gr9Var2.getChildCount(); i4++) {
                        View childAt = gr9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof cv9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            cv9 cv9Var = (cv9) childAt;
                            if (!gr9.o4(cv9Var.getEditText(), f3, f4)) {
                                if (cv9Var.l() && gr9.o4(cv9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof bo9) {
                            if (gr9.o4(((bo9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof io9) && gr9.o4(((io9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        gr9Var2.F4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            gr9Var.post(new tn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = gr9Var.findFocus();
            if (findFocus instanceof vo9) {
                gr9Var.post(new po9((vo9) findFocus, (byte) 2));
            }
        }
    }
}
