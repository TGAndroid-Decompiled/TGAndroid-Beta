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
public final class ww0 extends WebViewClient {
    public boolean a = true;
    public final vw0 b = new vw0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final ix0 e;

    public ww0(ix0 ix0Var, boolean z, Context context) {
        this.e = ix0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        n21 n21Var;
        boolean z2 = this.c;
        ix0 ix0Var = this.e;
        if (!z2 && ((n21Var = ix0Var.e) == null || !TextUtils.equals(n21Var.c, str))) {
            ?? tLObject = new TLObject();
            ix0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            ix0Var.e.b = System.currentTimeMillis();
            ix0Var.e.c = nx0.r(ix0Var.getUrl());
            ix0Var.e.d = kjd.a(ix0Var);
            cge.c(ix0Var.e);
        }
        ix0Var.b("doUpdateVisitedHistory " + str + " " + z);
        nx0 nx0Var = ix0Var.U;
        if (nx0Var != null) {
            nx0Var.G(!ix0Var.canGoBack(), !ix0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        nx0 nx0Var;
        ix0 ix0Var = this.e;
        ix0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !pkd.a("DOCUMENT_START_SCRIPT") && (nx0Var = ix0Var.U) != null) {
            boolean z2 = nx0.U0;
            if (nx0Var.o()) {
                ix0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            ix0Var.R = true;
            String y2 = cm.y2(null, 2131624376);
            boolean z3 = g31.a;
            ix0Var.c(y2.replace("$DEBUG$", "true"));
            ix0Var.c(cm.y2(null, 2131624377));
        } else {
            ix0Var.R = true;
            String y22 = cm.y2(null, 2131624375);
            boolean z4 = g31.a;
            ix0Var.c(y22.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        nx0 nx0Var;
        ix0 ix0Var = this.e;
        ix0Var.b = true;
        ix0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !pkd.a("DOCUMENT_START_SCRIPT") && (nx0Var = ix0Var.U) != null) {
            boolean z2 = nx0.U0;
            if (nx0Var.o()) {
                ix0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        nx0 nx0Var2 = ix0Var.U;
        if (nx0Var2 != null) {
            nx0Var2.S(str, true);
        } else {
            ix0Var.b("onPageFinished: no container");
        }
        if (!z) {
            ix0Var.R = true;
            String y2 = cm.y2(null, 2131624376);
            boolean z3 = g31.a;
            ix0Var.c(y2.replace("$DEBUG$", "true"));
            ix0Var.c(cm.y2(null, 2131624377));
        } else {
            ix0Var.R = true;
            String y22 = cm.y2(null, 2131624375);
            boolean z4 = g31.a;
            ix0Var.c(y22.replace("$DEBUG$", "true"));
        }
        ix0Var.e();
        nx0 nx0Var3 = ix0Var.U;
        if (nx0Var3 != null) {
            if (!ix0Var.I) {
                ix0Var.getUrl();
            }
            nx0Var3.G(!ix0Var.canGoBack(), !ix0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        ix0 ix0Var = this.e;
        ix0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (ix0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            cm.r(this.b);
            String str = null;
            ix0Var.r = null;
            ix0Var.s = false;
            ix0Var.w = false;
            ix0Var.Q = false;
            ix0Var.N = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = ix0Var.getUrl();
            }
            ix0Var.n = url;
            nx0 nx0Var = ix0Var.U;
            ix0Var.O = null;
            nx0Var.F();
            nx0 nx0Var2 = ix0Var.U;
            ix0Var.S = null;
            nx0Var2.getClass();
            nx0 nx0Var3 = ix0Var.U;
            ix0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            nx0Var3.B(true, str);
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
        ix0 ix0Var = this.e;
        ix0Var.b(sb2);
        if (ix0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                cm.r(this.b);
                ix0Var.r = null;
                ix0Var.s = false;
                ix0Var.w = false;
                ix0Var.Q = false;
                ix0Var.N = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = ix0Var.getUrl();
                }
                ix0Var.n = url2;
                nx0 nx0Var = ix0Var.U;
                ix0Var.O = null;
                nx0Var.F();
                nx0 nx0Var2 = ix0Var.U;
                ix0Var.S = null;
                nx0Var2.getClass();
                nx0 nx0Var3 = ix0Var.U;
                ix0Var.h = true;
                webResourceResponse.getStatusCode();
                nx0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        f6c f6cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        ix0 ix0Var = this.e;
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
            ix0Var.b(sb.toString());
        } else {
            ix0Var.b("onRenderProcessGone");
        }
        try {
            if (!cm.N1(ix0Var.getContext())) {
                return true;
            }
            Context context = ix0Var.getContext();
            nx0 nx0Var = ix0Var.U;
            if (nx0Var == null) {
                f6cVar = null;
            } else {
                f6cVar = nx0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = on6.M0(2131752063, null);
            eeVar.X = cm.Q2(on6.M0(2131752064, null), -1, 0, new vw0(this, (byte) 2), null);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            eeVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            pj4.g(e, true);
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
        ix0 ix0Var = this.e;
        ix0Var.b(sb2);
        if (webResourceRequest != null && nx0.n(webResourceRequest.getUrl())) {
            ix0Var.b("proxying ton");
            this.a = false;
            return nx0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && ix0Var.f != null && this.a) {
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
                        if (!ix0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    ix0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    ix0Var.I = true;
                                    cm.f3(new vw0(this, (byte) 1));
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
                pj4.g(e, true);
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
        qw0 qw0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            ix0 ix0Var = this.e;
            if (startsWith) {
                if (ix0Var.f != null) {
                    qw0 qw0Var2 = ix0Var.U.c;
                    if (qw0Var2 != null) {
                        qw0Var2.j();
                    } else {
                        Runnable runnable = ix0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            ix0Var.b0 = null;
                        }
                    }
                }
                l21.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (l21.n(context, str, true)) {
                    ix0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!ix0Var.b && !ix0Var.canGoBack()) {
                        qw0 qw0Var3 = ix0Var.U.c;
                        if (qw0Var3 != null) {
                            qw0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = ix0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            ix0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            ix0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    ix0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    l21.r(ix0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (ix0Var.U != null && l21.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (ep7.s1(ix0Var.U.Q).P3 != null && ep7.s1(ix0Var.U.Q).P3.contains(parse.getScheme())) {
                        nx0 nx0Var = ix0Var.U;
                        if (ix0Var.f != null) {
                            qw0 qw0Var4 = nx0Var.c;
                            if (qw0Var4 != null) {
                                qw0Var4.j();
                            } else {
                                Runnable runnable3 = ix0Var.b0;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    ix0Var.b0 = null;
                                }
                            }
                            nx0 nx0Var2 = ix0Var.f.U;
                            if (nx0Var2 != null && (qw0Var = nx0Var2.c) != null) {
                                qw0Var.b();
                            }
                        }
                        nx0Var.E(parse, null, !nx0Var.s0, false, false);
                    }
                    ix0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                ix0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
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
        ix0 ix0Var = this.e;
        ix0Var.b("shouldInterceptRequest " + str);
        boolean z = nx0.U0;
        if (str != null && nx0.n(Uri.parse(str))) {
            ix0Var.b("proxying ton");
            return nx0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
