package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class ys8 implements Runnable {
    public final byte a;
    public final at8 b;

    public ys8(at8 at8Var, byte b) {
        this.a = b;
        this.b = at8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        at8 at8Var = this.b;
        switch (b) {
            case 0:
                yr8 yr8Var = at8Var.a;
                RadialProgressView radialProgressView = yr8Var.n;
                c8 c8Var = yr8Var.r;
                radialProgressView.setVisibility(4);
                if (yr8Var.J) {
                    yr8Var.J = false;
                    yr8Var.setPlaybackSpeed(yr8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = yr8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                at8Var.a.h.setVisibility(4);
                return;
        }
    }
}
