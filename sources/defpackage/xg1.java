package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xg1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final ngc d;

    public xg1(e1b e1bVar, TLObject tLObject, TLRPC.TL_error tL_error, ngc ngcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = ngcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        ngc ngcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    ngcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = xd6.M0(2131689472, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = xrb.L5;
                        hashMap.put("info1", Integer.valueOf(xrb.w0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(xrb.w0(null, i, false)));
                        alertDialog$Builder.l(2131624110, 52, xrb.w0(null, i, false), hashMap);
                        idVar.X = true;
                        idVar.S = xd6.M0(2131752291, null);
                        idVar.U = xd6.M0(2131752407, null);
                        b00.u(null, 2131751998, alertDialog$Builder, null);
                    }
                } else {
                    e31.Y().g0(tL_error, false);
                }
                ngcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    e1b.c(str);
                    ngcVar.a(null);
                    return;
                }
                ngcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public xg1(TLObject tLObject, ngc ngcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = ngcVar;
        this.c = tL_error;
    }
}
