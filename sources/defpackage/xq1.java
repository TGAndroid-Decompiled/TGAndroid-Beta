package defpackage;

import org.telegram.ui.ActionBar.e;
public final class xq1 implements Runnable {
    public final byte a;
    public final yq1 b;
    public final int c;
    public final boolean d;
    public final x69 e;
    public final float f;
    public final float h;
    public final l79 n;

    public xq1(yq1 yq1Var, int i, boolean z, x69 x69Var, float f, float f2, l79 l79Var, byte b) {
        this.a = b;
        this.b = yq1Var;
        this.c = i;
        this.d = z;
        this.e = x69Var;
        this.f = f;
        this.h = f2;
        this.n = l79Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                hm.d3(new xq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                zv1 zv1Var = this.b.s;
                jg0 L6 = zv1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) zv1Var).currentAccount;
                    h79.d(zv1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    h79.f();
                    return;
                }
                return;
        }
    }
}
