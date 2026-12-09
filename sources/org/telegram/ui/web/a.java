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
public final class a implements glc {
    public final d1c a;
    public final boolean[] b;
    public final e1c c;
    public final z6d d;
    public final glc e;

    public a(d1c d1cVar, boolean[] zArr, e1c e1cVar, z6d z6dVar, glc glcVar) {
        this.a = d1cVar;
        this.b = zArr;
        this.c = e1cVar;
        this.d = z6dVar;
        this.e = glcVar;
    }

    @Override
    public final void a(Object obj) {
        d1c d1cVar = this.a;
        boolean[] zArr = this.b;
        e1c e1cVar = this.c;
        z6d z6dVar = this.d;
        glc glcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        e1c.a(d1cVar);
        if (zArr[0]) {
            return;
        }
        d1c d = e1c.d(e1cVar, "readHTML");
        String str = z6dVar.a;
        final qv0 qv0Var = new qv0(d, zArr, e1cVar, z6dVar, glcVar, (byte) 9);
        if (inputStream == null) {
            qv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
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
        final mz8 mz8Var = new mz8(context, (byte) 23);
        ((ViewGroup) rootView).addView(mz8Var);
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
        webView.setWebViewClient(new t6d(z6dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        mz8Var.addView(webView, k1f.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                bm.f3(new q4b(zArr2, webView, mz8Var, str2, qv0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
