package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class yr8 extends a1d {
    public final byte v0;
    public final r28 w0;

    public yr8(r28 r28Var, byte b) {
        this.v0 = b;
        this.w0 = r28Var;
    }

    @Override
    public final void f0() {
        byte b = this.v0;
        r28 r28Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) r28Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.Y8) {
                    hq.F(S());
                    hq.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) r28Var).Y.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.v0;
        r28 r28Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) r28Var;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r1(true);
                if (!photoViewer.Y8) {
                    hq.F(S());
                    hq.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) r28Var).Y.a(true, true);
                return;
        }
    }

    @Override
    public final void o0(long j) {
        switch (this.v0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                if (photoViewer.v1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.Y8) {
                    hq.F(j);
                    return;
                }
                return;
            default:
                super.o0(j);
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        ov8 j;
        switch (this.v0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                boolean z = true;
                photoViewer.V = true;
                if (photoViewer.H2) {
                    photoViewer.i0.invalidate();
                }
                photoViewer.O2();
                if (!hq.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.Y8) {
                    hq.F(S());
                    yd4 yd4Var = this.d;
                    float f = 1.0f;
                    if (yd4Var != null && (j = yd4Var.j()) != null) {
                        f = j.a;
                    }
                    hq.B(f);
                    return;
                }
                return;
            default:
                super.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final void t0(boolean z) {
        switch (this.v0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.w0).Y.a(z, true);
                return;
            default:
                super.t0(z);
                return;
        }
    }

    @Override
    public final void u0(float f) {
        switch (this.v0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.w0).Y8) {
                    hq.B(f);
                    return;
                }
                return;
            default:
                super.u0(f);
                return;
        }
    }
}
