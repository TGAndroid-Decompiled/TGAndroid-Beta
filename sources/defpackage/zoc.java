package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class zoc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public zoc(View view, View view2) {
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
                ((View) ((h8d) ((xc9) obj2).b).d.getParent()).invalidate();
                return;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(ol.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-ol.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 2:
                ysc yscVar = (ysc) obj2;
                lpc lpcVar = (lpc) obj;
                lpcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lpcVar.c();
                int i = lpcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && yscVar.S) {
                    yscVar.R.pause();
                    AnimatorSet animatorSet = yscVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((buc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((t77) obj).invalidate();
                return;
            default:
                iuc iucVar = (iuc) obj2;
                int i2 = iucVar.e;
                iucVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (iucVar.c - i2)) + i2);
                int i3 = iucVar.f;
                iucVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (iucVar.d - i3)) + i3);
                ((vsc) obj).invalidate();
                return;
        }
    }

    public zoc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
