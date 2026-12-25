package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public ly0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                rk4.b("webviewproxy.postEvent: no container");
            } else {
                cn.g3(new z47(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
