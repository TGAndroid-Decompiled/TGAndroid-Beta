package defpackage;

import android.view.View;
public final class wy0 implements View.OnClickListener {
    public final byte a;
    public final sz0 b;

    public wy0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                hy0 webView = sz0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                sz0Var.w();
                return;
        }
    }
}
