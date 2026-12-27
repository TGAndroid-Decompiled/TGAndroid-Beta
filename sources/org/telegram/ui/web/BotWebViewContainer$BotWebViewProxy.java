package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public hy0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                mk4.b("webviewproxy.postEvent: no container");
            } else {
                an.h3(new h57(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
