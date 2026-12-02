package defpackage;

import android.view.View;
public final class yw0 implements View.OnClickListener {
    public final byte a;
    public final ux0 b;

    public yw0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                kw0 webView = ux0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                ux0Var.w();
                return;
        }
    }
}
