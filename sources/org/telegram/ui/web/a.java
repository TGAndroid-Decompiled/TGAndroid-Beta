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
public final class a implements phc {
    public final pxb a;
    public final boolean[] b;
    public final qxb c;
    public final g3d d;
    public final phc e;

    public a(pxb pxbVar, boolean[] zArr, qxb qxbVar, g3d g3dVar, phc phcVar) {
        this.a = pxbVar;
        this.b = zArr;
        this.c = qxbVar;
        this.d = g3dVar;
        this.e = phcVar;
    }

    @Override
    public final void a(Object obj) {
        pxb pxbVar = this.a;
        boolean[] zArr = this.b;
        qxb qxbVar = this.c;
        g3d g3dVar = this.d;
        phc phcVar = this.e;
        InputStream inputStream = (InputStream) obj;
        qxb.a(pxbVar);
        if (zArr[0]) {
            return;
        }
        pxb d = qxb.d(qxbVar, "readHTML");
        String str = g3dVar.a;
        final tu0 tu0Var = new tu0(d, zArr, qxbVar, g3dVar, phcVar, (byte) 9);
        if (inputStream == null) {
            tu0Var.a(null);
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = gl.X(context);
        if (X == null) {
            tu0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            tu0Var.a(null);
            return;
        }
        final xv8 xv8Var = new xv8(context, (byte) 23);
        ((ViewGroup) rootView).addView(xv8Var);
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
        webView.setWebViewClient(new b3d(g3dVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        xv8Var.addView(webView, rxe.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                gl.d3(new p1b(zArr2, webView, xv8Var, str2, tu0Var, (byte) 11));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
