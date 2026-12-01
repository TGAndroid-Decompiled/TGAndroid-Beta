package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class wh8 implements Runnable {
    public final byte a;
    public final yh8 b;

    public wh8(yh8 yh8Var, byte b) {
        this.a = b;
        this.b = yh8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yh8 yh8Var = this.b;
        switch (b) {
            case 0:
                wg8 wg8Var = yh8Var.a;
                RadialProgressView radialProgressView = wg8Var.n;
                a8 a8Var = wg8Var.r;
                radialProgressView.setVisibility(4);
                if (wg8Var.G) {
                    wg8Var.G = false;
                    wg8Var.setPlaybackSpeed(wg8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = wg8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                yh8Var.a.h.setVisibility(4);
                return;
        }
    }
}
