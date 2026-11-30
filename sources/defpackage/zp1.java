package defpackage;

import org.telegram.ui.ActionBar.e;
public final class zp1 implements Runnable {
    public final byte a;
    public final aq1 b;
    public final int c;
    public final boolean d;
    public final w79 e;
    public final float f;
    public final float h;
    public final k89 n;

    public zp1(aq1 aq1Var, int i, boolean z, w79 w79Var, float f, float f2, k89 k89Var, byte b) {
        this.a = b;
        this.b = aq1Var;
        this.c = i;
        this.d = z;
        this.e = w79Var;
        this.f = f;
        this.h = f2;
        this.n = k89Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                hl.e3(new zp1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                cv1 cv1Var = this.b.s;
                jf0 K6 = cv1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) cv1Var).currentAccount;
                    g89.d(cv1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    g89.f();
                    return;
                }
                return;
        }
    }
}
