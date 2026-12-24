package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yq6 implements Runnable {
    public final byte a;
    public final or6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public yq6(or6 or6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = or6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        or6 or6Var = this.b;
        switch (b) {
            case 0:
                or6Var.g0(tLObject, tL_error);
                return;
            default:
                or6Var.getNotificationCenter().d(new yq6(or6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
