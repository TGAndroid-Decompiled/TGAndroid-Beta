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
public final class a implements xkc {
    public final y0c a;
    public final boolean[] b;
    public final z0c c;
    public final p6d d;
    public final xkc e;

    public a(y0c y0cVar, boolean[] zArr, z0c z0cVar, p6d p6dVar, xkc xkcVar) {
        this.a = y0cVar;
        this.b = zArr;
        this.c = z0cVar;
        this.d = p6dVar;
        this.e = xkcVar;
    }

    @Override
    public final void a(Object obj) {
        y0c y0cVar = this.a;
        boolean[] zArr = this.b;
        z0c z0cVar = this.c;
        p6d p6dVar = this.d;
        xkc xkcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        z0c.a(y0cVar);
        if (zArr[0]) {
            return;
        }
        y0c d = z0c.d(z0cVar, "readHTML");
        String str = p6dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, z0cVar, p6dVar, xkcVar, (byte) 9);
        if (inputStream == null) {
            qv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = am.X(context);
        if (X == null) {
            qv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            qv0Var.a(null);
            return;
        }
        final dz8 dz8Var = new dz8(context, (byte) 23);
        ((ViewGroup) rootView).addView(dz8Var);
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
        webView.setWebViewClient(new j6d(p6dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        dz8Var.addView(webView, b1f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                am.f3(new y4b(zArr2, webView, dz8Var, str2, qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
