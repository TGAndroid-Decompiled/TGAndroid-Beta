package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xve implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xve(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new p1b((yve) this.b, tLObject, (String) this.c, (ze) this.d, (byte) 17));
                return;
            case 1:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new p1b(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 21));
                    return;
                } else {
                    nm.h3(new lne(twoStepVerificationActivity, tL_error, (byte) 21));
                    return;
                }
            case 2:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((olc) this.c, (uae) this.d, tLObject, tL_error);
                return;
            case 3:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (nmf) this.d, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (nmf) this.d, tLObject, tL_error);
                return;
        }
    }
}
