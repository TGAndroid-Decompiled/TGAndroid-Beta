package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wtc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final gk7 c;

    public wtc(VoIPService voIPService, gk7 gk7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = gk7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gk7 gk7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(gk7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(gk7Var, tLObject, tL_error);
                return;
        }
    }
}
