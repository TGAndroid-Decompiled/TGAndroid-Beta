package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yw0 extends WebViewClient {
    public final WebView a;
    public final zw0 b;

    public yw0(zw0 zw0Var, WebView webView) {
        this.b = zw0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        wie wieVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        cx0 cx0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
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
            cx0Var.b(sb.toString());
        } else {
            cx0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!nm.O1(cx0Var.getContext())) {
                return true;
            }
            Context context = cx0Var.getContext();
            hx0 hx0Var = cx0Var.U;
            if (hx0Var == null) {
                wieVar = null;
            } else {
                wieVar = hx0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = ki6.M0(2131752027, null);
            zeVar.X = nm.S2(ki6.M0(2131752028, null), -1, 0, new nt0(this, (byte) 5), null);
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            zeVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            tg4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        hx0 hx0Var = this.b.e.U;
        if (hx0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = hx0.U0;
            hx0Var.E(parse, null, !hx0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
