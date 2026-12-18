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
public final class a implements yvc {
    public final kbc a;
    public final boolean[] b;
    public final lbc c;
    public final fjd d;
    public final yvc e;

    public a(kbc kbcVar, boolean[] zArr, lbc lbcVar, fjd fjdVar, yvc yvcVar) {
        this.a = kbcVar;
        this.b = zArr;
        this.c = lbcVar;
        this.d = fjdVar;
        this.e = yvcVar;
    }

    @Override
    public final void a(Object obj) {
        kbc kbcVar = this.a;
        boolean[] zArr = this.b;
        lbc lbcVar = this.c;
        fjd fjdVar = this.d;
        yvc yvcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        lbc.a(kbcVar);
        if (zArr[0]) {
            return;
        }
        kbc d = lbc.d(lbcVar, "readHTML");
        String str = fjdVar.a;
        final ew0 ew0Var = new ew0(d, zArr, lbcVar, fjdVar, yvcVar, (byte) 9);
        if (inputStream == null) {
            ew0Var.a(null);
            return;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = cm.X(context);
        if (X == null) {
            ew0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            ew0Var.a(null);
            return;
        }
        final d79 d79Var = new d79(context, (byte) 23);
        ((ViewGroup) rootView).addView(d79Var);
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
        webView.setWebViewClient(new zid(fjdVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        d79Var.addView(webView, zdf.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                cm.f3(new keb(zArr2, webView, d79Var, str2, ew0Var, (byte) 13));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
