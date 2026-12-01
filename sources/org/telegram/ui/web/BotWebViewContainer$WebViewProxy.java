package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public cw0 a;
    public final yv0 b;

    public BotWebViewContainer$WebViewProxy(yv0 yv0Var, cw0 cw0Var) {
        this.b = yv0Var;
        this.a = cw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        gl.d3(new fv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        gl.d3(new wd7(this, str, bArr, str2, str3, (byte) 10));
    }
}
