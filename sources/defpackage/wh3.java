package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class wh3 implements bl5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public wh3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(oib oibVar, RectF rectF) {
        byte b = this.a;
        oibVar.b = true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        int i;
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = (gk3) eVar;
                zj3 zj3Var = (zj3) frameLayout;
                PointF pointF = (PointF) obj;
                mj3 mj3Var = gk3Var.D0;
                int i2 = 0;
                if (mj3Var != null) {
                    i = (int) (mj3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                fk3[] fk3VarArr = gk3Var.f0;
                int length = fk3VarArr.length;
                while (i2 < length) {
                    fk3 fk3Var = fk3VarArr[i2];
                    if (fk3Var != null && fk3Var.getVisibility() == 0 && fk3Var.getAlpha() > 0.0f) {
                        float s3 = gk3Var.s3();
                        if (fk3Var.G != null && s3 > 0.0f) {
                            if (xmc.b(fk3Var.a, zj3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                fk3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            ck3 ck3Var = fk3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            uk0.b(ck3Var, canvas2, rectF2, ck3Var, zj3Var, 255 - i);
                            i2++;
                            canvas = canvas2;
                            rectF = rectF2;
                        }
                    }
                    canvas2 = canvas;
                    rectF2 = rectF;
                    i2++;
                    canvas = canvas2;
                    rectF = rectF2;
                }
                Canvas canvas3 = canvas;
                RectF rectF3 = rectF;
                mj3 mj3Var2 = gk3Var.D0;
                if (mj3Var2 != null && mj3Var2.getVisibility() == 0 && gk3Var.D0.getAlpha() > 0.0f) {
                    mj3 mj3Var3 = gk3Var.D0;
                    uk0.b(mj3Var3, canvas3, rectF3, mj3Var3, zj3Var, i);
                    return;
                }
                return;
            default:
                q5b q5bVar = (q5b) eVar;
                kd kdVar = (kd) obj;
                q4b q4bVar = q5bVar.T;
                if (q4bVar != null) {
                    uk0.a(q4bVar, canvas, rectF, q4bVar, frameLayout);
                }
                vg1 vg1Var = q5bVar.j0;
                if (vg1Var != null) {
                    ra9 ra9Var = vg1Var.G;
                    uk0.a(ra9Var, canvas, rectF, ra9Var, frameLayout);
                }
                kj1 kj1Var = q5bVar.k0;
                if (kj1Var != null && kj1Var.getParent() == q5bVar.i0 && q5bVar.k0.getVisibility() == 0) {
                    q5bVar.k0.d(canvas, rectF, kdVar);
                    return;
                }
                return;
        }
    }
}
