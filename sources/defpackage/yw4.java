package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class yw4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public yw4(Object obj, float f, float f2, byte b) {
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
                zw4 zw4Var = (zw4) obj;
                ex4 ex4Var = zw4Var.b;
                ValueAnimator valueAnimator = ex4Var.d0;
                ww4 ww4Var = ex4Var.i0;
                ww4 ww4Var2 = ex4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ex4Var.d0.cancel();
                    ex4Var.d0 = null;
                }
                AnimatorSet animatorSet = ex4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    ex4Var.e0.cancel();
                    ex4Var.e0 = null;
                }
                if (Math.abs(ex4Var.b.d) > 10.0f) {
                    ex4Var.l();
                    return;
                }
                bm.r(ex4Var.f0);
                ex4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ex4Var.b.d, f2);
                ofFloat.addUpdateListener(ww4Var2);
                ofFloat.setDuration(220L);
                f73 f73Var = f73.h;
                ofFloat.setInterpolator(f73Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(ww4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = bm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ex4Var.b.i, f);
                ofFloat3.addUpdateListener(ww4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(f73Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(ww4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                ex4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                ex4Var.e0.addListener(new zi2(zw4Var, (byte) 29));
                ex4Var.e0.start();
                return;
            default:
                ag9 ag9Var = (ag9) ((r06) obj).b;
                if (ag9Var.d1 != null && (view = ag9Var.M1) != null) {
                    ag9Var.r1(view, f2, f, true);
                    ag9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
