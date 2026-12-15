package defpackage;

import org.telegram.ui.PhotoViewer;
public final class zj8 implements ek5 {
    public final PhotoViewer a;

    public zj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        vt5 vt5Var = photoViewer.i5;
        if (vt5Var != null) {
            vt5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
