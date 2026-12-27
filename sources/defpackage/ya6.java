package defpackage;

import android.widget.FrameLayout;
public final class ya6 implements fz3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public ya6(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                rb6 rb6Var = (rb6) frameLayout;
                lc8 lc8Var = rb6Var.Z0;
                if (z8bVar == rb6Var.k1) {
                    rb6Var.k1 = null;
                    if (!z2) {
                        lc8Var.setVisibility(8);
                    }
                    lc8Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                rb6 rb6Var2 = (rb6) frameLayout;
                db6 db6Var = rb6Var2.l1;
                if (z8bVar == rb6Var2.r1) {
                    rb6Var2.r1 = null;
                    if (!z2) {
                        db6Var.setVisibility(8);
                        rn8.e(rb6Var2.u1).g();
                        db6Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                df7 df7Var = (df7) frameLayout;
                if (!z) {
                    df7Var.P = null;
                    if (!z2) {
                        i = 0;
                    }
                    df7Var.setVisibility(i);
                    if (df7Var.S && z2) {
                        df7Var.S = false;
                        df7Var.b.setLayoutManager(df7Var.getNeededLayoutManager());
                        df7Var.N = true;
                        df7Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
