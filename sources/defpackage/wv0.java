package defpackage;

import android.webkit.WebView;
public final class wv0 implements WebView.FindListener {
    public final yv0 a;

    public wv0(yv0 yv0Var) {
        this.a = yv0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        yv0 yv0Var = this.a;
        yv0Var.H = i;
        yv0Var.I = i2;
        Runnable runnable = yv0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
