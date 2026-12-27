package org.telegram.ui.web;

import android.webkit.JavascriptInterface;
public class BotWebViewContainer$WebViewProxy {
    public hy0 a;
    public final cy0 b;

    public BotWebViewContainer$WebViewProxy(cy0 cy0Var, hy0 hy0Var) {
        this.b = cy0Var;
        this.a = hy0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        an.h3(new fy0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        an.h3(new yn7(this, str, bArr, str2, str3, (byte) 10));
    }
}
