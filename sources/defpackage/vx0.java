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
public final class vx0 extends WebViewClient {
    public boolean a = true;
    public final ux0 b = new ux0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final hy0 e;

    public vx0(hy0 hy0Var, boolean z, Context context) {
        this.e = hy0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        n31 n31Var;
        boolean z2 = this.c;
        hy0 hy0Var = this.e;
        if (!z2 && ((n31Var = hy0Var.e) == null || !TextUtils.equals(n31Var.c, str))) {
            ?? tLObject = new TLObject();
            hy0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            hy0Var.e.b = System.currentTimeMillis();
            hy0Var.e.c = my0.r(hy0Var.getUrl());
            hy0Var.e.d = zld.a(hy0Var);
            sie.c(hy0Var.e);
        }
        hy0Var.b("doUpdateVisitedHistory " + str + " " + z);
        my0 my0Var = hy0Var.U;
        if (my0Var != null) {
            my0Var.G(!hy0Var.canGoBack(), !hy0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        my0 my0Var;
        hy0 hy0Var = this.e;
        hy0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !end.a("DOCUMENT_START_SCRIPT") && (my0Var = hy0Var.U) != null) {
            boolean z2 = my0.U0;
            if (my0Var.o()) {
                hy0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            hy0Var.R = true;
            String z22 = cn.z2(null, 2131624377);
            boolean z3 = g41.a;
            hy0Var.c(z22.replace("$DEBUG$", "true"));
            hy0Var.c(cn.z2(null, 2131624378));
        } else {
            hy0Var.R = true;
            String z23 = cn.z2(null, 2131624376);
            boolean z4 = g41.a;
            hy0Var.c(z23.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        my0 my0Var;
        hy0 hy0Var = this.e;
        hy0Var.b = true;
        hy0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !end.a("DOCUMENT_START_SCRIPT") && (my0Var = hy0Var.U) != null) {
            boolean z2 = my0.U0;
            if (my0Var.o()) {
                hy0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        my0 my0Var2 = hy0Var.U;
        if (my0Var2 != null) {
            my0Var2.S(str, true);
        } else {
            hy0Var.b("onPageFinished: no container");
        }
        if (!z) {
            hy0Var.R = true;
            String z22 = cn.z2(null, 2131624377);
            boolean z3 = g41.a;
            hy0Var.c(z22.replace("$DEBUG$", "true"));
            hy0Var.c(cn.z2(null, 2131624378));
        } else {
            hy0Var.R = true;
            String z23 = cn.z2(null, 2131624376);
            boolean z4 = g41.a;
            hy0Var.c(z23.replace("$DEBUG$", "true"));
        }
        hy0Var.e();
        my0 my0Var3 = hy0Var.U;
        if (my0Var3 != null) {
            if (!hy0Var.I) {
                hy0Var.getUrl();
            }
            my0Var3.G(!hy0Var.canGoBack(), !hy0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        hy0 hy0Var = this.e;
        hy0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (hy0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            cn.r(this.b);
            String str = null;
            hy0Var.r = null;
            hy0Var.s = false;
            hy0Var.w = false;
            hy0Var.Q = false;
            hy0Var.N = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = hy0Var.getUrl();
            }
            hy0Var.n = url;
            my0 my0Var = hy0Var.U;
            hy0Var.O = null;
            my0Var.F();
            my0 my0Var2 = hy0Var.U;
            hy0Var.S = null;
            my0Var2.getClass();
            my0 my0Var3 = hy0Var.U;
            hy0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            my0Var3.B(true, str);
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
        hy0 hy0Var = this.e;
        hy0Var.b(sb2);
        if (hy0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                cn.r(this.b);
                hy0Var.r = null;
                hy0Var.s = false;
                hy0Var.w = false;
                hy0Var.Q = false;
                hy0Var.N = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = hy0Var.getUrl();
                }
                hy0Var.n = url2;
                my0 my0Var = hy0Var.U;
                hy0Var.O = null;
                my0Var.F();
                my0 my0Var2 = hy0Var.U;
                hy0Var.S = null;
                my0Var2.getClass();
                my0 my0Var3 = hy0Var.U;
                hy0Var.h = true;
                webResourceResponse.getStatusCode();
                my0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        h8c h8cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        hy0 hy0Var = this.e;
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
            hy0Var.b(sb.toString());
        } else {
            hy0Var.b("onRenderProcessGone");
        }
        try {
            if (!cn.O1(hy0Var.getContext())) {
                return true;
            }
            Context context = hy0Var.getContext();
            my0 my0Var = hy0Var.U;
            if (my0Var == null) {
                h8cVar = null;
            } else {
                h8cVar = my0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            ef efVar = alertDialog$Builder.a;
            efVar.V = xo6.M0(2131752027, null);
            efVar.X = cn.R2(xo6.M0(2131752028, null), -1, 0, new ux0(this, (byte) 2), null);
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            efVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            tk4.g(e, true);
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
        hy0 hy0Var = this.e;
        hy0Var.b(sb2);
        if (webResourceRequest != null && my0.n(webResourceRequest.getUrl())) {
            hy0Var.b("proxying ton");
            this.a = false;
            return my0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && hy0Var.f != null && this.a) {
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
                        if (!hy0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    hy0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    hy0Var.I = true;
                                    cn.g3(new ux0(this, (byte) 1));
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
                tk4.g(e, true);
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
        px0 px0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            hy0 hy0Var = this.e;
            if (startsWith) {
                if (hy0Var.f != null) {
                    px0 px0Var2 = hy0Var.U.c;
                    if (px0Var2 != null) {
                        px0Var2.j();
                    } else {
                        Runnable runnable = hy0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            hy0Var.b0 = null;
                        }
                    }
                }
                m31.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (m31.n(context, str, true)) {
                    hy0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!hy0Var.b && !hy0Var.canGoBack()) {
                        px0 px0Var3 = hy0Var.U.c;
                        if (px0Var3 != null) {
                            px0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = hy0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            hy0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            hy0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    hy0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    m31.r(hy0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (hy0Var.U != null && m31.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (pq7.v1(hy0Var.U.Q).P3 != null && pq7.v1(hy0Var.U.Q).P3.contains(parse.getScheme())) {
                        my0 my0Var = hy0Var.U;
                        if (hy0Var.f != null) {
                            px0 px0Var4 = my0Var.c;
                            if (px0Var4 != null) {
                                px0Var4.j();
                            } else {
                                Runnable runnable3 = hy0Var.b0;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    hy0Var.b0 = null;
                                }
                            }
                            my0 my0Var2 = hy0Var.f.U;
                            if (my0Var2 != null && (px0Var = my0Var2.c) != null) {
                                px0Var.b();
                            }
                        }
                        my0Var.E(parse, null, !my0Var.s0, false, false);
                    }
                    hy0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                hy0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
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
        hy0 hy0Var = this.e;
        hy0Var.b("shouldInterceptRequest " + str);
        boolean z = my0.U0;
        if (str != null && my0.n(Uri.parse(str))) {
            hy0Var.b("proxying ton");
            return my0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
