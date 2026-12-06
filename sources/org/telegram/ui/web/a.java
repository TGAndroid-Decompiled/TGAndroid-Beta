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
public final class a implements mkc {
    public final j0c a;
    public final boolean[] b;
    public final k0c c;
    public final f6d d;
    public final mkc e;

    public a(j0c j0cVar, boolean[] zArr, k0c k0cVar, f6d f6dVar, mkc mkcVar) {
        this.a = j0cVar;
        this.b = zArr;
        this.c = k0cVar;
        this.d = f6dVar;
        this.e = mkcVar;
    }

    @Override
    public final void a(Object obj) {
        j0c j0cVar = this.a;
        boolean[] zArr = this.b;
        k0c k0cVar = this.c;
        f6d f6dVar = this.d;
        mkc mkcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        k0c.a(j0cVar);
        if (zArr[0]) {
            return;
        }
        j0c d = k0c.d(k0cVar, "readHTML");
        String str = f6dVar.a;
        final lv0 lv0Var = new lv0(d, zArr, k0cVar, f6dVar, mkcVar, (byte) 9);
        if (inputStream == null) {
            lv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = ul.X(context);
        if (X == null) {
            lv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            lv0Var.a(null);
            return;
        }
        final gy8 gy8Var = new gy8(context, (byte) 23);
        ((ViewGroup) rootView).addView(gy8Var);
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
        webView.setWebViewClient(new a6d(f6dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        gy8Var.addView(webView, n0f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                ul.e3(new h4b(zArr2, webView, gy8Var, str2, lv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
