package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wh1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final qic d;

    public wh1(c3b c3bVar, TLObject tLObject, TLRPC.TL_error tL_error, qic qicVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = qicVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        qic qicVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    qicVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = pf6.M0(2131689472, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = xtb.L5;
                        hashMap.put("info1", Integer.valueOf(xtb.w0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(xtb.w0(null, i, false)));
                        alertDialog$Builder.l(2131624110, 52, xtb.w0(null, i, false), hashMap);
                        pdVar.X = true;
                        pdVar.S = pf6.M0(2131752291, null);
                        pdVar.U = pf6.M0(2131752407, null);
                        z00.u(null, 2131751998, alertDialog$Builder, null);
                    }
                } else {
                    b41.Y().g0(tL_error, false);
                }
                qicVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    c3b.c(str);
                    qicVar.a(null);
                    return;
                }
                qicVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public wh1(TLObject tLObject, qic qicVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = qicVar;
        this.c = tL_error;
    }
}
