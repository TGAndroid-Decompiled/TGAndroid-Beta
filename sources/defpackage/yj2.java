package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class yj2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public yj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ck2 ck2Var = (ck2) obj2;
                ak2 ak2Var = (ak2) obj;
                ck2.b(floatValue, ak2Var);
                ck2Var.a(floatValue, ak2Var, false);
                ck2Var.invalidateSelf();
                return;
            case 1:
                gcb gcbVar = (gcb) obj2;
                gcbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gcbVar.invalidate();
                ((u2a) obj).invalidate();
                return;
            default:
                ((mrc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
