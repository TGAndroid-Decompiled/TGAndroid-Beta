package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class w2b implements RequestDelegate {
    public final byte a;
    public final o6b b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public w2b(o6b o6bVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.g3(new d3b(this.b, tL_error, this.c, tLObject, this.d));
                return;
            default:
                bm.g3(new d3b(this.b, tLObject, this.c, this.d, tL_error));
                return;
        }
    }
}
