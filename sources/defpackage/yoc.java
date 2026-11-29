package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yoc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final nh7 c;

    public yoc(VoIPService voIPService, nh7 nh7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = nh7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nh7 nh7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(nh7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(nh7Var, tLObject, tL_error);
                return;
        }
    }
}
