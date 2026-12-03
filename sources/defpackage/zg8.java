package defpackage;

import org.telegram.ui.PhotoViewer;
public final class zg8 extends nn4 {
    public final bo4 e;
    public final PhotoViewer f;

    public zg8(PhotoViewer photoViewer, bo4 bo4Var) {
        super(false);
        this.f = photoViewer;
        this.e = bo4Var;
    }

    @Override
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = of6.G(iArr[0], "Minutes", new Object[0]) + ' ' + of6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return of6.a0("AccDescrPlayerDuration", null, 2131754801, str, of6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + of6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override
    public final float k() {
        return this.f.q3.c();
    }

    @Override
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
