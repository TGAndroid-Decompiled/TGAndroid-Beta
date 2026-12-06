package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public uw0 a;
    public final qw0 b;

    public BotWebViewContainer$WebViewProxy(qw0 qw0Var, uw0 uw0Var) {
        this.b = qw0Var;
        this.a = uw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        ul.e3(new xv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        ul.e3(new cf7(this, str, bArr, str2, str3, (byte) 10));
    }
}
