package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xn6 implements Runnable {
    public final byte a;
    public final no6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public xn6(no6 no6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = no6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                no6Var.g0(tLObject, tL_error);
                return;
            default:
                no6Var.getNotificationCenter().d(new xn6(no6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
