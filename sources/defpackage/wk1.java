package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wk1 implements RequestDelegate {
    public final byte a;
    public final fl1 b;

    public wk1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fl1 fl1Var = this.b;
        switch (b) {
            case 0:
                an.h3(new b31(fl1Var, tLObject, (byte) 29));
                return;
            case 1:
                an.h3(new b31(fl1Var, tL_error, (byte) 28));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(new vk1(fl1Var, (byte) 5));
                    return;
                }
                return;
            default:
                an.h3(new fy0(fl1Var, tL_error, tLObject, (byte) 19));
                return;
        }
    }
}
