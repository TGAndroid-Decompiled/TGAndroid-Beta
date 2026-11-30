package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public rv0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ed4.b("webviewproxy.postEvent: no container");
            } else {
                hl.d3(new tu0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
