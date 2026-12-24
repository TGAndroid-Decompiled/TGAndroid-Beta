package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public vw0 a;
    public final qw0 b;

    public BotWebViewContainer$WebViewProxy(qw0 qw0Var, vw0 vw0Var) {
        this.b = qw0Var;
        this.a = vw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        bm.g3(new tw0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        bm.g3(new di7(this, str, bArr, str2, str3, (byte) 10));
    }
}
