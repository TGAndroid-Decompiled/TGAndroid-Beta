package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public nx0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                pj4.b("webviewproxy.postEvent: no container");
            } else {
                cm.f3(new e47(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
