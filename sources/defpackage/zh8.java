package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class zh8 implements Runnable {
    public final byte a;
    public final bi8 b;

    public zh8(bi8 bi8Var, byte b) {
        this.a = b;
        this.b = bi8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bi8 bi8Var = this.b;
        switch (b) {
            case 0:
                zg8 zg8Var = bi8Var.a;
                RadialProgressView radialProgressView = zg8Var.n;
                a8 a8Var = zg8Var.r;
                radialProgressView.setVisibility(4);
                if (zg8Var.G) {
                    zg8Var.G = false;
                    zg8Var.setPlaybackSpeed(zg8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = zg8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                bi8Var.a.h.setVisibility(4);
                return;
        }
    }
}
