package defpackage;

import org.telegram.ui.PhotoViewer;
public final class zj8 implements Runnable {
    public final PhotoViewer a;

    public zj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        bb7 bb7Var = photoViewer.S4;
        if (bb7Var == null) {
            return;
        }
        xf4.H(bb7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
