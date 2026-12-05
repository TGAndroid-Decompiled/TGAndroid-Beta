package defpackage;

import org.telegram.ui.ActionBar.e;
public final class yq1 implements Runnable {
    public final byte a;
    public final zq1 b;
    public final int c;
    public final boolean d;
    public final za9 e;
    public final float f;
    public final float h;
    public final nb9 n;

    public yq1(zq1 zq1Var, int i, boolean z, za9 za9Var, float f, float f2, nb9 nb9Var, byte b) {
        this.a = b;
        this.b = zq1Var;
        this.c = i;
        this.d = z;
        this.e = za9Var;
        this.f = f;
        this.h = f2;
        this.n = nb9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pl.f3(new yq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                bw1 bw1Var = this.b.s;
                hg0 L6 = bw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) bw1Var).currentAccount;
                    jb9.d(bw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    jb9.f();
                    return;
                }
                return;
        }
    }
}
