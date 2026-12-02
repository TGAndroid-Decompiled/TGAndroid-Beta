package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public ow0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ve4.b("webviewproxy.postEvent: no container");
            } else {
                ol.d3(new rv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
