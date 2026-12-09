package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public zw0 a;
    public final vw0 b;

    public BotWebViewContainer$WebViewProxy(vw0 vw0Var, zw0 zw0Var) {
        this.b = vw0Var;
        this.a = zw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        bm.f3(new cw0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        bm.f3(new ig7(this, str, bArr, str2, str3, (byte) 10));
    }
}
