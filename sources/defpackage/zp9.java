package defpackage;

import android.view.View;
public final class zp9 extends q9f {
    public final hq9 a;
    public final jq9 b;

    public zp9(jq9 jq9Var, hq9 hq9Var) {
        this.b = jq9Var;
        this.a = hq9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.g();
        jq9 jq9Var = this.b;
        if (z) {
            xp9 xp9Var = jq9Var.w3;
            jq9Var.y3 = xp9Var.B0;
            jq9Var.z3 = xp9Var.C0;
            jq9Var.A3 = xp9Var.D0;
            jq9Var.setEditTextsLocked(true);
            jq9Var.q3();
            jq9Var.Y2();
            return;
        }
        final int i = jq9Var.y3;
        final int i2 = jq9Var.z3;
        final int i3 = jq9Var.A3;
        jq9Var.y3 = -1;
        jq9Var.z3 = -1;
        jq9Var.A3 = 0;
        boolean z2 = jq9Var.B3;
        final float f = jq9Var.C3;
        final float f2 = jq9Var.D3;
        jq9Var.B3 = false;
        jq9Var.setEditTextsLocked(false);
        jq9Var.Y2();
        if (z2) {
            jq9Var.post(new Runnable() {
                @Override
                public final void run() {
                    jq9 jq9Var2 = zp9.this.b;
                    for (int i4 = 0; i4 < jq9Var2.getChildCount(); i4++) {
                        View childAt = jq9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof fu9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            fu9 fu9Var = (fu9) childAt;
                            if (!jq9.o4(fu9Var.getEditText(), f3, f4)) {
                                if (fu9Var.l() && jq9.o4(fu9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof fn9) {
                            if (jq9.o4(((fn9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof mn9) && jq9.o4(((mn9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        jq9Var2.F4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            jq9Var.post(new hn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = jq9Var.findFocus();
            if (findFocus instanceof yn9) {
                jq9Var.post(new tn9((yn9) findFocus, (byte) 2));
            }
        }
    }
}
