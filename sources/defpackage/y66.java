package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class y66 implements Runnable {
    public final byte a;
    public final o76 b;

    public y66(o76 o76Var, byte b) {
        this.a = b;
        this.b = o76Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    o76Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                o76Var.o2.h(o76Var.S1, false);
                o76Var.f1();
                return;
            case 2:
                HashSet hashSet = o76Var.p2;
                p31 Y = p31.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = ue6.a0(null, null, 2131748889, pw2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = ue6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    m00.v(G, Y, 2131624343, 36);
                    return;
                }
                return;
            case 3:
                o51 o51Var = o76Var.J2;
                TLRPC.ChatFull N0 = fg7.s1(o76Var.a).N0(-o76Var.R1);
                o51Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (ae2.N(o76Var.Z0())) {
                    if (o76Var.v2.getParent() != null) {
                        ((ViewGroup) o76Var.v2.getParent()).removeView(o76Var.v2);
                    }
                    sb sbVar = o76Var.C2;
                    if (sbVar != null && sbVar.getParent() != null) {
                        ((ViewGroup) o76Var.C2.getParent()).removeView(o76Var.C2);
                    }
                    o76Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
