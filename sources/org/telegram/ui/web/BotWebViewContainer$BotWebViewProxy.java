package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$BotWebViewProxy {
    public qw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                fd4.b("webviewproxy.postEvent: no container");
            } else {
                hm.c3(new tv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
