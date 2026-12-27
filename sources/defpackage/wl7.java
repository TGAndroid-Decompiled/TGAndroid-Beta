package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class wl7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final TL_account.TL_webBrowserSettings c;

    public wl7(kq7 kq7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                sl7 sl7Var = kq7Var.v5;
                if (tL_webBrowserSettings != null) {
                    kq7Var.w5 = tL_webBrowserSettings;
                    kq7Var.getNotificationCenter().k(356, new Object[0]);
                }
                an.r(sl7Var);
                an.i3(sl7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    kq7Var.w5 = tL_webBrowserSettings;
                    kq7Var.getNotificationCenter().k(356, new Object[0]);
                    return;
                }
                return;
        }
    }
}
