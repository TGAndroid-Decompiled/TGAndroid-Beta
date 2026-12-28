package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class wl8 implements Runnable {
    public final byte a;
    public final yl8 b;

    public wl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                xk8 xk8Var = yl8Var.a;
                RadialProgressView radialProgressView = xk8Var.n;
                a8 a8Var = xk8Var.r;
                radialProgressView.setVisibility(4);
                if (xk8Var.J) {
                    xk8Var.J = false;
                    xk8Var.setPlaybackSpeed(xk8Var.I);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = xk8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    return;
                }
                return;
            default:
                yl8Var.a.h.setVisibility(4);
                return;
        }
    }
}
