package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class zc7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final TL_account.TL_webBrowserSettings c;

    public zc7(kh7 kh7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    kh7Var.q5 = tL_webBrowserSettings;
                    kh7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
            default:
                wc7 wc7Var = kh7Var.p5;
                if (tL_webBrowserSettings != null) {
                    kh7Var.q5 = tL_webBrowserSettings;
                    kh7Var.getNotificationCenter().k(352, new Object[0]);
                }
                pl.r(wc7Var);
                pl.f3(wc7Var, 3600010L);
                return;
        }
    }
}
