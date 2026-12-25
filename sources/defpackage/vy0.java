package defpackage;

import android.view.View;
public final class vy0 implements View.OnClickListener {
    public final byte a;
    public final rz0 b;

    public vy0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                gy0 webView = rz0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                rz0Var.w();
                return;
        }
    }
}
