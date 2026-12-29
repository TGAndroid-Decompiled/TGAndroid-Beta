package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zw0 extends WebViewClient {
    public final WebView a;
    public final ax0 b;

    public zw0(ax0 ax0Var, WebView webView) {
        this.b = ax0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        ule uleVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        dx0 dx0Var = this.b.e;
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
            dx0Var.b(sb.toString());
        } else {
            dx0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!nm.O1(dx0Var.getContext())) {
                return true;
            }
            Context context = dx0Var.getContext();
            hx0 hx0Var = dx0Var.U;
            if (hx0Var == null) {
                uleVar = null;
            } else {
                uleVar = hx0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = fj6.M0(2131752027, null);
            zeVar.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new nt0(this, (byte) 5), null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            zeVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ug4.g(e, true);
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
