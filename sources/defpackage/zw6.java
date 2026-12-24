package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zw6 implements Runnable {
    public final byte a;
    public final qx6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public zw6(qx6 qx6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = qx6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        qx6 qx6Var = this.b;
        switch (b) {
            case 0:
                qx6Var.n0(tLObject, tL_error);
                return;
            default:
                qx6Var.getNotificationCenter().d(new zw6(qx6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
