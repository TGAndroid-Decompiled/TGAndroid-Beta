package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public hx0 a;
    public final cx0 b;

    public BotWebViewContainer$WebViewProxy(cx0 cx0Var, hx0 hx0Var) {
        this.b = cx0Var;
        this.a = hx0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        nm.h3(new fx0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        nm.h3(new sg7(this, str, bArr, str2, str3, (byte) 10));
    }
}
