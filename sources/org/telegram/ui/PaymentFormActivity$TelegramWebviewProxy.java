package org.telegram.ui;

import android.webkit.JavascriptInterface;
class PaymentFormActivity$TelegramWebviewProxy {
    public final m a;

    public PaymentFormActivity$TelegramWebviewProxy(m mVar) {
        this.a = mVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        pm.h3(new f(this, str, str2, (byte) 1));
    }
}
