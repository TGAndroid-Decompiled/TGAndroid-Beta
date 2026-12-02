package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public ow0 a;
    public final kw0 b;

    public BotWebViewContainer$WebViewProxy(kw0 kw0Var, ow0 ow0Var) {
        this.b = kw0Var;
        this.a = ow0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        ol.d3(new rv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        ol.d3(new pe7(this, str, bArr, str2, str3, (byte) 10));
    }
}
