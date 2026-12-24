package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ys1 implements Runnable {
    public final byte a;
    public final zs1 b;
    public final int c;
    public final boolean d;
    public final bm9 e;
    public final float f;
    public final float h;
    public final pm9 n;

    public ys1(zs1 zs1Var, int i, boolean z, bm9 bm9Var, float f, float f2, pm9 pm9Var, byte b) {
        this.a = b;
        this.b = zs1Var;
        this.c = i;
        this.d = z;
        this.e = bm9Var;
        this.f = f;
        this.h = f2;
        this.n = pm9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                cn.h3(new ys1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                yx1 yx1Var = this.b.s;
                di0 S6 = yx1Var.S6(this.c, true);
                if (this.d) {
                    i = ((e) yx1Var).currentAccount;
                    lm9.d(yx1Var, this.e, S6, null, this.f, this.h, this.n, i, 1);
                    lm9.f();
                    return;
                }
                return;
        }
    }
}
