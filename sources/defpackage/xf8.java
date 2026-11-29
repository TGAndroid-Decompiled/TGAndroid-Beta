package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class xf8 implements Runnable {
    public final byte a;
    public final zf8 b;

    public xf8(zf8 zf8Var, byte b) {
        this.a = b;
        this.b = zf8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zf8 zf8Var = this.b;
        switch (b) {
            case 0:
                xe8 xe8Var = zf8Var.a;
                RadialProgressView radialProgressView = xe8Var.n;
                a8 a8Var = xe8Var.r;
                radialProgressView.setVisibility(4);
                if (xe8Var.G) {
                    xe8Var.G = false;
                    xe8Var.setPlaybackSpeed(xe8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = xe8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                zf8Var.a.h.setVisibility(4);
                return;
        }
    }
}
