package defpackage;

import org.telegram.ui.ActionBar.e;
public final class zq1 implements Runnable {
    public final byte a;
    public final ar1 b;
    public final int c;
    public final boolean d;
    public final s99 e;
    public final float f;
    public final float h;
    public final ga9 n;

    public zq1(ar1 ar1Var, int i, boolean z, s99 s99Var, float f, float f2, ga9 ga9Var, byte b) {
        this.a = b;
        this.b = ar1Var;
        this.c = i;
        this.d = z;
        this.e = s99Var;
        this.f = f;
        this.h = f2;
        this.n = ga9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pl.f3(new zq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                cw1 cw1Var = this.b.s;
                hg0 L6 = cw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) cw1Var).currentAccount;
                    ca9.d(cw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    ca9.f();
                    return;
                }
                return;
        }
    }
}
