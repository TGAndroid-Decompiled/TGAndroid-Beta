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
public final class a implements zmc {
    public final z2c a;
    public final boolean[] b;
    public final a3c c;
    public final w8d d;
    public final zmc e;

    public a(z2c z2cVar, boolean[] zArr, a3c a3cVar, w8d w8dVar, zmc zmcVar) {
        this.a = z2cVar;
        this.b = zArr;
        this.c = a3cVar;
        this.d = w8dVar;
        this.e = zmcVar;
    }

    @Override
    public final void a(Object obj) {
        z2c z2cVar = this.a;
        boolean[] zArr = this.b;
        a3c a3cVar = this.c;
        w8d w8dVar = this.d;
        zmc zmcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        a3c.a(z2cVar);
        if (zArr[0]) {
            return;
        }
        z2c d = a3c.d(a3cVar, "readHTML");
        String str = w8dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, a3cVar, w8dVar, zmcVar, (byte) 9);
        if (inputStream == null) {
            qv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = bm.X(context);
        if (X == null) {
            qv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            qv0Var.a(null);
            return;
        }
        final k09 k09Var = new k09(context, (byte) 23);
        ((ViewGroup) rootView).addView(k09Var);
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
        webView.setWebViewClient(new r8d(w8dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        k09Var.addView(webView, j3f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                bm.f3(new o6b(zArr2, webView, k09Var, str2, qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
