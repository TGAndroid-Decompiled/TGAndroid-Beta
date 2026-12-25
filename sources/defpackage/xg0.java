package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class xg0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public xg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        float f3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ge0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                wx1 wx1Var = (wx1) obj;
                wx1Var.Ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.q1.invalidate();
                return;
            case 2:
                yp2 yp2Var = (yp2) obj;
                yp2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yp2Var.p.invalidate();
                return;
            case 3:
                eq3 eq3Var = (eq3) obj;
                eq3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = eq3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 4:
                ow3 ow3Var = (ow3) obj;
                ow3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ow3Var.L = true;
                ow3Var.invalidate();
                return;
            case 5:
                ((g66) obj).e.m1.G1();
                return;
            case 6:
                ((f76) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                return;
            case 8:
                fq7 fq7Var = (fq7) obj;
                fq7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq7Var.invalidate();
                for (int i = 0; i < 2; i++) {
                    fq7Var.c[i].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    fq7Var.c[i].setVisibility(0);
                    TextView textView = fq7Var.c[i];
                    float f4 = 0.0f;
                    if (i == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    if (i == 1) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    textView.setAlpha(cn.V1(f, f2, fq7Var.e));
                    fq7Var.d[i].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    fq7Var.d[i].setVisibility(0);
                    TextView textView2 = fq7Var.d[i];
                    if (i == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(cn.V1(f3, f4, fq7Var.e));
                }
                return;
            case 9:
                r09 r09Var = (r09) obj;
                r09Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r09Var.e();
                return;
            case 10:
                ((n09) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                tka tkaVar = (tka) obj;
                tkaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tkaVar.invalidate();
                return;
            case 12:
                d1b d1bVar = (d1b) obj;
                d1bVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1bVar.invalidate();
                return;
            case 13:
                r8b r8bVar = (r8b) obj;
                r8bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r8bVar.L = true;
                r8bVar.invalidate();
                return;
            case 14:
                ((y9c) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                o4d o4dVar = (o4d) obj;
                View[] viewArr = o4dVar.e;
                if (o4dVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    o4dVar.c = abs;
                    e4d e4dVar = o4dVar.Q;
                    if (e4dVar != null) {
                        e4dVar.g(abs, o4dVar.d, o4dVar.b);
                    }
                }
                o4dVar.x(false);
                return;
            default:
                o5d o5dVar = (o5d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5dVar.N = floatValue;
                n5d n5dVar = o5dVar.m0;
                if (n5dVar != null) {
                    ((q5d) n5dVar).b.h0.d(o5dVar.T, floatValue);
                }
                o5dVar.invalidate();
                return;
        }
    }
}
