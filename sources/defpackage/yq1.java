package defpackage;

import org.telegram.ui.ActionBar.e;
public final class yq1 implements Runnable {
    public final byte a;
    public final zq1 b;
    public final int c;
    public final boolean d;
    public final r99 e;
    public final float f;
    public final float h;
    public final fa9 n;

    public yq1(zq1 zq1Var, int i, boolean z, r99 r99Var, float f, float f2, fa9 fa9Var, byte b) {
        this.a = b;
        this.b = zq1Var;
        this.c = i;
        this.d = z;
        this.e = r99Var;
        this.f = f;
        this.h = f2;
        this.n = fa9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ol.e3(new yq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                bw1 bw1Var = this.b.s;
                gg0 L6 = bw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) bw1Var).currentAccount;
                    ba9.d(bw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    ba9.f();
                    return;
                }
                return;
        }
    }
}
