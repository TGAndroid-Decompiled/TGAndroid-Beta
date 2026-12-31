package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class xuf implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final wi7 c;

    public xuf(VoIPService voIPService, wi7 wi7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = wi7Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        wi7 wi7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(wi7Var, tLObject, jxbVar);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(wi7Var, tLObject, jxbVar);
                return;
        }
    }
}
