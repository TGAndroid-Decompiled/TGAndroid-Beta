package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xw6 implements Runnable {
    public final byte a;
    public final nx6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public xw6(nx6 nx6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = nx6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        nx6 nx6Var = this.b;
        switch (b) {
            case 0:
                nx6Var.n0(tLObject, tL_error);
                return;
            default:
                nx6Var.getNotificationCenter().d(new xw6(nx6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
