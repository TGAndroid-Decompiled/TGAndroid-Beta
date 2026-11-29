package defpackage;

import android.animation.ValueAnimator;
public final class xpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zpc b;

    public xpc(zpc zpcVar, byte b) {
        this.a = b;
        this.b = zpcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zpc zpcVar = this.b;
        switch (b) {
            case 0:
                zpcVar.getClass();
                zpcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                zpcVar.U.c();
                return;
            case 1:
                zpcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zpcVar.invalidate();
                zpcVar.U.c();
                return;
            case 2:
                zpcVar.getClass();
                zpcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                zpcVar.U.c();
                return;
            case 3:
                zpcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                return;
            case 4:
                zpcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                return;
            default:
                zpcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                return;
        }
    }
}
