package defpackage;

import org.telegram.ui.PhotoViewer;
public final class zh8 implements ei5 {
    public final PhotoViewer a;

    public zh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        vr5 vr5Var = photoViewer.i5;
        if (vr5Var != null) {
            vr5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.K1(i);
        photoViewer.k5 = false;
    }
}
