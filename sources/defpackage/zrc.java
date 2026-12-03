package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zrc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final oj7 c;

    public zrc(VoIPService voIPService, oj7 oj7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = oj7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        oj7 oj7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(oj7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(oj7Var, tLObject, tL_error);
                return;
        }
    }
}
