package defpackage;

import android.widget.FrameLayout;
public final class y96 implements dy3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public y96(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ra6 ra6Var = (ra6) frameLayout;
                bb8 bb8Var = ra6Var.Z0;
                if (j7bVar == ra6Var.j1) {
                    ra6Var.j1 = null;
                    if (!z2) {
                        bb8Var.setVisibility(8);
                    }
                    bb8Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                ra6 ra6Var2 = (ra6) frameLayout;
                ma6 ma6Var = ra6Var2.k1;
                if (j7bVar == ra6Var2.q1) {
                    ra6Var2.q1 = null;
                    if (!z2) {
                        ma6Var.setVisibility(8);
                        jm8.e(ra6Var2.t1).g();
                        ma6Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                zd7 zd7Var = (zd7) frameLayout;
                if (!z) {
                    zd7Var.P = null;
                    if (!z2) {
                        i = 0;
                    }
                    zd7Var.setVisibility(i);
                    if (zd7Var.S && z2) {
                        zd7Var.S = false;
                        zd7Var.b.setLayoutManager(zd7Var.getNeededLayoutManager());
                        zd7Var.N = true;
                        zd7Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
