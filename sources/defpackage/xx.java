package defpackage;

import android.animation.ValueAnimator;
public final class xx implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ay b;

    public xx(ay ayVar, byte b) {
        this.a = b;
        this.b = ayVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ay ayVar = this.b;
        switch (b) {
            case 0:
                ayVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ayVar.c.invalidate();
                ayVar.u();
                ayVar.r();
                return;
            case 1:
                ayVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ayVar.A();
                ayVar.u();
                ayVar.r();
                return;
            default:
                ayVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!ayVar.n) {
                    ayVar.A();
                }
                ayVar.u();
                ayVar.r();
                return;
        }
    }
}
