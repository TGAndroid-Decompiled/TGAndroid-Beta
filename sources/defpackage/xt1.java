package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class xt1 implements nt8, rk1 {
    public final zw1 a;

    public xt1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final void D(boolean z) {
        dd2 dd2Var = this.a.X;
        dd2Var.e = !z;
        dd2Var.invalidate();
    }

    @Override
    public final void J(RectF rectF) {
        rectF.set(this.a.X.r.W.m);
    }

    @Override
    public final View L() {
        return this.a.X;
    }

    @Override
    public final TextureView N() {
        return this.a.R8;
    }

    @Override
    public final void i0(ug7 ug7Var) {
        zw1 zw1Var;
        Bitmap bitmap;
        if (ug7Var == null) {
            return;
        }
        if (MediaController.x().H(ug7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.D0.getChildCount();
                zw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (zw1Var.D0.getChildAt(i) instanceof bf2) {
                    bf2 bf2Var = (bf2) this.a.D0.getChildAt(i);
                    if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == ug7Var.f1()) {
                        gn l = bf2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                wt1 wt1Var = this.a.cb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                pt8 pt8Var = wt1Var.d;
                                if (pt8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = pt8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                pj4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            zw1Var.k6(true);
            MediaController x = MediaController.x();
            zw1 zw1Var2 = this.a;
            x.o0(zw1Var2.R8, zw1Var2.P8, zw1Var2.N8, true);
        }
        this.a.D0.invalidate();
    }

    @Override
    public final void l(ug7 ug7Var) {
        zw1 zw1Var = this.a;
        zw1Var.D0.O0(true);
        zw1Var.D0.I0();
        if (MediaController.x().H(ug7Var)) {
            zw1Var.p1.removeView(zw1Var.N8);
            zw1Var.N8 = null;
            zw1Var.R8 = null;
            zw1Var.P8 = null;
        }
        for (int i = 0; i < zw1Var.D0.getChildCount(); i++) {
            if (zw1Var.D0.getChildAt(i) instanceof bf2) {
                bf2 bf2Var = (bf2) zw1Var.D0.getChildAt(i);
                if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == ug7Var.f1()) {
                    bf2Var.getPhotoImage().u0(false, true);
                }
            }
        }
    }
}
