package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class x95 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public x95(of6 of6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = of6Var;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                ol.d3(new qt1((dd5) obj, tLObject, this.c, this.b, (byte) 5));
                return;
            case 1:
                of6 of6Var = (of6) obj;
                if (tLObject instanceof Vector) {
                    ol.d3(new qt1(of6Var, (Vector) tLObject, this.b, this.c, (byte) 7));
                    return;
                }
                return;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                return;
        }
    }

    public x95(zr7 zr7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = zr7Var;
        this.c = i;
        this.b = z;
    }
}
