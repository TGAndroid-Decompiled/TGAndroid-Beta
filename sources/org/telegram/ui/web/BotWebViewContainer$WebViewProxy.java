package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public ly0 a;
    public final gy0 b;

    public BotWebViewContainer$WebViewProxy(gy0 gy0Var, ly0 ly0Var) {
        this.b = gy0Var;
        this.a = ly0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        cn.g3(new jy0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        cn.g3(new rn7(this, str, bArr, str2, str3, (byte) 10));
    }
}
