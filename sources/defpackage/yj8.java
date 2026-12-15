package defpackage;

import org.telegram.ui.PhotoViewer;
public final class yj8 implements Runnable {
    public final PhotoViewer a;

    public yj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        ab7 ab7Var = photoViewer.S4;
        if (ab7Var == null) {
            return;
        }
        wf4.H(ab7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
