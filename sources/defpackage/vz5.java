package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vz5 implements RequestDelegate {
    public final byte a;
    public final wz5 b;

    public vz5(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new hz5(wz5Var, tL_error, tLObject, (byte) 2));
                return;
            default:
                nm.h3(new va5(wz5Var, tL_error, (byte) 24));
                return;
        }
    }
}
