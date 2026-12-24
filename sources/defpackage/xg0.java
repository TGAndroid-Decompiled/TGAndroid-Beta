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
        View view;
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
                yx1 yx1Var = (yx1) obj;
                yx1Var.Ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.q1.invalidate();
                return;
            case 2:
                aq2 aq2Var = (aq2) obj;
                aq2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aq2Var.p.invalidate();
                return;
            case 3:
                gq3 gq3Var = (gq3) obj;
                gq3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = gq3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 4:
                qw3 qw3Var = (qw3) obj;
                qw3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qw3Var.L = true;
                qw3Var.invalidate();
                return;
            case 5:
                bea beaVar = ((j66) obj).e.m1;
                int i = beaVar.G1;
                if (i != -1 && (view = beaVar.H1) != null) {
                    beaVar.t1(i, view);
                    beaVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((i76) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                return;
            case 8:
                sq7 sq7Var = (sq7) obj;
                sq7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    sq7Var.c[i2].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    sq7Var.c[i2].setVisibility(0);
                    TextView textView = sq7Var.c[i2];
                    float f4 = 0.0f;
                    if (i2 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    if (i2 == 1) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    textView.setAlpha(cn.V1(f, f2, sq7Var.e));
                    sq7Var.d[i2].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    sq7Var.d[i2].setVisibility(0);
                    TextView textView2 = sq7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(cn.V1(f3, f4, sq7Var.e));
                }
                return;
            case 9:
                q19 q19Var = (q19) obj;
                q19Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q19Var.e();
                return;
            case 10:
                ((m19) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                ula ulaVar = (ula) obj;
                ulaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ulaVar.invalidate();
                return;
            case 12:
                d2b d2bVar = (d2b) obj;
                d2bVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d2bVar.invalidate();
                return;
            case 13:
                q9b q9bVar = (q9b) obj;
                q9bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9bVar.L = true;
                q9bVar.invalidate();
                return;
            case 14:
                ((hbc) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                z5d z5dVar = (z5d) obj;
                View[] viewArr = z5dVar.e;
                if (z5dVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    z5dVar.c = abs;
                    p5d p5dVar = z5dVar.Q;
                    if (p5dVar != null) {
                        p5dVar.g(abs, z5dVar.d, z5dVar.b);
                    }
                }
                z5dVar.x(false);
                return;
            default:
                z6d z6dVar = (z6d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z6dVar.N = floatValue;
                y6d y6dVar = z6dVar.m0;
                if (y6dVar != null) {
                    ((b7d) y6dVar).b.h0.d(z6dVar.T, floatValue);
                }
                z6dVar.invalidate();
                return;
        }
    }
}
