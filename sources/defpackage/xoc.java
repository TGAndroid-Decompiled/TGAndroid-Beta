package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class xoc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final zoc c;

    public xoc(zoc zocVar, float f, float f2) {
        this.c = zocVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        zoc zocVar = this.c;
        if (!zocVar.Q) {
            ValueAnimator valueAnimator = zocVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(zocVar.K, 0.0f);
            zocVar.e0 = ofFloat;
            ofFloat.addUpdateListener(zocVar.f0);
            zocVar.e0.setDuration(300L);
            zocVar.e0.start();
            float measuredWidth = this.a - ((zocVar.getMeasuredWidth() - (zocVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((zocVar.getMeasuredHeight() - (zocVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            zocVar.getViewTreeObserver().removeOnPreDrawListener(this);
            zocVar.setTranslationX(measuredWidth);
            zocVar.setTranslationY(measuredHeight);
            zocVar.setScaleX(0.23f);
            zocVar.setScaleY(0.23f);
            zocVar.animate().setListener(null).cancel();
            zocVar.animate().setListener(new qeb(this, (byte) 20)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(q53.f).start();
            return false;
        }
        zocVar.N = false;
        zocVar.requestLayout();
        return false;
    }
}
