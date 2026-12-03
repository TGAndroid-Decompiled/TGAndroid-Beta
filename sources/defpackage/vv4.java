package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class vv4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public vv4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                wv4 wv4Var = (wv4) obj;
                bw4 bw4Var = wv4Var.b;
                ValueAnimator valueAnimator = bw4Var.d0;
                tv4 tv4Var = bw4Var.i0;
                tv4 tv4Var2 = bw4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    bw4Var.d0.cancel();
                    bw4Var.d0 = null;
                }
                AnimatorSet animatorSet = bw4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    bw4Var.e0.cancel();
                    bw4Var.e0 = null;
                }
                if (Math.abs(bw4Var.b.d) > 10.0f) {
                    bw4Var.l();
                    return;
                }
                pl.r(bw4Var.f0);
                bw4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(bw4Var.b.d, f2);
                ofFloat.addUpdateListener(tv4Var2);
                ofFloat.setDuration(220L);
                k63 k63Var = k63.h;
                ofFloat.setInterpolator(k63Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(tv4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = pl.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(bw4Var.b.i, f);
                ofFloat3.addUpdateListener(tv4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(k63Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(tv4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                bw4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                bw4Var.e0.addListener(new fi2(wv4Var, (byte) 25));
                bw4Var.e0.start();
                return;
            default:
                mc9 mc9Var = (mc9) ((ey5) obj).b;
                if (mc9Var.d1 != null && (view = mc9Var.M1) != null) {
                    mc9Var.r1(view, f2, f, true);
                    mc9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
