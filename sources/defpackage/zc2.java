package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zc2 implements RequestDelegate {
    public final byte a;
    public final id2 b;

    public zc2(id2 id2Var, byte b) {
        this.a = b;
        this.b = id2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new hr1(id2Var, tL_error, tLObject, (byte) 14));
                return;
            case 1:
                cn.g3(new bd2(id2Var, (byte) 2));
                return;
            default:
                id2Var.getClass();
                cn.g3(new bd2(id2Var, (byte) 3));
                return;
        }
    }
}
