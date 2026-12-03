package defpackage;

import android.view.View;
public final class zw0 implements View.OnClickListener {
    public final byte a;
    public final vx0 b;

    public zw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                lw0 webView = vx0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                vx0Var.w();
                return;
        }
    }
}
