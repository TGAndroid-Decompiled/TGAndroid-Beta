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
public final class a implements cnc {
    public final b3c a;
    public final boolean[] b;
    public final c3c c;
    public final y8d d;
    public final cnc e;

    public a(b3c b3cVar, boolean[] zArr, c3c c3cVar, y8d y8dVar, cnc cncVar) {
        this.a = b3cVar;
        this.b = zArr;
        this.c = c3cVar;
        this.d = y8dVar;
        this.e = cncVar;
    }

    @Override
    public final void a(Object obj) {
        b3c b3cVar = this.a;
        boolean[] zArr = this.b;
        c3c c3cVar = this.c;
        y8d y8dVar = this.d;
        cnc cncVar = this.e;
        InputStream inputStream = (InputStream) obj;
        c3c.a(b3cVar);
        if (zArr[0]) {
            return;
        }
        b3c d = c3c.d(c3cVar, "readHTML");
        String str = y8dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, c3cVar, y8dVar, cncVar, (byte) 9);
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
        final m09 m09Var = new m09(context, (byte) 23);
        ((ViewGroup) rootView).addView(m09Var);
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
        webView.setWebViewClient(new t8d(y8dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        m09Var.addView(webView, l3f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                bm.f3(new q6b(zArr2, webView, m09Var, str2, qv0Var, (byte) 12));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
