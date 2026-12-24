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
public final class ybd extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final dcd d;

    public ybd(dcd dcdVar, InputStream inputStream) {
        this.d = dcdVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        yp6 yp6Var;
        String str2;
        InputStream a;
        String str3;
        yp6 yp6Var2;
        if (this.a) {
            this.a = false;
            String z2 = bm.z2(null, 2131624071);
            boolean z = l21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ho4.x("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        dcd dcdVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                yja yjaVar = dcdVar.b;
                if (yjaVar != null) {
                    yp6Var2 = (yp6) ((ArrayList) yjaVar.c).get(0);
                } else {
                    yp6Var2 = null;
                }
                if (yp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = yp6Var2.a();
                } catch (IOException e) {
                    zf4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            yja yjaVar2 = dcdVar.b;
            if (yjaVar2 != null) {
                yp6Var = (yp6) ((HashMap) yjaVar2.d).get(str);
            } else {
                yp6Var = null;
            }
            if (yp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            zp6 zp6Var = (zp6) yp6Var.a.get("content-type");
            if (zp6Var == null) {
                str2 = null;
            } else {
                str2 = zp6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = yp6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                zf4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
