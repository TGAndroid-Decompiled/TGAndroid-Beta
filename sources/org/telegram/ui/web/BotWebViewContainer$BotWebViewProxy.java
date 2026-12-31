package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public ww0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                qe4.b("webviewproxy.postEvent: no container");
            } else {
                pm.h3(new zv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
