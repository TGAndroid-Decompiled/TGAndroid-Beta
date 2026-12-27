package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yjb implements RequestDelegate {
    public final byte a;
    public final elb b;

    public yjb(elb elbVar, byte b) {
        this.a = b;
        this.b = elbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        elb elbVar = this.b;
        switch (b) {
            case 0:
                elbVar.q0(tLObject);
                return;
            default:
                elbVar.r0(tLObject);
                return;
        }
    }
}
