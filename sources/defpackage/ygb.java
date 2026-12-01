package defpackage;

import android.animation.ValueAnimator;
public final class ygb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bhb b;

    public ygb(bhb bhbVar, byte b) {
        this.a = b;
        this.b = bhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bhb bhbVar = this.b;
        switch (b) {
            case 0:
                nhb nhbVar = bhbVar.y0;
                nhbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.V();
                return;
            default:
                nhb nhbVar2 = bhbVar.y0;
                nhbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar2.V();
                return;
        }
    }
}
