package defpackage;

import org.telegram.ui.ActionBar.e;
public final class zp1 implements Runnable {
    public final byte a;
    public final aq1 b;
    public final int c;
    public final boolean d;
    public final q69 e;
    public final float f;
    public final float h;
    public final e79 n;

    public zp1(aq1 aq1Var, int i, boolean z, q69 q69Var, float f, float f2, e79 e79Var, byte b) {
        this.a = b;
        this.b = aq1Var;
        this.c = i;
        this.d = z;
        this.e = q69Var;
        this.f = f;
        this.h = f2;
        this.n = e79Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                gl.e3(new zp1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                cv1 cv1Var = this.b.s;
                jf0 K6 = cv1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) cv1Var).currentAccount;
                    a79.d(cv1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    a79.f();
                    return;
                }
                return;
        }
    }
}
