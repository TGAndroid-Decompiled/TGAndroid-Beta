package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ws1 implements Runnable {
    public final byte a;
    public final xs1 b;
    public final int c;
    public final boolean d;
    public final bl9 e;
    public final float f;
    public final float h;
    public final pl9 n;

    public ws1(xs1 xs1Var, int i, boolean z, bl9 bl9Var, float f, float f2, pl9 pl9Var, byte b) {
        this.a = b;
        this.b = xs1Var;
        this.c = i;
        this.d = z;
        this.e = bl9Var;
        this.f = f;
        this.h = f2;
        this.n = pl9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                cn.h3(new ws1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                wx1 wx1Var = this.b.s;
                di0 S6 = wx1Var.S6(this.c, true);
                if (this.d) {
                    i = ((e) wx1Var).currentAccount;
                    ll9.d(wx1Var, this.e, S6, null, this.f, this.h, this.n, i, 1);
                    ll9.f();
                    return;
                }
                return;
        }
    }
}
