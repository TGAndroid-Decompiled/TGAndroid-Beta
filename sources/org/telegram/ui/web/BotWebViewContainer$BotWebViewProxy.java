package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public pw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ef4.b("webviewproxy.postEvent: no container");
            } else {
                pl.e3(new sv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
