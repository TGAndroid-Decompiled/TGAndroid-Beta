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
public final class a implements pic {
    public final myb a;
    public final boolean[] b;
    public final nyb c;
    public final i4d d;
    public final pic e;

    public a(myb mybVar, boolean[] zArr, nyb nybVar, i4d i4dVar, pic picVar) {
        this.a = mybVar;
        this.b = zArr;
        this.c = nybVar;
        this.d = i4dVar;
        this.e = picVar;
    }

    @Override
    public final void a(Object obj) {
        myb mybVar = this.a;
        boolean[] zArr = this.b;
        nyb nybVar = this.c;
        i4d i4dVar = this.d;
        pic picVar = this.e;
        InputStream inputStream = (InputStream) obj;
        nyb.a(mybVar);
        if (zArr[0]) {
            return;
        }
        myb d = nyb.d(nybVar, "readHTML");
        String str = i4dVar.a;
        final fv0 fv0Var = new fv0(d, zArr, nybVar, i4dVar, picVar, (byte) 9);
        if (inputStream == null) {
            fv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = ol.X(context);
        if (X == null) {
            fv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            fv0Var.a(null);
            return;
        }
        final rw8 rw8Var = new rw8(context, (byte) 23);
        ((ViewGroup) rootView).addView(rw8Var);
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
        webView.setWebViewClient(new d4d(i4dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        rw8Var.addView(webView, sye.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                ol.d3(new l2b(zArr2, webView, rw8Var, str2, fv0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
