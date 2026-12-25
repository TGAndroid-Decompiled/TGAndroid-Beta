package defpackage;

import android.animation.ValueAnimator;
public final class yub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bvb b;

    public yub(bvb bvbVar, byte b) {
        this.a = b;
        this.b = bvbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bvb bvbVar = this.b;
        switch (b) {
            case 0:
                nvb nvbVar = bvbVar.m0;
                nvbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.V();
                return;
            default:
                nvb nvbVar2 = bvbVar.m0;
                nvbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar2.V();
                return;
        }
    }
}
