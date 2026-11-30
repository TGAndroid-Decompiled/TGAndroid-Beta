package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class y46 implements Runnable {
    public final byte a;
    public final o56 b;

    public y46(o56 o56Var, byte b) {
        this.a = b;
        this.b = o56Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    o56Var.F2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                o56Var.s2.h(o56Var.W1, false);
                o56Var.l1();
                return;
            case 2:
                HashSet hashSet = o56Var.t2;
                e31 Y = e31.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = sc6.a0(null, null, 2131748889, uv2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = sc6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    b00.v(G, Y, 2131624343, 36);
                    return;
                }
                return;
            case 3:
                d51 d51Var = o56Var.N2;
                TLRPC.ChatFull N0 = ce7.s1(o56Var.a).N0(-o56Var.V1);
                d51Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (fd2.N(o56Var.f1())) {
                    if (o56Var.z2.getParent() != null) {
                        ((ViewGroup) o56Var.z2.getParent()).removeView(o56Var.z2);
                    }
                    sb sbVar = o56Var.G2;
                    if (sbVar != null && sbVar.getParent() != null) {
                        ((ViewGroup) o56Var.G2.getParent()).removeView(o56Var.G2);
                    }
                    o56Var.n1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
