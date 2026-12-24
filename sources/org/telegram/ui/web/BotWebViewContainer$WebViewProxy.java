package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public my0 a;
    public final hy0 b;

    public BotWebViewContainer$WebViewProxy(hy0 hy0Var, my0 my0Var) {
        this.b = hy0Var;
        this.a = my0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        cn.g3(new ky0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        cn.g3(new fo7(this, str, bArr, str2, str3, (byte) 10));
    }
}
