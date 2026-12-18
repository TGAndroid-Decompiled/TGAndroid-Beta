package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public nx0 a;
    public final ix0 b;

    public BotWebViewContainer$WebViewProxy(ix0 ix0Var, nx0 nx0Var) {
        this.b = ix0Var;
        this.a = nx0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        cm.f3(new lx0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        cm.f3(new nm7(this, str, bArr, str2, str3, (byte) 10));
    }
}
