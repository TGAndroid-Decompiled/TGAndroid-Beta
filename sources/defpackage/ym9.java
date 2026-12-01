package defpackage;

import android.view.View;
public final class ym9 extends w5f {
    public final gn9 a;
    public final in9 b;

    public ym9(in9 in9Var, gn9 gn9Var) {
        this.b = in9Var;
        this.a = gn9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.d();
        in9 in9Var = this.b;
        if (z) {
            wm9 wm9Var = in9Var.v3;
            in9Var.x3 = wm9Var.B0;
            in9Var.y3 = wm9Var.C0;
            in9Var.z3 = wm9Var.D0;
            in9Var.setEditTextsLocked(true);
            in9Var.p3();
            in9Var.X2();
            return;
        }
        final int i = in9Var.x3;
        final int i2 = in9Var.y3;
        final int i3 = in9Var.z3;
        in9Var.x3 = -1;
        in9Var.y3 = -1;
        in9Var.z3 = 0;
        boolean z2 = in9Var.A3;
        final float f = in9Var.B3;
        final float f2 = in9Var.C3;
        in9Var.A3 = false;
        in9Var.setEditTextsLocked(false);
        in9Var.X2();
        if (z2) {
            in9Var.post(new Runnable() {
                @Override
                public final void run() {
                    in9 in9Var2 = ym9.this.b;
                    for (int i4 = 0; i4 < in9Var2.getChildCount(); i4++) {
                        View childAt = in9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof er9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            er9 er9Var = (er9) childAt;
                            if (!in9.n4(er9Var.getEditText(), f3, f4)) {
                                if (er9Var.l() && in9.n4(er9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof ek9) {
                            if (in9.n4(((ek9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof lk9) && in9.n4(((lk9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        in9Var2.E4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            in9Var.post(new km2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = in9Var.findFocus();
            if (findFocus instanceof xk9) {
                in9Var.post(new sk9((xk9) findFocus, (byte) 2));
            }
        }
    }
}
