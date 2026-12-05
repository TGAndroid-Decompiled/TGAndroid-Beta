package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public pw0 a;
    public final lw0 b;

    public BotWebViewContainer$WebViewProxy(lw0 lw0Var, pw0 pw0Var) {
        this.b = lw0Var;
        this.a = pw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        pl.e3(new sv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        pl.e3(new ze7(this, str, bArr, str2, str3, (byte) 10));
    }
}
