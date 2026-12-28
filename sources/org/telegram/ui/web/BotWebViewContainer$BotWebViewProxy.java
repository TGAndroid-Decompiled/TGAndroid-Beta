package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public hx0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                tg4.b("webviewproxy.postEvent: no container");
            } else {
                nm.h3(new jy6(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
