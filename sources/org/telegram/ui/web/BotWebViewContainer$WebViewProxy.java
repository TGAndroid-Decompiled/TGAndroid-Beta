package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public zw0 a;
    public final uw0 b;

    public BotWebViewContainer$WebViewProxy(uw0 uw0Var, zw0 zw0Var) {
        this.b = uw0Var;
        this.a = zw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        bm.f3(new xw0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        bm.f3(new sg7(this, str, bArr, str2, str3, (byte) 10));
    }
}
