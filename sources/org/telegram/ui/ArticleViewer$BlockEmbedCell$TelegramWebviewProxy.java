package org.telegram.ui;

import android.webkit.JavascriptInterface;
public class ArticleViewer$BlockEmbedCell$TelegramWebviewProxy {
    public final h a;

    public ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(h hVar) {
        this.a = hVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        pm.h3(new f(this, str, str2, (byte) 0));
    }
}
