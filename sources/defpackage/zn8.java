package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class zn8 implements Runnable {
    public final byte a;
    public final bo8 b;

    public zn8(bo8 bo8Var, byte b) {
        this.a = b;
        this.b = bo8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bo8 bo8Var = this.b;
        switch (b) {
            case 0:
                ym8 ym8Var = bo8Var.a;
                RadialProgressView radialProgressView = ym8Var.n;
                c8 c8Var = ym8Var.r;
                radialProgressView.setVisibility(4);
                if (ym8Var.G) {
                    ym8Var.G = false;
                    ym8Var.setPlaybackSpeed(ym8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ym8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    return;
                }
                return;
            default:
                bo8Var.a.h.setVisibility(4);
                return;
        }
    }
}
