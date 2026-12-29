package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class wa6 implements Runnable {
    public final byte a;
    public final kb6 b;

    public wa6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    kb6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                kb6Var.r2.h(kb6Var.V1, false);
                kb6Var.g1();
                return;
            case 2:
                HashSet hashSet = kb6Var.s2;
                v41 Y = v41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = fj6.a0(null, null, 2131748785, jx2.n((k2d) hashSet.iterator().next()));
                    } else {
                        G = fj6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    h50.w(G, Y, 2131624361, 36);
                    return;
                }
                return;
            case 3:
                w61 w61Var = kb6Var.M2;
                dxb P0 = mk7.w1(kb6Var.a).P0(-kb6Var.U1);
                w61Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                return;
            default:
                if (qe2.N(kb6Var.a1())) {
                    if (kb6Var.y2.getParent() != null) {
                        ((ViewGroup) kb6Var.y2.getParent()).removeView(kb6Var.y2);
                    }
                    ub ubVar = kb6Var.F2;
                    if (ubVar != null && ubVar.getParent() != null) {
                        ((ViewGroup) kb6Var.F2.getParent()).removeView(kb6Var.F2);
                    }
                    kb6Var.m1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
