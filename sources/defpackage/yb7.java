package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class yb7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final TL_account.TL_webBrowserSettings c;

    public yb7(fg7 fg7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                vb7 vb7Var = fg7Var.n5;
                if (tL_webBrowserSettings != null) {
                    fg7Var.o5 = tL_webBrowserSettings;
                    fg7Var.getNotificationCenter().k(350, new Object[0]);
                }
                gl.r(vb7Var);
                gl.e3(vb7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    fg7Var.o5 = tL_webBrowserSettings;
                    fg7Var.getNotificationCenter().k(350, new Object[0]);
                    return;
                }
                return;
        }
    }
}
