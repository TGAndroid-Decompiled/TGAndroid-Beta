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
public final class a implements rfc {
    public final rvb a;
    public final boolean[] b;
    public final svb c;
    public final z0d d;
    public final rfc e;

    public a(rvb rvbVar, boolean[] zArr, svb svbVar, z0d z0dVar, rfc rfcVar) {
        this.a = rvbVar;
        this.b = zArr;
        this.c = svbVar;
        this.d = z0dVar;
        this.e = rfcVar;
    }

    @Override
    public final void a(Object obj) {
        rvb rvbVar = this.a;
        boolean[] zArr = this.b;
        svb svbVar = this.c;
        z0d z0dVar = this.d;
        rfc rfcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        svb.a(rvbVar);
        if (zArr[0]) {
            return;
        }
        rvb d = svb.d(svbVar, "readHTML");
        String str = z0dVar.a;
        final hv0 hv0Var = new hv0(d, zArr, svbVar, z0dVar, rfcVar, (byte) 9);
        if (inputStream == null) {
            hv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity W = hm.W(context);
        if (W == null) {
            hv0Var.a(null);
            return;
        }
        View rootView = W.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            hv0Var.a(null);
            return;
        }
        final xt8 xt8Var = new xt8(context, (byte) 23);
        ((ViewGroup) rootView).addView(xt8Var);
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
        webView.setWebViewClient(new u0d(z0dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        xt8Var.addView(webView, dve.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                hm.c3(new pza(zArr2, webView, xt8Var, str2, hv0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
