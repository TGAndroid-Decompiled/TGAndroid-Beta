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
                s1a s1aVar = ((gx5) obj).e.j1;
                int i = s1aVar.D1;
                if (i != -1 && (view = s1aVar.E1) != null) {
                    s1aVar.s1(i, view);
                    s1aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((ey5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.o0();
                return;
            case 9:
                ch7 ch7Var = (ch7) obj;
                ch7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ch7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    ch7Var.c[i2].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    ch7Var.c[i2].setVisibility(0);
                    TextView textView = ch7Var.c[i2];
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
                    textView.setAlpha(ol.S1(f, f2, ch7Var.e));
                    ch7Var.d[i2].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    ch7Var.d[i2].setVisibility(0);
                    TextView textView2 = ch7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(ol.S1(f3, f4, ch7Var.e));
                }
                return;
            case 10:
                up8 up8Var = (up8) obj;
                up8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.e();
                return;
            case 11:
                ((rp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                s8a s8aVar = (s8a) obj;
                s8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8aVar.invalidate();
                return;
            case 13:
                yoa yoaVar = (yoa) obj;
                yoaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yoaVar.invalidate();
                return;
            case 14:
                xva xvaVar = (xva) obj;
                xvaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xvaVar.I = true;
                xvaVar.invalidate();
                return;
            case 15:
                ((nwb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                woc wocVar = (woc) obj;
                View[] viewArr = wocVar.e;
                if (wocVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    wocVar.c = abs;
                    moc mocVar = wocVar.N;
                    if (mocVar != null) {
                        mocVar.f(abs, wocVar.d, wocVar.b);
                    }
                }
                wocVar.w(false);
                return;
            default:
                xpc xpcVar = (xpc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xpcVar.K = floatValue;
                wpc wpcVar = xpcVar.j0;
                if (wpcVar != null) {
                    ((zpc) wpcVar).b.e0.d(xpcVar.Q, floatValue);
                }
                xpcVar.invalidate();
                return;
        }
    }
}
