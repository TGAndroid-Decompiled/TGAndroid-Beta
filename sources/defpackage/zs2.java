package defpackage;

import android.os.Bundle;
public final class zs2 implements Runnable {
    public final byte a;
    public final it2 b;

    public zs2(it2 it2Var, byte b) {
        this.a = b;
        this.b = it2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it2 it2Var = this.b;
        switch (b) {
            case 0:
                it2Var.t1.d.i3.g1(1, it2Var.N1.b);
                it2Var.k1.a(false, true);
                it2Var.s0 = true;
                iz4 iz4Var = it2Var.w1;
                an.x1(iz4Var.r);
                iz4Var.r.clearFocus();
                return;
            case 1:
                it2Var.v1.d.i3.g1(1, it2Var.N1.b);
                it2Var.l1.a(false, true);
                it2Var.s0 = true;
                iz4 iz4Var2 = it2Var.x1;
                an.x1(iz4Var2.r);
                iz4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", it2Var.n1);
                it2Var.s1.presentFragment(new is2(bundle));
                it2Var.dismiss();
                return;
        }
    }
}
