package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class xs1 implements fj8, mj1 {
    public final bw1 a;

    public xs1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final View A() {
        return this.a.U;
    }

    @Override
    public final void J(t87 t87Var) {
        bw1 bw1Var;
        Bitmap bitmap;
        if (t87Var == null) {
            return;
        }
        if (MediaController.y().G(t87Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                bw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (bw1Var.A0.getChildAt(i) instanceof ld2) {
                    ld2 ld2Var = (ld2) this.a.A0.getChildAt(i);
                    if (ld2Var.getMessageObject() != null && ld2Var.getMessageObject().e1() == t87Var.e1()) {
                        sm m = ld2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                ws1 ws1Var = this.a.Va;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                hj8 hj8Var = ws1Var.d;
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
            bw1Var.e6(true);
            MediaController y = MediaController.y();
            bw1 bw1Var2 = this.a;
            y.r0(bw1Var2.N8, bw1Var2.M8, bw1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final void o(t87 t87Var) {
        bw1 bw1Var = this.a;
        bw1Var.A0.M0(true);
        bw1Var.A0.G0();
        if (MediaController.y().G(t87Var)) {
            bw1Var.m1.removeView(bw1Var.K8);
            bw1Var.K8 = null;
            bw1Var.N8 = null;
            bw1Var.M8 = null;
        }
        for (int i = 0; i < bw1Var.A0.getChildCount(); i++) {
            if (bw1Var.A0.getChildAt(i) instanceof ld2) {
                ld2 ld2Var = (ld2) bw1Var.A0.getChildAt(i);
                if (ld2Var.getMessageObject() != null && ld2Var.getMessageObject().e1() == t87Var.e1()) {
                    ld2Var.getPhotoImage().v0(false, true);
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
        ob2 ob2Var = this.a.U;
        ob2Var.e = !z;
        ob2Var.invalidate();
    }

    @Override
    public final void z(RectF rectF) {
        rectF.set(this.a.U.r.S.m);
    }
}
