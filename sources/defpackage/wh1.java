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
    public final pic d;

    public wh1(b3b b3bVar, TLObject tLObject, TLRPC.TL_error tL_error, pic picVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = picVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        pic picVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    picVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = of6.M0(2131689472, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = wtb.L5;
                        hashMap.put("info1", Integer.valueOf(wtb.w0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(wtb.w0(null, i, false)));
                        alertDialog$Builder.l(2131624110, 52, wtb.w0(null, i, false), hashMap);
                        pdVar.X = true;
                        pdVar.S = of6.M0(2131752291, null);
                        pdVar.U = of6.M0(2131752407, null);
                        z00.u(null, 2131751998, alertDialog$Builder, null);
                    }
                } else {
                    b41.Y().g0(tL_error, false);
                }
                picVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    b3b.c(str);
                    picVar.a(null);
                    return;
                }
                picVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public wh1(TLObject tLObject, pic picVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = picVar;
        this.c = tL_error;
    }
}
