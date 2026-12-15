package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class xh7 implements qmc {
    public final byte a;
    public final ij7 b;

    public xh7(ij7 ij7Var, byte b) {
        this.a = b;
        this.b = ij7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ij7Var.b5 != messages_availableeffects) {
                    ij7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(ij7Var.currentAccount).f(ij7Var.b5.documents);
                    }
                    ij7Var.getNotificationCenter().k(221, new Object[0]);
                }
                ij7Var.a5 = false;
                return;
            case 1:
                bm.f3(new xe7(ij7Var, (TLRPC.TL_help_appConfig) obj, (byte) 4));
                return;
            default:
                bm.f3(new ze7(ij7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
