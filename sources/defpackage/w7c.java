package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.TwoStepVerificationActivity;
public final class w7c implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public w7c(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new bbb(tLObject, (j8c) this.b, (k8c) this.c, (TLRPC.TL_theme) this.d, (byte) 15));
                return;
            case 1:
                cn.g3(new bbb((sic) this.b, tLObject, (String) this.c, (ef) this.d, (byte) 17));
                return;
            case 2:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new bbb(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 21));
                    return;
                } else {
                    cn.g3(new y9c(twoStepVerificationActivity, tL_error, (byte) 20));
                    return;
                }
            case 3:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TLMethod_phone_exportGroupCallInvite) this.d, tLObject, tL_error);
                return;
            case 4:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (w8d) this.d, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (w8d) this.d, tLObject, tL_error);
                return;
        }
    }
}
