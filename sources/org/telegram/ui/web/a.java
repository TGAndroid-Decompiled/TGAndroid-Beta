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
public final class a implements cxc {
    public final fcc a;
    public final boolean[] b;
    public final gcc c;
    public final jkd d;
    public final cxc e;

    public a(fcc fccVar, boolean[] zArr, gcc gccVar, jkd jkdVar, cxc cxcVar) {
        this.a = fccVar;
        this.b = zArr;
        this.c = gccVar;
        this.d = jkdVar;
        this.e = cxcVar;
    }

    @Override
    public final void a(Object obj) {
        fcc fccVar = this.a;
        boolean[] zArr = this.b;
        gcc gccVar = this.c;
        jkd jkdVar = this.d;
        cxc cxcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        gcc.a(fccVar);
        if (zArr[0]) {
            return;
        }
        fcc d = gcc.d(gccVar, "readHTML");
        String str = jkdVar.a;
        final cx0 cx0Var = new cx0(d, zArr, gccVar, jkdVar, cxcVar, (byte) 9);
        if (inputStream == null) {
            cx0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = cn.X(context);
        if (X == null) {
            cx0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            cx0Var.a(null);
            return;
        }
        final s79 s79Var = new s79(context, (byte) 23);
        ((ViewGroup) rootView).addView(s79Var);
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
        webView.setWebViewClient(new ekd(jkdVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        s79Var.addView(webView, eff.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                cn.g3(new web(zArr2, webView, s79Var, str2, cx0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
