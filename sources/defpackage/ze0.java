package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class ze0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ze0(Object obj, byte b) {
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
                ((jc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                ds0 ds0Var = (ds0) obj;
                ds0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ds0Var.f.invalidate();
                return;
            case 2:
                bw1 bw1Var = (bw1) obj;
                bw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.m1.invalidate();
                return;
            case 3:
                an2 an2Var = (an2) obj;
                an2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an2Var.p.invalidate();
                return;
            case 4:
                rl3 rl3Var = (rl3) obj;
                rl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = rl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                ur3 ur3Var = (ur3) obj;
                ur3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ur3Var.I = true;
                ur3Var.invalidate();
                return;
            case 6:
                r1a r1aVar = ((fx5) obj).e.j1;
                int i = r1aVar.D1;
                if (i != -1 && (view = r1aVar.E1) != null) {
                    r1aVar.s1(i, view);
                    r1aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((dy5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.o0();
                return;
            case 9:
                bh7 bh7Var = (bh7) obj;
                bh7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bh7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    bh7Var.c[i2].setTranslationX(ol.V1(bh7Var.e, 0, -ol.M(62.0f)));
                    bh7Var.c[i2].setVisibility(0);
                    TextView textView = bh7Var.c[i2];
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
                    textView.setAlpha(ol.S1(f, f2, bh7Var.e));
                    bh7Var.d[i2].setTranslationX(ol.V1(bh7Var.e, 0, -ol.M(62.0f)));
                    bh7Var.d[i2].setVisibility(0);
                    TextView textView2 = bh7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(ol.S1(f3, f4, bh7Var.e));
                }
                return;
            case 10:
                tp8 tp8Var = (tp8) obj;
                tp8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp8Var.e();
                return;
            case 11:
                ((qp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                r8a r8aVar = (r8a) obj;
                r8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r8aVar.invalidate();
                return;
            case 13:
                xoa xoaVar = (xoa) obj;
                xoaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xoaVar.invalidate();
                return;
            case 14:
                wva wvaVar = (wva) obj;
                wvaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wvaVar.I = true;
                wvaVar.invalidate();
                return;
            case 15:
                ((mwb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                voc vocVar = (voc) obj;
                View[] viewArr = vocVar.e;
                if (vocVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    vocVar.c = abs;
                    loc locVar = vocVar.N;
                    if (locVar != null) {
                        locVar.f(abs, vocVar.d, vocVar.b);
                    }
                }
                vocVar.w(false);
                return;
            default:
                wpc wpcVar = (wpc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpcVar.K = floatValue;
                vpc vpcVar = wpcVar.j0;
                if (vpcVar != null) {
                    ((ypc) vpcVar).b.e0.d(wpcVar.Q, floatValue);
                }
                wpcVar.invalidate();
                return;
        }
    }
}
