package defpackage;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
public final class zid extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final fjd d;

    public zid(fjd fjdVar, InputStream inputStream) {
        this.d = fjdVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        qu6 qu6Var;
        String str2;
        InputStream a;
        String str3;
        qu6 qu6Var2;
        if (this.a) {
            this.a = false;
            String y2 = cm.y2(null, 2131624086);
            boolean z = g31.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ny6.m("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        fjd fjdVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                zpa zpaVar = fjdVar.b;
                if (zpaVar != null) {
                    qu6Var2 = (qu6) ((ArrayList) zpaVar.c).get(0);
                } else {
                    qu6Var2 = null;
                }
                if (qu6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = qu6Var2.a();
                } catch (IOException e) {
                    pj4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            zpa zpaVar2 = fjdVar.b;
            if (zpaVar2 != null) {
                qu6Var = (qu6) ((HashMap) zpaVar2.d).get(str);
            } else {
                qu6Var = null;
            }
            if (qu6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ru6 ru6Var = (ru6) qu6Var.a.get("content-type");
            if (ru6Var == null) {
                str2 = null;
            } else {
                str2 = ru6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = qu6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                pj4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
