package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wga implements Runnable {
    public final byte a;
    public final oha b;
    public final TLRPC.TL_error c;
    public final e d;
    public final xzd e;

    public wga(oha ohaVar, TLRPC.TL_error tL_error, e eVar, xzd xzdVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = xzdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xzd xzdVar = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                qk.c0(ohaVar.currentAccount, tL_error, eVar, xzdVar, new Object[0]);
                return;
            default:
                qk.c0(ohaVar.currentAccount, tL_error, eVar, xzdVar, new Object[0]);
                return;
        }
    }
}
