package defpackage;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
public final class z20 implements ey3 {
    public final byte a;
    public final Object b;

    public z20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z30) obj).L1.setBufferedProgress(f / 1000.0f);
                return;
            case 1:
                w41 w41Var = (w41) obj;
                w41Var.p = (int) f;
                w41Var.l();
                return;
            case 2:
                if (Math.abs(f) > ((a41) obj).getWidth()) {
                    j7bVar.d();
                    return;
                }
                return;
            case 3:
                w62 w62Var = (w62) obj;
                w62Var.B0 = f;
                w62Var.B0();
                return;
            case 4:
                bt4 bt4Var = (bt4) obj;
                float f3 = f / 1000.0f;
                gfa gfaVar = bt4Var.a;
                gfaVar.setPivotX(cm.M(28.0f));
                gfaVar.setPivotY(cm.M(28.0f));
                gfaVar.setScaleX(f3);
                gfaVar.setScaleY(f3);
                gfaVar.setAlpha(dff.a(f3, 0.0f, 1.0f));
                bt4Var.invalidate();
                return;
            case 5:
                ra6 ra6Var = (ra6) obj;
                float f4 = f / 1000.0f;
                ra6Var.h1 = f4;
                bb8 bb8Var = ra6Var.Z0;
                bb8Var.setAlpha(f4);
                bb8Var.invalidate();
                ra6Var.H0.invalidate();
                ra6Var.Y0.getTypefaceCell().setAlpha(1.0f - ra6Var.h1);
                return;
            case 6:
                it6 it6Var = ((ut6) obj).f0;
                if (it6Var != null) {
                    int i2 = it6.J;
                    View view = it6Var.c;
                    ViewGroup viewGroup = it6Var.b;
                    PointF pointF = it6Var.H;
                    s3d.b(view, viewGroup, pointF);
                    sx4 sx4Var = it6Var.h;
                    sx4Var.setTranslationX(pointF.x);
                    sx4Var.setTranslationY(pointF.y);
                    it6Var.requestLayout();
                    return;
                }
                return;
            case 7:
                mz7 mz7Var = (mz7) obj;
                boolean z = mz7Var.d;
                float f5 = mz7Var.b;
                if (!z ? f <= f5 : f >= f5) {
                    mz7Var.e = true;
                    mz7Var.c.d();
                    return;
                }
                mz7Var.a = f;
                mz7Var.g.F1();
                return;
            case 8:
                ic8 ic8Var = (ic8) obj;
                float f6 = f / 1000.0f;
                ic8Var.X0 = f6;
                bb8 bb8Var2 = ic8Var.Q0;
                bb8Var2.setAlpha(f6);
                bb8Var2.invalidate();
                ic8Var.y0.invalidate();
                ic8Var.P0.getTypefaceCell().setAlpha(1.0f - ic8Var.X0);
                return;
            case 9:
                ((rt7) obj).A();
                return;
            case 10:
                hi8 hi8Var = (hi8) obj;
                float f7 = f / 100.0f;
                hi8Var.b = f7;
                TextView textView = hi8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                hi8Var.invalidate();
                return;
            case 11:
                es8 es8Var = (es8) obj;
                es8Var.f0 = f;
                es8Var.h0 = f2;
                es8Var.G();
                return;
            case 12:
                vs8 vs8Var = (vs8) obj;
                if (vs8Var.e > vs8Var.f) {
                    i = cm.M(48.0f);
                } else {
                    i = 0;
                }
                k0d k0dVar = vs8Var.s.t3;
                int measuredHeight = vs8Var.getMeasuredHeight();
                k0dVar.h = (int) (((vs8Var.getMeasuredWidth() - cm.M(16.0f)) - f) - i);
                k0dVar.i = measuredHeight;
                View view2 = k0dVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 13:
                tn3 tn3Var = (tn3) obj;
                tn3Var.H = f / 1000.0f;
                tn3Var.invalidate();
                return;
            case 14:
                ((q7a) obj).k(f);
                return;
            case 15:
                tea teaVar = (tea) obj;
                k0d k0dVar2 = teaVar.r.S;
                int measuredHeight2 = teaVar.getMeasuredHeight();
                k0dVar2.h = (int) (((teaVar.getMeasuredWidth() - cm.M(16.0f)) - f) - 0.0f);
                k0dVar2.i = measuredHeight2;
                View view3 = k0dVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 16:
                xva xvaVar = (xva) obj;
                float f8 = f / 1000.0f;
                t3b t3bVar = xvaVar.c;
                t3bVar.setAlpha(f8);
                ch9 ch9Var = xvaVar.b;
                float f9 = 1.0f - f8;
                ch9Var.setAlpha(f9);
                t3bVar.setTranslationX(f9 * (-cm.M(10.0f)));
                ch9Var.setTranslationX(f8 * cm.M(10.0f));
                return;
            case 17:
                zob zobVar = (zob) obj;
                zobVar.g0 = f;
                zobVar.i0 = f2;
                return;
            case 18:
                elc elcVar = (elc) obj;
                elcVar.O = f;
                elcVar.c();
                return;
            case 19:
                led ledVar = (led) obj;
                ledVar.e = f;
                ledVar.setScaleX(f);
                ledVar.setScaleY(f);
                return;
            case 20:
                ffd ffdVar = (ffd) obj;
                ffdVar.f0 = f;
                ffdVar.O0();
                return;
            default:
                ((efd) obj).d.setConversionWobble(f);
                return;
        }
    }
}
