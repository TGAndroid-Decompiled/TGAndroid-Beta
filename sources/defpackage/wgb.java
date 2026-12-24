package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class wgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public wgb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xgb xgbVar = (xgb) obj2;
                x95[] x95VarArr = (x95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < x95VarArr.length; i++) {
                    xgbVar.c[i] = (xgbVar.d[i] * floatValue) + ((1.0f - floatValue) * xgbVar.e[i]);
                }
                xgbVar.invalidate();
                return;
            case 1:
                xrb xrbVar = (xrb) obj2;
                xrbVar.getClass();
                ((wrb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xrbVar.i();
                return;
            case 2:
                ((View) ((fgd) ((dgd) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(bm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-bm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                s0d s0dVar = (s0d) obj2;
                dxc dxcVar = (dxc) obj;
                dxcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dxcVar.c();
                int i2 = dxcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && s0dVar.S) {
                    s0dVar.R.pause();
                    AnimatorSet animatorSet = s0dVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((w1d) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((gb7) obj).invalidate();
                return;
            default:
                d2d d2dVar = (d2d) obj2;
                int i3 = d2dVar.e;
                d2dVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (d2dVar.c - i3)) + i3);
                int i4 = d2dVar.f;
                d2dVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (d2dVar.d - i4)) + i4);
                ((p0d) obj).invalidate();
                return;
        }
    }
}
