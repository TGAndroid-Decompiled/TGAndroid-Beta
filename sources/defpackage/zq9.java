package defpackage;

import android.view.View;
public final class zq9 extends lbf {
    public final hr9 a;
    public final jr9 b;

    public zq9(jr9 jr9Var, hr9 hr9Var) {
        this.b = jr9Var;
        this.a = hr9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.n();
        jr9 jr9Var = this.b;
        if (z) {
            xq9 xq9Var = jr9Var.w3;
            jr9Var.y3 = xq9Var.B0;
            jr9Var.z3 = xq9Var.C0;
            jr9Var.A3 = xq9Var.D0;
            jr9Var.setEditTextsLocked(true);
            jr9Var.q3();
            jr9Var.Y2();
            return;
        }
        final int i = jr9Var.y3;
        final int i2 = jr9Var.z3;
        final int i3 = jr9Var.A3;
        jr9Var.y3 = -1;
        jr9Var.z3 = -1;
        jr9Var.A3 = 0;
        boolean z2 = jr9Var.B3;
        final float f = jr9Var.C3;
        final float f2 = jr9Var.D3;
        jr9Var.B3 = false;
        jr9Var.setEditTextsLocked(false);
        jr9Var.Y2();
        if (z2) {
            jr9Var.post(new Runnable() {
                @Override
                public final void run() {
                    jr9 jr9Var2 = zq9.this.b;
                    for (int i4 = 0; i4 < jr9Var2.getChildCount(); i4++) {
                        View childAt = jr9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof fv9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            fv9 fv9Var = (fv9) childAt;
                            if (!jr9.o4(fv9Var.getEditText(), f3, f4)) {
                                if (fv9Var.l() && jr9.o4(fv9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof eo9) {
                            if (jr9.o4(((eo9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof lo9) && jr9.o4(((lo9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        jr9Var2.F4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            jr9Var.post(new tn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = jr9Var.findFocus();
            if (findFocus instanceof yo9) {
                jr9Var.post(new so9((yo9) findFocus, (byte) 2));
            }
        }
    }
}
