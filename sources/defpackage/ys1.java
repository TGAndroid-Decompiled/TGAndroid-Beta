package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class ys1 implements fj8, nj1 {
    public final cw1 a;

    public ys1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override
    public final View A() {
        return this.a.U;
    }

    @Override
    public final void J(u87 u87Var) {
        cw1 cw1Var;
        Bitmap bitmap;
        if (u87Var == null) {
            return;
        }
        if (MediaController.z().H(u87Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                cw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (cw1Var.A0.getChildAt(i) instanceof md2) {
                    md2 md2Var = (md2) this.a.A0.getChildAt(i);
                    if (md2Var.getMessageObject() != null && md2Var.getMessageObject().f1() == u87Var.f1()) {
                        tm m = md2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                xs1 xs1Var = this.a.Va;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                hj8 hj8Var = xs1Var.d;
                                if (hj8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = hj8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                ve4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            cw1Var.e6(true);
            MediaController z = MediaController.z();
            cw1 cw1Var2 = this.a;
            z.s0(cw1Var2.N8, cw1Var2.M8, cw1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final void o(u87 u87Var) {
        cw1 cw1Var = this.a;
        cw1Var.A0.M0(true);
        cw1Var.A0.G0();
        if (MediaController.z().H(u87Var)) {
            cw1Var.m1.removeView(cw1Var.K8);
            cw1Var.K8 = null;
            cw1Var.N8 = null;
            cw1Var.M8 = null;
        }
        for (int i = 0; i < cw1Var.A0.getChildCount(); i++) {
            if (cw1Var.A0.getChildAt(i) instanceof md2) {
                md2 md2Var = (md2) cw1Var.A0.getChildAt(i);
                if (md2Var.getMessageObject() != null && md2Var.getMessageObject().f1() == u87Var.f1()) {
                    md2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override
    public final TextureView t() {
        return this.a.N8;
    }

    @Override
    public final void v(boolean z) {
        pb2 pb2Var = this.a.U;
        pb2Var.e = !z;
        pb2Var.invalidate();
    }

    @Override
    public final void z(RectF rectF) {
        rectF.set(this.a.U.r.S.m);
    }
}
