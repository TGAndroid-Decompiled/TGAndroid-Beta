package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class xs1 implements lg8, lj1 {
    public final zv1 a;

    public xs1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final TextureView R() {
        return this.a.M8;
    }

    @Override
    public final void b0(s67 s67Var) {
        zv1 zv1Var;
        Bitmap bitmap;
        if (s67Var == null) {
            return;
        }
        if (MediaController.z().H(s67Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                zv1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (zv1Var.A0.getChildAt(i) instanceof bd2) {
                    bd2 bd2Var = (bd2) this.a.A0.getChildAt(i);
                    if (bd2Var.getMessageObject() != null && bd2Var.getMessageObject().e1() == s67Var.e1()) {
                        ln m = bd2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                ws1 ws1Var = this.a.Ua;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                ng8 ng8Var = ws1Var.d;
                                if (ng8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = ng8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                fd4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            zv1Var.e6(true);
            MediaController z = MediaController.z();
            zv1 zv1Var2 = this.a;
            z.s0(zv1Var2.M8, zv1Var2.L8, zv1Var2.J8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final void d0(boolean z) {
        db2 db2Var = this.a.U;
        db2Var.e = !z;
        db2Var.invalidate();
    }

    @Override
    public final void l0(RectF rectF) {
        rectF.set(this.a.U.r.S.m);
    }

    @Override
    public final void n(s67 s67Var) {
        zv1 zv1Var = this.a;
        zv1Var.A0.K0(true);
        zv1Var.A0.E0();
        if (MediaController.z().H(s67Var)) {
            zv1Var.m1.removeView(zv1Var.J8);
            zv1Var.J8 = null;
            zv1Var.M8 = null;
            zv1Var.L8 = null;
        }
        for (int i = 0; i < zv1Var.A0.getChildCount(); i++) {
            if (zv1Var.A0.getChildAt(i) instanceof bd2) {
                bd2 bd2Var = (bd2) zv1Var.A0.getChildAt(i);
                if (bd2Var.getMessageObject() != null && bd2Var.getMessageObject().e1() == s67Var.e1()) {
                    bd2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override
    public final View w0() {
        return this.a.U;
    }
}
