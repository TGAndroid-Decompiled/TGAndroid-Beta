package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yif implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final xl7 c;

    public yif(VoIPService voIPService, xl7 xl7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = xl7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xl7 xl7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(xl7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(xl7Var, tLObject, tL_error);
                return;
        }
    }
}
