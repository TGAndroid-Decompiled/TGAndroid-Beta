package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zv0 extends WebViewClient {
    public boolean a = true;
    public final yv0 b = new yv0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final lw0 e;

    public zv0(lw0 lw0Var, boolean z, Context context) {
        this.e = lw0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        m11 m11Var;
        boolean z2 = this.c;
        lw0 lw0Var = this.e;
        if (!z2 && ((m11Var = lw0Var.e) == null || !TextUtils.equals(m11Var.c, str))) {
            ?? tLObject = new TLObject();
            lw0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            lw0Var.e.b = System.currentTimeMillis();
            lw0Var.e.c = pw0.r(lw0Var.getUrl());
            lw0Var.e.d = d6d.a(lw0Var);
            n2e.c(lw0Var.e);
        }
        lw0Var.b("doUpdateVisitedHistory " + str + " " + z);
        pw0 pw0Var = lw0Var.R;
        if (pw0Var != null) {
            pw0Var.G(!lw0Var.canGoBack(), !lw0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        pw0 pw0Var;
        lw0 lw0Var = this.e;
        lw0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !i7d.a("DOCUMENT_START_SCRIPT") && (pw0Var = lw0Var.R) != null) {
            boolean z2 = pw0.R0;
            if (pw0Var.o()) {
                lw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            lw0Var.O = true;
            String x2 = pl.x2(null, 2131624359);
            boolean z3 = e21.a;
            lw0Var.c(x2.replace("$DEBUG$", "true"));
            lw0Var.c(pl.x2(null, 2131624360));
        } else {
            lw0Var.O = true;
            String x22 = pl.x2(null, 2131624358);
            boolean z4 = e21.a;
            lw0Var.c(x22.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        pw0 pw0Var;
        lw0 lw0Var = this.e;
        lw0Var.b = true;
        lw0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !i7d.a("DOCUMENT_START_SCRIPT") && (pw0Var = lw0Var.R) != null) {
            boolean z2 = pw0.R0;
            if (pw0Var.o()) {
                lw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        pw0 pw0Var2 = lw0Var.R;
        if (pw0Var2 != null) {
            pw0Var2.S(str, true);
        } else {
            lw0Var.b("onPageFinished: no container");
        }
        if (!z) {
            lw0Var.O = true;
            String x2 = pl.x2(null, 2131624359);
            boolean z3 = e21.a;
            lw0Var.c(x2.replace("$DEBUG$", "true"));
            lw0Var.c(pl.x2(null, 2131624360));
        } else {
            lw0Var.O = true;
            String x22 = pl.x2(null, 2131624358);
            boolean z4 = e21.a;
            lw0Var.c(x22.replace("$DEBUG$", "true"));
        }
        lw0Var.e();
        pw0 pw0Var3 = lw0Var.R;
        if (pw0Var3 != null) {
            if (!lw0Var.F) {
                lw0Var.getUrl();
            }
            pw0Var3.G(!lw0Var.canGoBack(), !lw0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        lw0 lw0Var = this.e;
        lw0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (lw0Var.R != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            pl.r(this.b);
            String str = null;
            lw0Var.r = null;
            lw0Var.s = false;
            lw0Var.w = false;
            lw0Var.N = false;
            lw0Var.K = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = lw0Var.getUrl();
            }
            lw0Var.n = url;
            pw0 pw0Var = lw0Var.R;
            lw0Var.L = null;
            pw0Var.F();
            pw0 pw0Var2 = lw0Var.R;
            lw0Var.P = null;
            pw0Var2.getClass();
            pw0 pw0Var3 = lw0Var.R;
            lw0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            pw0Var3.B(true, str);
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Integer valueOf;
        Uri url;
        String url2;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        StringBuilder sb = new StringBuilder("onReceivedHttpError: statusCode=");
        if (webResourceResponse == null) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(webResourceResponse.getStatusCode());
        }
        sb.append(valueOf);
        sb.append(" request=");
        if (webResourceRequest == null) {
            url = null;
        } else {
            url = webResourceRequest.getUrl();
        }
        sb.append(url);
        String sb2 = sb.toString();
        lw0 lw0Var = this.e;
        lw0Var.b(sb2);
        if (lw0Var.R != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                pl.r(this.b);
                lw0Var.r = null;
                lw0Var.s = false;
                lw0Var.w = false;
                lw0Var.N = false;
                lw0Var.K = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = lw0Var.getUrl();
                }
                lw0Var.n = url2;
                pw0 pw0Var = lw0Var.R;
                lw0Var.L = null;
                pw0Var.F();
                pw0 pw0Var2 = lw0Var.R;
                lw0Var.P = null;
                pw0Var2.getClass();
                pw0 pw0Var3 = lw0Var.R;
                lw0Var.h = true;
                webResourceResponse.getStatusCode();
                pw0Var3.B(true, webResourceResponse.getReasonPhrase());
            }
        }
    }

    @Override
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String url;
        StringBuilder sb = new StringBuilder("onReceivedSslError: error=");
        sb.append(sslError);
        sb.append(" url=");
        if (sslError == null) {
            url = null;
        } else {
            url = sslError.getUrl();
        }
        sb.append(url);
        this.e.b(sb.toString());
        sslErrorHandler.cancel();
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        hvb hvbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        lw0 lw0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            if (renderProcessGoneDetail == null) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit());
            }
            sb.append(valueOf);
            sb.append(" didCrash=");
            if (renderProcessGoneDetail == null) {
                valueOf2 = null;
            } else {
                valueOf2 = Boolean.valueOf(renderProcessGoneDetail.didCrash());
            }
            sb.append(valueOf2);
            lw0Var.b(sb.toString());
        } else {
            lw0Var.b("onRenderProcessGone");
        }
        try {
            if (!pl.M1(lw0Var.getContext())) {
                return true;
            }
            Context context = lw0Var.getContext();
            pw0 pw0Var = lw0Var.R;
            if (pw0Var == null) {
                hvbVar = null;
            } else {
                hvbVar = pw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = ag6.M0(2131752061, null);
            qdVar.U = pl.P2(ag6.M0(2131752062, null), -1, 0, new yv0(this, (byte) 2), null);
            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
            qdVar.setOnDismissListener(new o1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ef4.g(e, true);
            return false;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        HttpURLConnection httpURLConnection;
        StringBuilder sb = new StringBuilder("shouldInterceptRequest ");
        HttpURLConnection httpURLConnection2 = null;
        if (webResourceRequest == null) {
            url = null;
        } else {
            url = webResourceRequest.getUrl();
        }
        sb.append(url);
        String sb2 = sb.toString();
        lw0 lw0Var = this.e;
        lw0Var.b(sb2);
        if (webResourceRequest != null && pw0.n(webResourceRequest.getUrl())) {
            lw0Var.b("proxying ton");
            this.a = false;
            return pw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && lw0Var.f != null && this.a) {
            try {
                httpURLConnection = (HttpURLConnection) new URL(webResourceRequest.getUrl().toString()).openConnection();
            } catch (Exception e) {
                e = e;
            }
            try {
                httpURLConnection.setRequestMethod(webResourceRequest.getMethod());
                if (webResourceRequest.getRequestHeaders() != null) {
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.connect();
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                    String key = entry2.getKey();
                    if (key != null) {
                        hashMap.put(key, TextUtils.join(", ", entry2.getValue()));
                        if (!lw0Var.F && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    lw0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    lw0Var.F = true;
                                    pl.e3(new yv0(this, (byte) 1));
                                    break;
                                }
                            }
                        }
                    }
                }
                String contentType = httpURLConnection.getContentType();
                String contentEncoding = httpURLConnection.getContentEncoding();
                if (contentType.indexOf("; ") >= 0) {
                    String[] split = contentType.split("; ");
                    if (!TextUtils.isEmpty(split[0])) {
                        contentType = split[0];
                    }
                    for (int i = 1; i < split.length; i++) {
                        if (split[i].startsWith("charset=")) {
                            contentEncoding = split[i].substring(8);
                        }
                    }
                }
                this.a = false;
                return new WebResourceResponse(contentType, contentEncoding, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), hashMap, httpURLConnection.getInputStream());
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
                ef4.g(e, true);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                this.a = false;
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
        this.a = false;
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        tv0 tv0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            lw0 lw0Var = this.e;
            if (startsWith) {
                if (lw0Var.f != null) {
                    tv0 tv0Var2 = lw0Var.R.c;
                    if (tv0Var2 != null) {
                        tv0Var2.j();
                    } else {
                        Runnable runnable = lw0Var.V;
                        if (runnable != null) {
                            runnable.run();
                            lw0Var.V = null;
                        }
                    }
                }
                l11.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (l11.n(context, str, true)) {
                    lw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!lw0Var.b && !lw0Var.canGoBack()) {
                        tv0 tv0Var3 = lw0Var.R.c;
                        if (tv0Var3 != null) {
                            tv0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = lw0Var.V;
                        if (runnable2 != null) {
                            runnable2.run();
                            lw0Var.V = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            lw0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    lw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    l11.r(lw0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (lw0Var.R != null && l11.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (kh7.s1(lw0Var.R.N).M3 != null && kh7.s1(lw0Var.R.N).M3.contains(parse.getScheme())) {
                        pw0 pw0Var = lw0Var.R;
                        if (lw0Var.f != null) {
                            tv0 tv0Var4 = pw0Var.c;
                            if (tv0Var4 != null) {
                                tv0Var4.j();
                            } else {
                                Runnable runnable3 = lw0Var.V;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    lw0Var.V = null;
                                }
                            }
                            pw0 pw0Var2 = lw0Var.f.R;
                            if (pw0Var2 != null && (tv0Var = pw0Var2.c) != null) {
                                tv0Var.b();
                            }
                        }
                        pw0Var.E(parse, null, !pw0Var.p0, false, false);
                    }
                    lw0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                lw0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
        }
        return false;
    }

    @Override
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.e.b("onReceivedError: " + i + " " + str + " url=" + str2);
        super.onReceivedError(webView, i, str, str2);
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        lw0 lw0Var = this.e;
        lw0Var.b("shouldInterceptRequest " + str);
        boolean z = pw0.R0;
        if (str != null && pw0.n(Uri.parse(str))) {
            lw0Var.b("proxying ton");
            return pw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
