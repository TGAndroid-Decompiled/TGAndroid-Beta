package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public ww0 a;
    public final sw0 b;

    public BotWebViewContainer$WebViewProxy(sw0 sw0Var, ww0 ww0Var) {
        this.b = sw0Var;
        this.a = ww0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        pm.h3(new zv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        pm.h3(new vd7(this, str, bArr, str2, str3, (byte) 10));
    }
}
