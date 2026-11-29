package defpackage;

import android.view.View;
public final class xk9 extends l3f {
    public final fl9 a;
    public final hl9 b;

    public xk9(hl9 hl9Var, fl9 fl9Var) {
        this.b = hl9Var;
        this.a = fl9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.f();
        hl9 hl9Var = this.b;
        if (z) {
            vk9 vk9Var = hl9Var.v3;
            hl9Var.x3 = vk9Var.B0;
            hl9Var.y3 = vk9Var.C0;
            hl9Var.z3 = vk9Var.D0;
            hl9Var.setEditTextsLocked(true);
            hl9Var.l3();
            hl9Var.T2();
            return;
        }
        final int i = hl9Var.x3;
        final int i2 = hl9Var.y3;
        final int i3 = hl9Var.z3;
        hl9Var.x3 = -1;
        hl9Var.y3 = -1;
        hl9Var.z3 = 0;
        boolean z2 = hl9Var.A3;
        final float f = hl9Var.B3;
        final float f2 = hl9Var.C3;
        hl9Var.A3 = false;
        hl9Var.setEditTextsLocked(false);
        hl9Var.T2();
        if (z2) {
            hl9Var.post(new Runnable() {
                @Override
                public final void run() {
                    hl9 hl9Var2 = xk9.this.b;
                    for (int i4 = 0; i4 < hl9Var2.getChildCount(); i4++) {
                        View childAt = hl9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof cp9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            cp9 cp9Var = (cp9) childAt;
                            if (!hl9.j4(cp9Var.getEditText(), f3, f4)) {
                                if (cp9Var.l() && hl9.j4(cp9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof bi9) {
                            if (hl9.j4(((bi9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof ji9) && hl9.j4(((ji9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        hl9Var2.A4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            hl9Var.post(new om2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = hl9Var.findFocus();
            if (findFocus instanceof vi9) {
                hl9Var.post(new qi9((vi9) findFocus, (byte) 2));
            }
        }
    }
}
