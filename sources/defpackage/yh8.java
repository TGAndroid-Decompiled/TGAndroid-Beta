package defpackage;

import org.telegram.ui.PhotoViewer;
public final class yh8 implements Runnable {
    public final PhotoViewer a;

    public yh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void run() {
        PhotoViewer photoViewer = this.a;
        k97 k97Var = photoViewer.S4;
        if (k97Var == null) {
            return;
        }
        df4.H(k97Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
