package org.telegram.ui.web;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.io.InputStream;
import org.telegram.ui.LaunchActivity;
public final class a implements ubf {
    public final wqe a;
    public final boolean[] b;
    public final xqe c;
    public final fzf d;
    public final ubf e;

    public a(wqe wqeVar, boolean[] zArr, xqe xqeVar, fzf fzfVar, ubf ubfVar) {
        this.a = wqeVar;
        this.b = zArr;
        this.c = xqeVar;
        this.d = fzfVar;
        this.e = ubfVar;
    }

    @Override
    public final void a(Object obj) {
        wqe wqeVar = this.a;
        boolean[] zArr = this.b;
        xqe xqeVar = this.c;
        fzf fzfVar = this.d;
        ubf ubfVar = this.e;
        InputStream inputStream = (InputStream) obj;
        xqe.a(wqeVar);
        if (zArr[0]) {
            return;
        }
        wqe d = xqe.d(xqeVar, "readHTML");
        String str = fzfVar.a;
        final yv0 yv0Var = new yv0(d, zArr, xqeVar, fzfVar, ubfVar, (byte) 9);
        if (inputStream == null) {
            yv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = nm.X(context);
        if (X == null) {
            yv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            yv0Var.a(null);
            return;
        }
        final zyf zyfVar = new zyf(context, (byte) 0);
        ((ViewGroup) rootView).addView(zyfVar);
        final WebView webView = new WebView(context);
        WebSettings settings = webView.getSettings();
        settings.setAllowContentAccess(false);
        settings.setDatabaseEnabled(false);
        settings.setAllowFileAccess(false);
        settings.setJavaScriptEnabled(true);
        settings.setSaveFormData(false);
        settings.setGeolocationEnabled(false);
        settings.setDomStorageEnabled(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        webView.setWebViewClient(new azf(fzfVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        zyfVar.addView(webView, euh.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                nm.h3(new g6b(zArr2, webView, zyfVar, str2, yv0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
