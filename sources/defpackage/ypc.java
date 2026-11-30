package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ypc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final uh7 c;

    public ypc(VoIPService voIPService, uh7 uh7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = uh7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uh7 uh7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(uh7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(uh7Var, tLObject, tL_error);
                return;
        }
    }
}
