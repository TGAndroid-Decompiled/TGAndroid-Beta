package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class yna extends ib {
    public final zna x;

    public yna(zna znaVar, zna znaVar2) {
        super(znaVar2);
        this.x = znaVar;
    }

    @Override
    public final boolean b() {
        noa noaVar = this.x.k0;
        if (!noaVar.L && noaVar.S1) {
            return !noaVar.m1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        zna znaVar = this.x;
        noa noaVar = znaVar.k0;
        int i = noa.S2;
        for (int i2 = 0; i2 < noaVar.b.getChildCount(); i2++) {
            View childAt = noaVar.b.getChildAt(i2);
            if (childAt != noaVar.p1 && childAt != noaVar.u1 && childAt != noaVar.M1[1] && childAt != noaVar.w1 && childAt != noaVar.l1 && childAt != noaVar.W1 && childAt != noaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        ona onaVar = noaVar.z1;
        noaVar.n2 = f;
        int i3 = znaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = znaVar.g0;
            noaVar.j2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            onaVar.setTranslationY(f4);
            if (z) {
                noaVar.A1.setTranslationY(f4);
            } else {
                noaVar.A1.setTranslationY(f4 + noaVar.z1.getPaddingTop());
            }
        } else {
            int i5 = znaVar.h0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = znaVar.i0;
                noaVar.j2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    onaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    onaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        noaVar.z1.setTopGlowOffset((int) (noaVar.j2 + noaVar.n2));
        noaVar.k1.setTranslationY(noaVar.j2 + noaVar.n2);
        noaVar.K1.setTranslationY(noaVar.j2 + noaVar.n2);
        noaVar.l1.invalidate();
        noaVar.G0 = noaVar.n2;
        noaVar.c.invalidate();
        noaVar.P0();
        znaVar.invalidate();
    }

    @Override
    public final void f() {
        noa noaVar = this.x.k0;
        sna snaVar = noaVar.m1;
        if (snaVar == null || !snaVar.o()) {
            Typeface typeface = nm.a;
        }
        noaVar.l2 = false;
        int i = noaVar.j2;
        noaVar.k2 = i;
        noaVar.z1.setTopGlowOffset(i);
        noaVar.k1.setTranslationY(noaVar.j2);
        noaVar.K1.setTranslationY(noaVar.j2);
        noaVar.z1.setTranslationY(0.0f);
        noaVar.A1.setTranslationY(0.0f);
        noaVar.P0();
    }

    @Override
    public final void g(boolean z) {
        zna znaVar = this.x;
        noa noaVar = znaVar.k0;
        int i = noaVar.k2;
        int i2 = noaVar.j2;
        if (i != i2) {
            znaVar.f0 = i;
            znaVar.g0 = i2;
            noaVar.l2 = true;
            noaVar.j2 = i;
            i2 = i;
        } else {
            znaVar.f0 = -1;
            i = -1;
        }
        int i3 = znaVar.d0;
        int i4 = znaVar.e0;
        if (i3 != i4) {
            znaVar.h0 = 0;
            znaVar.i0 = 0;
            noaVar.l2 = true;
            int i5 = i3 - i4;
            if (!z) {
                znaVar.i0 = 0 - i5;
                i = znaVar.g0;
            } else {
                znaVar.i0 = i5;
            }
            noaVar.j2 = i;
            i2 = i;
        } else {
            znaVar.h0 = -1;
        }
        noaVar.z1.setTopGlowOffset((int) (noaVar.n2 + i2));
        noaVar.k1.setTranslationY(noaVar.n2 + noaVar.j2);
        noaVar.K1.setTranslationY(noaVar.n2 + noaVar.j2);
        znaVar.invalidate();
    }
}
