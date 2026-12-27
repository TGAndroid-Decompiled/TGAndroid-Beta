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
public final class a implements qhe {
    public final twd a;
    public final boolean[] b;
    public final uwd c;
    public final z4f d;
    public final qhe e;

    public a(twd twdVar, boolean[] zArr, uwd uwdVar, z4f z4fVar, qhe qheVar) {
        this.a = twdVar;
        this.b = zArr;
        this.c = uwdVar;
        this.d = z4fVar;
        this.e = qheVar;
    }

    @Override
    public final void a(Object obj) {
        twd twdVar = this.a;
        boolean[] zArr = this.b;
        uwd uwdVar = this.c;
        z4f z4fVar = this.d;
        qhe qheVar = this.e;
        InputStream inputStream = (InputStream) obj;
        uwd.a(twdVar);
        if (zArr[0]) {
            return;
        }
        twd d = uwd.d(uwdVar, "readHTML");
        String str = z4fVar.a;
        final yw0 yw0Var = new yw0(d, zArr, uwdVar, z4fVar, qheVar, (byte) 9);
        if (inputStream == null) {
            yw0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = an.X(context);
        if (X == null) {
            yw0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            yw0Var.a(null);
            return;
        }
        final k79 k79Var = new k79(context, (byte) 24);
        ((ViewGroup) rootView).addView(k79Var);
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
        webView.setWebViewClient(new u4f(z4fVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        k79Var.addView(webView, tzg.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                an.h3(new pfb(zArr2, webView, k79Var, str2, yw0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
