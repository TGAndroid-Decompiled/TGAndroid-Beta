package defpackage;

import android.os.Bundle;
public final class wo2 implements Runnable {
    public final byte a;
    public final gp2 b;

    public wo2(gp2 gp2Var, byte b) {
        this.a = b;
        this.b = gp2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gp2 gp2Var = this.b;
        switch (b) {
            case 0:
                gp2Var.u1.d.f3.g1(1, gp2Var.O1.b);
                gp2Var.l1.a(false, true);
                gp2Var.r0 = true;
                or4 or4Var = gp2Var.x1;
                gl.u1(or4Var.r);
                or4Var.r.clearFocus();
                return;
            case 1:
                gp2Var.w1.d.f3.g1(1, gp2Var.O1.b);
                gp2Var.m1.a(false, true);
                gp2Var.r0 = true;
                or4 or4Var2 = gp2Var.y1;
                gl.u1(or4Var2.r);
                or4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", gp2Var.o1);
                gp2Var.t1.presentFragment(new go2(bundle));
                gp2Var.dismiss();
                return;
        }
    }
}
