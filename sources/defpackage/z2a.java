package defpackage;

import android.animation.ValueAnimator;
public final class z2a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c3a b;

    public z2a(c3a c3aVar, byte b) {
        this.a = b;
        this.b = c3aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c3a c3aVar = this.b;
        switch (b) {
            case 0:
                c3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c3aVar.g();
                return;
            default:
                c3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c3aVar.g();
                return;
        }
    }
}
