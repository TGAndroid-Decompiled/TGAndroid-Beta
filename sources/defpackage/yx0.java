package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yx0 extends WebViewClient {
    public final WebView a;
    public final zx0 b;

    public yx0(zx0 zx0Var, WebView webView) {
        this.b = zx0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        krd krdVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        cy0 cy0Var = this.b.e;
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
            cy0Var.b(sb.toString());
        } else {
            cy0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!an.O1(cy0Var.getContext())) {
                return true;
            }
            Context context = cy0Var.getContext();
            hy0 hy0Var = cy0Var.U;
            if (hy0Var == null) {
                krdVar = null;
            } else {
                krdVar = hy0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = qo6.M0(2131752027, null);
            dfVar.X = an.S2(qo6.M0(2131752028, null), -1, 0, new lu0(this, (byte) 5), null);
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            dfVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            mk4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        hy0 hy0Var = this.b.e.U;
        if (hy0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = hy0.U0;
            hy0Var.E(parse, null, !hy0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
