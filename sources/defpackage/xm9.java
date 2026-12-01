package defpackage;

import android.view.View;
public final class xm9 extends v5f {
    public final fn9 a;
    public final hn9 b;

    public xm9(hn9 hn9Var, fn9 fn9Var) {
        this.b = hn9Var;
        this.a = fn9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.d();
        hn9 hn9Var = this.b;
        if (z) {
            vm9 vm9Var = hn9Var.v3;
            hn9Var.x3 = vm9Var.B0;
            hn9Var.y3 = vm9Var.C0;
            hn9Var.z3 = vm9Var.D0;
            hn9Var.setEditTextsLocked(true);
            hn9Var.p3();
            hn9Var.X2();
            return;
        }
        final int i = hn9Var.x3;
        final int i2 = hn9Var.y3;
        final int i3 = hn9Var.z3;
        hn9Var.x3 = -1;
        hn9Var.y3 = -1;
        hn9Var.z3 = 0;
        boolean z2 = hn9Var.A3;
        final float f = hn9Var.B3;
        final float f2 = hn9Var.C3;
        hn9Var.A3 = false;
        hn9Var.setEditTextsLocked(false);
        hn9Var.X2();
        if (z2) {
            hn9Var.post(new Runnable() {
                @Override
                public final void run() {
                    hn9 hn9Var2 = xm9.this.b;
                    for (int i4 = 0; i4 < hn9Var2.getChildCount(); i4++) {
                        View childAt = hn9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof dr9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            dr9 dr9Var = (dr9) childAt;
                            if (!hn9.n4(dr9Var.getEditText(), f3, f4)) {
                                if (dr9Var.l() && hn9.n4(dr9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof dk9) {
                            if (hn9.n4(((dk9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof kk9) && hn9.n4(((kk9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        hn9Var2.E4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            hn9Var.post(new km2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = hn9Var.findFocus();
            if (findFocus instanceof wk9) {
                hn9Var.post(new rk9((wk9) findFocus, (byte) 2));
            }
        }
    }
}
