package defpackage;

import android.view.View;
public final class xx0 implements View.OnClickListener {
    public final byte a;
    public final ty0 b;

    public xx0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                ix0 webView = ty0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                ty0Var.w();
                return;
        }
    }
}
