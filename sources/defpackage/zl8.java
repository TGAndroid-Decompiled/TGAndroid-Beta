package defpackage;

import org.telegram.ui.PhotoViewer;
public final class zl8 extends op4 {
    public final nk4 e;
    public final PhotoViewer f;

    public zl8(PhotoViewer photoViewer, nk4 nk4Var) {
        super(false);
        this.f = photoViewer;
        this.e = nk4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = fj6.G(iArr[0], "Minutes", new Object[0]) + ' ' + fj6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return fj6.a0("AccDescrPlayerDuration", null, 2131754801, str, fj6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + fj6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.t3.c();
    }

    @Override
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
