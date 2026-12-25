package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class wn3 implements fv5 {
    public final byte a;
    public final e b;
    public final FrameLayout c;
    public final Object d;

    public wn3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override
    public final void a(txb txbVar, RectF rectF) {
        byte b = this.a;
        txbVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        int i;
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var = (eq3) eVar;
                xp3 xp3Var = (xp3) frameLayout;
                PointF pointF = (PointF) obj;
                lp3 lp3Var = eq3Var.G0;
                int i2 = 0;
                if (lp3Var != null) {
                    i = (int) (lp3Var.getAlpha() * 255.0f);
                } else {
                    i = 0;
                }
                dq3[] dq3VarArr = eq3Var.i0;
                int length = dq3VarArr.length;
                while (i2 < length) {
                    dq3 dq3Var = dq3VarArr[i2];
                    if (dq3Var != null && dq3Var.getVisibility() == 0 && dq3Var.getAlpha() > 0.0f) {
                        float A3 = eq3Var.A3();
                        if (dq3Var.J != null && A3 > 0.0f) {
                            if (r4d.b(dq3Var.a, xp3Var, pointF)) {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                dq3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                return;
                            }
                        } else {
                            aq3 aq3Var = dq3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            un0.b(aq3Var, canvas2, rectF2, aq3Var, xp3Var, 255 - i);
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
                lp3 lp3Var2 = eq3Var.G0;
                if (lp3Var2 != null && lp3Var2.getVisibility() == 0 && eq3Var.G0.getAlpha() > 0.0f) {
                    lp3 lp3Var3 = eq3Var.G0;
                    un0.b(lp3Var3, canvas3, rectF3, lp3Var3, xp3Var, i);
                    return;
                }
                return;
            default:
                mkb mkbVar = (mkb) eVar;
                gf gfVar = (gf) obj;
                njb njbVar = mkbVar.W;
                if (njbVar != null) {
                    un0.a(njbVar, canvas, rectF, njbVar, frameLayout);
                }
                vj1 vj1Var = mkbVar.m0;
                if (vj1Var != null) {
                    un9 un9Var = vj1Var.J;
                    un0.a(un9Var, canvas, rectF, un9Var, frameLayout);
                }
                nm1 nm1Var = mkbVar.n0;
                if (nm1Var != null && nm1Var.getParent() == mkbVar.l0 && mkbVar.n0.getVisibility() == 0) {
                    mkbVar.n0.d(canvas, rectF, gfVar);
                    return;
                }
                return;
        }
    }
}
