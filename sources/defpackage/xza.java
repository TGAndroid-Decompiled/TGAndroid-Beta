package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xza implements RequestDelegate {
    public final byte a;
    public final d2b b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public xza(d2b d2bVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pl.e3(new d0b(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                pl.e3(new d0b(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
