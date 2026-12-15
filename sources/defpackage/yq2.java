package defpackage;

import android.os.Bundle;
public final class yq2 implements Runnable {
    public final byte a;
    public final ir2 b;

    public yq2(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                ir2Var.q1.d.g3.g1(1, ir2Var.K1.b);
                ir2Var.h1.a(false, true);
                ir2Var.p0 = true;
                ou4 ou4Var = ir2Var.t1;
                bm.w1(ou4Var.r);
                ou4Var.r.clearFocus();
                return;
            case 1:
                ir2Var.s1.d.g3.g1(1, ir2Var.K1.b);
                ir2Var.i1.a(false, true);
                ir2Var.p0 = true;
                ou4 ou4Var2 = ir2Var.u1;
                bm.w1(ou4Var2.r);
                ou4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", ir2Var.k1);
                ir2Var.p1.presentFragment(new iq2(bundle));
                ir2Var.dismiss();
                return;
        }
    }
}
