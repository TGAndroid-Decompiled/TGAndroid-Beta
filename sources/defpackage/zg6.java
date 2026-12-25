package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class zg6 implements Runnable {
    public final byte a;
    public final ph6 b;

    public zg6(ph6 ph6Var, byte b) {
        this.a = b;
        this.b = ph6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        ph6 ph6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    ph6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                ph6Var.r2.h(ph6Var.V1, false);
                ph6Var.g1();
                return;
            case 2:
                HashSet hashSet = ph6Var.s2;
                b61 Y = b61.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = uo6.a0(null, null, 2131748785, h03.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = uo6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    y50.w(G, Y, 2131624361, 36);
                    return;
                }
                return;
            case 3:
                d81 d81Var = ph6Var.M2;
                TLRPC.ChatFull P0 = cq7.w1(ph6Var.a).P0(-ph6Var.U1);
                d81Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                return;
            default:
                if (fh2.N(ph6Var.a1())) {
                    if (ph6Var.y2.getParent() != null) {
                        ((ViewGroup) ph6Var.y2.getParent()).removeView(ph6Var.y2);
                    }
                    wb wbVar = ph6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) ph6Var.F2.getParent()).removeView(ph6Var.F2);
                    }
                    ph6Var.m1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
