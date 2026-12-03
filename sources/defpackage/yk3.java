package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class yk3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final sl3 d;

    public yk3(sl3 sl3Var, float f, boolean z, float f2) {
        this.d = sl3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int T1 = (int) pl.T1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = T1 - this.a;
        this.a = T1;
        sl3 sl3Var = this.d;
        sl3Var.f0[0].a.scrollBy(0, i);
        View view = sl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
