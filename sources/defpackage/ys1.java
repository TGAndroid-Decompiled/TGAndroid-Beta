package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class ys1 implements no8, uj1 {
    public final zv1 a;

    public ys1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final TextureView D() {
        return this.a.P8;
    }

    @Override
    public final void G(boolean z) {
        zb2 zb2Var = this.a.V;
        zb2Var.e = !z;
        zb2Var.invalidate();
    }

    @Override
    public final void M(RectF rectF) {
        rectF.set(this.a.V.r.S.m);
    }

    @Override
    public final void R(fc7 fc7Var) {
        zv1 zv1Var;
        Bitmap bitmap;
        if (fc7Var == null) {
            return;
        }
        if (MediaController.y().H(fc7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.B0.getChildCount();
                zv1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (zv1Var.B0.getChildAt(i) instanceof yd2) {
                    yd2 yd2Var = (yd2) this.a.B0.getChildAt(i);
                    if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().i1() == fc7Var.i1()) {
                        fn l = yd2Var.getPhotoImage().l();
                        if (l.c0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                xs1 xs1Var = this.a.ab;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                po8 po8Var = xs1Var.d;
                                if (po8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = po8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                zf4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            zv1Var.d6(true);
            MediaController y = MediaController.y();
            zv1 zv1Var2 = this.a;
            y.o0(zv1Var2.P8, zv1Var2.O8, zv1Var2.M8, true);
        }
        this.a.B0.invalidate();
    }

    @Override
    public final View U() {
        return this.a.V;
    }

    @Override
    public final void g(fc7 fc7Var) {
        zv1 zv1Var = this.a;
        zv1Var.B0.P0(true);
        zv1Var.B0.I0();
        if (MediaController.y().H(fc7Var)) {
            zv1Var.n1.removeView(zv1Var.M8);
            zv1Var.M8 = null;
            zv1Var.P8 = null;
            zv1Var.O8 = null;
        }
        for (int i = 0; i < zv1Var.B0.getChildCount(); i++) {
            if (zv1Var.B0.getChildAt(i) instanceof yd2) {
                yd2 yd2Var = (yd2) zv1Var.B0.getChildAt(i);
                if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().i1() == fc7Var.i1()) {
                    yd2Var.getPhotoImage().t0(false, true);
                }
            }
        }
    }
}
