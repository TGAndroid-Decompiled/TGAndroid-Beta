package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class wd7 implements ngc {
    public final byte a;
    public final ef7 b;

    public wd7(ef7 ef7Var, byte b) {
        this.a = b;
        this.b = ef7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ef7Var.X4 != messages_availableeffects) {
                    ef7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        wl.g(ef7Var.currentAccount).f(ef7Var.X4.documents);
                    }
                    ef7Var.getNotificationCenter().k(219, new Object[0]);
                }
                ef7Var.W4 = false;
                return;
            case 1:
                hl.d3(new ya7(ef7Var, (TLRPC.TL_help_appConfig) obj, (byte) 0));
                return;
            default:
                hl.d3(new xa7(ef7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
