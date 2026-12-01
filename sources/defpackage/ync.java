package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class ync implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ync(View view, View view2) {
        this.a = (byte) 1;
        this.b = view;
        this.c = view2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((View) ((f7d) ((tm8) obj2).b).d.getParent()).invalidate();
                return;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(gl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-gl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 2:
                zrc zrcVar = (zrc) obj2;
                koc kocVar = (koc) obj;
                kocVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                kocVar.c();
                int i = kocVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && zrcVar.S) {
                    zrcVar.R.pause();
                    AnimatorSet animatorSet = zrcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((ctc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((a77) obj).invalidate();
                return;
            default:
                jtc jtcVar = (jtc) obj2;
                int i2 = jtcVar.e;
                jtcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jtcVar.c - i2)) + i2);
                int i3 = jtcVar.f;
                jtcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jtcVar.d - i3)) + i3);
                ((wrc) obj).invalidate();
                return;
        }
    }

    public ync(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
