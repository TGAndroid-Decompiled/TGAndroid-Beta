package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zqc implements RequestDelegate {
    public final byte a;
    public final VoIPService b;
    public final ui7 c;

    public zqc(VoIPService voIPService, ui7 ui7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = ui7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ui7 ui7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(ui7Var, tLObject, tL_error);
                return;
            default:
                voIPService.lambda$acceptIncomingCall$100(ui7Var, tLObject, tL_error);
                return;
        }
    }
}
