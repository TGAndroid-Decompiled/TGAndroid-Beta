package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public rv0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                yc4.b("webviewproxy.postEvent: no container");
            } else {
                gl.d3(new tu0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
