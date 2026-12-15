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
public final class a implements xmc {
    public final x2c a;
    public final boolean[] b;
    public final y2c c;
    public final u8d d;
    public final xmc e;

    public a(x2c x2cVar, boolean[] zArr, y2c y2cVar, u8d u8dVar, xmc xmcVar) {
        this.a = x2cVar;
        this.b = zArr;
        this.c = y2cVar;
        this.d = u8dVar;
        this.e = xmcVar;
    }

    @Override
    public final void a(Object obj) {
        x2c x2cVar = this.a;
        boolean[] zArr = this.b;
        y2c y2cVar = this.c;
        u8d u8dVar = this.d;
        xmc xmcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        y2c.a(x2cVar);
        if (zArr[0]) {
            return;
        }
        x2c d = y2c.d(y2cVar, "readHTML");
        String str = u8dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, y2cVar, u8dVar, xmcVar, (byte) 9);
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
        final j09 j09Var = new j09(context, (byte) 23);
        ((ViewGroup) rootView).addView(j09Var);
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
        webView.setWebViewClient(new o8d(u8dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        j09Var.addView(webView, h3f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                bm.f3(new n6b(zArr2, webView, j09Var, str2, qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
