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
public final class a implements kyc {
    public final pdc a;
    public final boolean[] b;
    public final qdc c;
    public final sld d;
    public final kyc e;

    public a(pdc pdcVar, boolean[] zArr, qdc qdcVar, sld sldVar, kyc kycVar) {
        this.a = pdcVar;
        this.b = zArr;
        this.c = qdcVar;
        this.d = sldVar;
        this.e = kycVar;
    }

    @Override
    public final void a(Object obj) {
        pdc pdcVar = this.a;
        boolean[] zArr = this.b;
        qdc qdcVar = this.c;
        sld sldVar = this.d;
        kyc kycVar = this.e;
        InputStream inputStream = (InputStream) obj;
        qdc.a(pdcVar);
        if (zArr[0]) {
            return;
        }
        pdc d = qdc.d(qdcVar, "readHTML");
        String str = sldVar.a;
        final dx0 dx0Var = new dx0(d, zArr, qdcVar, sldVar, kycVar, (byte) 9);
        if (inputStream == null) {
            dx0Var.a(null);
            return;
        }
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = cn.X(context);
        if (X == null) {
            dx0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            dx0Var.a(null);
            return;
        }
        final p89 p89Var = new p89(context, (byte) 23);
        ((ViewGroup) rootView).addView(p89Var);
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
        webView.setWebViewClient(new nld(sldVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        p89Var.addView(webView, mgf.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                cn.g3(new vfb(zArr2, webView, p89Var, str2, dx0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
