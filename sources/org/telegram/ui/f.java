package org.telegram.ui;

import org.json.JSONObject;
import org.telegram.messenger.Utilities;
public final class f implements Runnable {
    public final byte a;
    public final String b;
    public final String c;
    public final Object d;

    public f(Object obj, String str, String str2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        String str2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                h hVar = ((ArticleViewer$BlockEmbedCell$TelegramWebviewProxy) obj).a;
                if ("resize_frame".equals(str2)) {
                    try {
                        hVar.r = Utilities.A(twh.c(str).getString("height")).intValue();
                        hVar.requestLayout();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            default:
                m mVar = ((PaymentFormActivity$TelegramWebviewProxy) obj).a;
                if (mVar.getParentActivity() != null && str2.equals("payment_form_submit")) {
                    try {
                        JSONObject c = twh.c(str);
                        mVar.A0 = c.getJSONObject("credentials").toString();
                        mVar.B0 = c.getString("title");
                    } catch (Throwable th) {
                        mVar.A0 = str;
                        tg4.g(th, true);
                    }
                    mVar.q0();
                    return;
                }
                return;
        }
    }
}
