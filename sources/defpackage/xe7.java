package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class xe7 implements shc {
    public final byte a;
    public final fg7 b;

    public xe7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (fg7Var.X4 != messages_availableeffects) {
                    fg7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        vl.g(fg7Var.currentAccount).f(fg7Var.X4.documents);
                    }
                    fg7Var.getNotificationCenter().k(219, new Object[0]);
                }
                fg7Var.W4 = false;
                return;
            case 1:
                gl.d3(new tq6(fg7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                return;
            default:
                gl.d3(new yb7(fg7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
