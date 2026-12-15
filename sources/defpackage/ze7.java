package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class ze7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final TL_account.TL_webBrowserSettings c;

    public ze7(ij7 ij7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ue7 ue7Var = ij7Var.r5;
                if (tL_webBrowserSettings != null) {
                    ij7Var.s5 = tL_webBrowserSettings;
                    ij7Var.getNotificationCenter().k(352, new Object[0]);
                }
                bm.r(ue7Var);
                bm.g3(ue7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    ij7Var.s5 = tL_webBrowserSettings;
                    ij7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
