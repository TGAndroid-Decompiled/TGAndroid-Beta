package defpackage;

import android.os.Bundle;
public final class wq2 implements Runnable {
    public final byte a;
    public final gr2 b;

    public wq2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                gr2Var.q1.d.f3.g1(1, gr2Var.K1.b);
                gr2Var.h1.a(false, true);
                gr2Var.p0 = true;
                ou4 ou4Var = gr2Var.t1;
                bm.x1(ou4Var.r);
                ou4Var.r.clearFocus();
                return;
            case 1:
                gr2Var.s1.d.f3.g1(1, gr2Var.K1.b);
                gr2Var.i1.a(false, true);
                gr2Var.p0 = true;
                ou4 ou4Var2 = gr2Var.u1;
                bm.x1(ou4Var2.r);
                ou4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", gr2Var.k1);
                gr2Var.p1.presentFragment(new gq2(bundle));
                gr2Var.dismiss();
                return;
        }
    }
}
