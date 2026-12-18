package defpackage;

import android.view.View;
public final class zx9 extends anf {
    public final iy9 a;
    public final ky9 b;

    public zx9(ky9 ky9Var, iy9 iy9Var) {
        this.b = ky9Var;
        this.a = iy9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.n();
        ky9 ky9Var = this.b;
        if (z) {
            xx9 xx9Var = ky9Var.z3;
            ky9Var.B3 = xx9Var.B0;
            ky9Var.C3 = xx9Var.C0;
            ky9Var.D3 = xx9Var.D0;
            ky9Var.setEditTextsLocked(true);
            ky9Var.q3();
            ky9Var.Y2();
            return;
        }
        final int i = ky9Var.B3;
        final int i2 = ky9Var.C3;
        final int i3 = ky9Var.D3;
        ky9Var.B3 = -1;
        ky9Var.C3 = -1;
        ky9Var.D3 = 0;
        boolean z2 = ky9Var.E3;
        final float f = ky9Var.F3;
        final float f2 = ky9Var.G3;
        ky9Var.E3 = false;
        ky9Var.setEditTextsLocked(false);
        ky9Var.Y2();
        if (z2) {
            ky9Var.post(new Runnable() {
                @Override
                public final void run() {
                    ky9 ky9Var2 = zx9.this.b;
                    for (int i4 = 0; i4 < ky9Var2.getChildCount(); i4++) {
                        View childAt = ky9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof g2a;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            g2a g2aVar = (g2a) childAt;
                            if (!ky9.o4(g2aVar.getEditText(), f3, f4)) {
                                if (g2aVar.l() && ky9.o4(g2aVar.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof ev9) {
                            if (ky9.o4(((ev9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof lv9) && ky9.o4(((lv9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        ky9Var2.F4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            ky9Var.post(new wo2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = ky9Var.findFocus();
            if (findFocus instanceof yv9) {
                ky9Var.post(new sv9((yv9) findFocus, (byte) 2));
            }
        }
    }
}
