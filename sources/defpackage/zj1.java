package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class zj1 implements Runnable {
    public final byte a;
    public final vk1 b;

    public zj1(vk1 vk1Var, byte b) {
        this.a = b;
        this.b = vk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                v11.u(vk1Var.getContext(), kh6.M0(2131748139, null));
                return;
            case 1:
                v11.u(vk1Var.getContext(), kh6.M0(2131748105, null));
                return;
            case 2:
                gic gicVar = vk1Var.X0;
                if (gicVar != null) {
                    boolean z3 = vk1Var.f0;
                    if (vk1Var.R0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bic bicVar = gicVar.h3;
                    if (z == vk1Var.a1.a()) {
                        z2 = true;
                    }
                    bicVar.O(z2);
                    if (z3 && vk1Var.R0 != -1) {
                        vk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                vk1Var.k1 = vk1Var.j1;
                return;
            case 4:
                vk1Var.J0.setLoading(false);
                return;
            case 5:
                vk1Var.Y0.setVisibility(8);
                return;
            case 6:
                vk1Var.Y0.setVisibility(8);
                return;
            default:
                int i = vk1Var.o0;
                bm.r(vk1Var.s1);
                if (vk1Var.j1 != vk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = xi7.s1(i).h1(-vk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = vk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new dk1(vk1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
