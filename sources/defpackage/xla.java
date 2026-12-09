package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class xla extends kb {
    public final yla x;

    public xla(yla ylaVar, yla ylaVar2) {
        super(ylaVar2);
        this.x = ylaVar;
    }

    @Override
    public final boolean b() {
        nma nmaVar = this.x.g0;
        if (!nmaVar.I && nmaVar.P1) {
            return !nmaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        yla ylaVar = this.x;
        nma nmaVar = ylaVar.g0;
        int i = nma.P2;
        for (int i2 = 0; i2 < nmaVar.b.getChildCount(); i2++) {
            View childAt = nmaVar.b.getChildAt(i2);
            if (childAt != nmaVar.m1 && childAt != nmaVar.r1 && childAt != nmaVar.J1[1] && childAt != nmaVar.t1 && childAt != nmaVar.i1 && childAt != nmaVar.T1 && childAt != nmaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        nla nlaVar = nmaVar.w1;
        nmaVar.k2 = f;
        int i3 = ylaVar.b0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = ylaVar.c0;
            nmaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            nlaVar.setTranslationY(f4);
            if (z) {
                nmaVar.x1.setTranslationY(f4);
            } else {
                nmaVar.x1.setTranslationY(f4 + nmaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = ylaVar.d0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = ylaVar.e0;
                nmaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    nlaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    nlaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        nmaVar.w1.setTopGlowOffset((int) (nmaVar.g2 + nmaVar.k2));
        nmaVar.h1.setTranslationY(nmaVar.g2 + nmaVar.k2);
        nmaVar.H1.setTranslationY(nmaVar.g2 + nmaVar.k2);
        nmaVar.i1.invalidate();
        nmaVar.D0 = nmaVar.k2;
        nmaVar.c.invalidate();
        nmaVar.O0();
        ylaVar.invalidate();
    }

    @Override
    public final void f() {
        nma nmaVar = this.x.g0;
        rla rlaVar = nmaVar.j1;
        if (rlaVar == null || !rlaVar.o()) {
            Typeface typeface = bm.a;
        }
        nmaVar.i2 = false;
        int i = nmaVar.g2;
        nmaVar.h2 = i;
        nmaVar.w1.setTopGlowOffset(i);
        nmaVar.h1.setTranslationY(nmaVar.g2);
        nmaVar.H1.setTranslationY(nmaVar.g2);
        nmaVar.w1.setTranslationY(0.0f);
        nmaVar.x1.setTranslationY(0.0f);
        nmaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        yla ylaVar = this.x;
        nma nmaVar = ylaVar.g0;
        int i = nmaVar.h2;
        int i2 = nmaVar.g2;
        if (i != i2) {
            ylaVar.b0 = i;
            ylaVar.c0 = i2;
            nmaVar.i2 = true;
            nmaVar.g2 = i;
            i2 = i;
        } else {
            ylaVar.b0 = -1;
            i = -1;
        }
        int i3 = ylaVar.W;
        int i4 = ylaVar.a0;
        if (i3 != i4) {
            ylaVar.d0 = 0;
            ylaVar.e0 = 0;
            nmaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                ylaVar.e0 = 0 - i5;
                i = ylaVar.c0;
            } else {
                ylaVar.e0 = i5;
            }
            nmaVar.g2 = i;
            i2 = i;
        } else {
            ylaVar.d0 = -1;
        }
        nmaVar.w1.setTopGlowOffset((int) (nmaVar.k2 + i2));
        nmaVar.h1.setTranslationY(nmaVar.k2 + nmaVar.g2);
        nmaVar.H1.setTranslationY(nmaVar.k2 + nmaVar.g2);
        ylaVar.invalidate();
    }
}
