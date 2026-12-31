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
public final class a implements yjf {
    public final tze a;
    public final boolean[] b;
    public final uze c;
    public final x6g d;
    public final yjf e;

    public a(tze tzeVar, boolean[] zArr, uze uzeVar, x6g x6gVar, yjf yjfVar) {
        this.a = tzeVar;
        this.b = zArr;
        this.c = uzeVar;
        this.d = x6gVar;
        this.e = yjfVar;
    }

    @Override
    public final void a(Object obj) {
        tze tzeVar = this.a;
        boolean[] zArr = this.b;
        uze uzeVar = this.c;
        x6g x6gVar = this.d;
        yjf yjfVar = this.e;
        InputStream inputStream = (InputStream) obj;
        uze.a(tzeVar);
        if (zArr[0]) {
            return;
        }
        tze d = uze.d(uzeVar, "readHTML");
        String str = x6gVar.a;
        final nv0 nv0Var = new nv0(d, zArr, uzeVar, x6gVar, yjfVar, (byte) 9);
        if (inputStream == null) {
            nv0Var.a(null);
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        Activity X = pm.X(context);
        if (X == null) {
            nv0Var.a(null);
            return;
        }
        View rootView = X.findViewById(16908290).getRootView();
        if (!(rootView instanceof ViewGroup)) {
            nv0Var.a(null);
            return;
        }
        final r6g r6gVar = new r6g(context, (byte) 0);
        ((ViewGroup) rootView).addView(r6gVar);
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
        webView.setWebViewClient(new s6g(x6gVar, inputStream));
        webView.setWebChromeClient(new WebChromeClient());
        r6gVar.addView(webView, g2i.c(-1.0f, -1));
        final boolean[] zArr2 = {false};
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void done(String str2) {
                pm.h3(new iza(zArr2, webView, r6gVar, str2, nv0Var));
            }
        }, "Instant");
        webView.loadUrl(str);
    }
}
