package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zj1 implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final kyc d;

    public zj1(ygb ygbVar, TLObject tLObject, TLRPC.TL_error tL_error, kyc kycVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = kycVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        kyc kycVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    kycVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e R = LaunchActivity.R();
                if (tL_error != null && R != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.O1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                        String M0 = xo6.M0(2131689472, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        HashMap hashMap = new HashMap();
                        int i = l8c.F5;
                        hashMap.put("info1", Integer.valueOf(l8c.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(l8c.v0(null, i, false)));
                        alertDialog$Builder.l(2131624128, 52, l8c.v0(null, i, false), hashMap);
                        efVar.a0 = true;
                        efVar.V = xo6.M0(2131752258, null);
                        efVar.X = xo6.M0(2131752377, null);
                        y50.v(null, 2131751964, alertDialog$Builder, null);
                    }
                } else {
                    d61.Y().g0(tL_error, false);
                }
                kycVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    ygb.c(str);
                    kycVar.a(null);
                    return;
                }
                kycVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public zj1(TLObject tLObject, kyc kycVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = kycVar;
        this.c = tL_error;
    }
}
