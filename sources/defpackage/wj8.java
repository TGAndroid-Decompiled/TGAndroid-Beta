package defpackage;

import org.telegram.ui.PhotoViewer;
public final class wj8 implements ck5 {
    public final PhotoViewer a;

    public wj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        tt5 tt5Var = photoViewer.i5;
        if (tt5Var != null) {
            tt5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
