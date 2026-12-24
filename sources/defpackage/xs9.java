package defpackage;

import android.view.View;
public final class xs9 extends uef {
    public final ft9 a;
    public final ht9 b;

    public xs9(ht9 ht9Var, ft9 ft9Var) {
        this.b = ht9Var;
        this.a = ft9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.r();
        ht9 ht9Var = this.b;
        if (z) {
            vs9 vs9Var = ht9Var.v3;
            ht9Var.x3 = vs9Var.B0;
            ht9Var.y3 = vs9Var.C0;
            ht9Var.z3 = vs9Var.D0;
            ht9Var.setEditTextsLocked(true);
            ht9Var.r3();
            ht9Var.Z2();
            return;
        }
        final int i = ht9Var.x3;
        final int i2 = ht9Var.y3;
        final int i3 = ht9Var.z3;
        ht9Var.x3 = -1;
        ht9Var.y3 = -1;
        ht9Var.z3 = 0;
        boolean z2 = ht9Var.A3;
        final float f = ht9Var.B3;
        final float f2 = ht9Var.C3;
        ht9Var.A3 = false;
        ht9Var.setEditTextsLocked(false);
        ht9Var.Z2();
        if (z2) {
            ht9Var.post(new Runnable() {
                @Override
                public final void run() {
                    ht9 ht9Var2 = xs9.this.b;
                    for (int i4 = 0; i4 < ht9Var2.getChildCount(); i4++) {
                        View childAt = ht9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof dx9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            dx9 dx9Var = (dx9) childAt;
                            if (!ht9.p4(dx9Var.getEditText(), f3, f4)) {
                                if (dx9Var.l() && ht9.p4(dx9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof cq9) {
                            if (ht9.p4(((cq9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof jq9) && ht9.p4(((jq9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        ht9Var2.G4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            ht9Var.post(new rn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = ht9Var.findFocus();
            if (findFocus instanceof wq9) {
                ht9Var.post(new rq9((wq9) findFocus, (byte) 2));
            }
        }
    }
}
