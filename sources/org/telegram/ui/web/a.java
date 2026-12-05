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
public final class a implements fkc {
    public final c0c a;
    public final boolean[] b;
    public final d0c c;
    public final y5d d;
    public final fkc e;

    public a(c0c c0cVar, boolean[] zArr, d0c d0cVar, y5d y5dVar, fkc fkcVar) {
        this.a = c0cVar;
        this.b = zArr;
        this.c = d0cVar;
        this.d = y5dVar;
        this.e = fkcVar;
    }

    @Override
    public final void a(Object obj) {
        c0c c0cVar = this.a;
        boolean[] zArr = this.b;
        d0c d0cVar = this.c;
        y5d y5dVar = this.d;
        fkc fkcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        d0c.a(c0cVar);
        if (zArr[0]) {
            return;
        }
        c0c d = d0c.d(d0cVar, "readHTML");
        String str = y5dVar.a;
        final gv0 gv0Var = new gv0(d, zArr, d0cVar, y5dVar, fkcVar, (byte) 9);
        if (inputStream == null) {
            gv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = pl.X(context);
        if (X == null) {
            gv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            gv0Var.a(null);
            return;
        }
        final yx8 yx8Var = new yx8(context, (byte) 23);
        ((ViewGroup) rootView).addView(yx8Var);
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
        webView.setWebViewClient(new t5d(y5dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        yx8Var.addView(webView, j0f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                pl.e3(new y3b(zArr2, webView, yx8Var, str2, gv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
