package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xj1 implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final cxc d;

    public xj1(zfb zfbVar, TLObject tLObject, TLRPC.TL_error tL_error, cxc cxcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = cxcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        cxc cxcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    cxcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e R = LaunchActivity.R();
                if (tL_error != null && R != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                        String M0 = uo6.M0(2131689472, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        HashMap hashMap = new HashMap();
                        int i = d7c.F5;
                        hashMap.put("info1", Integer.valueOf(d7c.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(d7c.v0(null, i, false)));
                        alertDialog$Builder.l(2131624128, 52, d7c.v0(null, i, false), hashMap);
                        efVar.a0 = true;
                        efVar.V = uo6.M0(2131752258, null);
                        efVar.X = uo6.M0(2131752377, null);
                        y50.v(null, 2131751964, alertDialog$Builder, null);
                    }
                } else {
                    b61.Y().g0(tL_error, false);
                }
                cxcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    zfb.c(str);
                    cxcVar.a(null);
                    return;
                }
                cxcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public xj1(TLObject tLObject, cxc cxcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = cxcVar;
        this.c = tL_error;
    }
}
