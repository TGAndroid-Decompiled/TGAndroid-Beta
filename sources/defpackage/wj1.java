package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wj1 implements Runnable {
    public final byte a;
    public final sk1 b;

    public wj1(sk1 sk1Var, byte b) {
        this.a = b;
        this.b = sk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                v11.u(sk1Var.getContext(), jh6.M0(2131748131, null));
                return;
            case 1:
                v11.u(sk1Var.getContext(), jh6.M0(2131748097, null));
                return;
            case 2:
                whc whcVar = sk1Var.X0;
                if (whcVar != null) {
                    boolean z3 = sk1Var.f0;
                    if (sk1Var.R0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rhc rhcVar = whcVar.h3;
                    if (z == sk1Var.a1.a()) {
                        z2 = true;
                    }
                    rhcVar.O(z2);
                    if (z3 && sk1Var.R0 != -1) {
                        sk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                sk1Var.k1 = sk1Var.j1;
                return;
            case 4:
                sk1Var.J0.setLoading(false);
                return;
            case 5:
                sk1Var.Y0.setVisibility(8);
                return;
            case 6:
                sk1Var.Y0.setVisibility(8);
                return;
            default:
                int i = sk1Var.o0;
                am.r(sk1Var.s1);
                if (sk1Var.j1 != sk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = li7.s1(i).h1(-sk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = sk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new ak1(sk1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
