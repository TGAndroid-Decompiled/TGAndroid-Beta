package defpackage;

import android.os.Bundle;
public final class wo2 implements Runnable {
    public final byte a;
    public final fp2 b;

    public wo2(fp2 fp2Var, byte b) {
        this.a = b;
        this.b = fp2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fp2 fp2Var = this.b;
        switch (b) {
            case 0:
                fp2Var.t1.d.i3.g1(1, fp2Var.N1.b);
                fp2Var.k1.a(false, true);
                fp2Var.s0 = true;
                vs4 vs4Var = fp2Var.w1;
                pm.x1(vs4Var.r);
                vs4Var.r.clearFocus();
                return;
            case 1:
                fp2Var.v1.d.i3.g1(1, fp2Var.N1.b);
                fp2Var.l1.a(false, true);
                fp2Var.s0 = true;
                vs4 vs4Var2 = fp2Var.x1;
                pm.x1(vs4Var2.r);
                vs4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", fp2Var.n1);
                fp2Var.s1.presentFragment(new go2(bundle));
                fp2Var.dismiss();
                return;
        }
    }
}
