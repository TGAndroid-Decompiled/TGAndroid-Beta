package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class xa7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final TL_account.TL_webBrowserSettings c;

    public xa7(ef7 ef7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ua7 ua7Var = ef7Var.n5;
                if (tL_webBrowserSettings != null) {
                    ef7Var.o5 = tL_webBrowserSettings;
                    ef7Var.getNotificationCenter().k(350, new Object[0]);
                }
                hl.r(ua7Var);
                hl.e3(ua7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    ef7Var.o5 = tL_webBrowserSettings;
                    ef7Var.getNotificationCenter().k(350, new Object[0]);
                    return;
                }
                return;
        }
    }
}
