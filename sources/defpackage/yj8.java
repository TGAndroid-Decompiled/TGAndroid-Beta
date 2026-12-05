package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class yj8 implements Runnable {
    public final byte a;
    public final ak8 b;

    public yj8(ak8 ak8Var, byte b) {
        this.a = b;
        this.b = ak8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ak8 ak8Var = this.b;
        switch (b) {
            case 0:
                xi8 xi8Var = ak8Var.a;
                RadialProgressView radialProgressView = xi8Var.n;
                b8 b8Var = xi8Var.r;
                radialProgressView.setVisibility(4);
                if (xi8Var.G) {
                    xi8Var.G = false;
                    xi8Var.setPlaybackSpeed(xi8Var.F);
                }
                b8Var.setEnabled(true);
                b8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = xi8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    return;
                }
                return;
            default:
                ak8Var.a.h.setVisibility(4);
                return;
        }
    }
}
