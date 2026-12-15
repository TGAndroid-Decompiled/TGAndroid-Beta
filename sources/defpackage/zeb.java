package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class zeb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public zeb(Object obj, Object obj2, byte b) {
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
                afb afbVar = (afb) obj2;
                o95[] o95VarArr = (o95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < o95VarArr.length; i++) {
                    afbVar.c[i] = (afbVar.d[i] * floatValue) + ((1.0f - floatValue) * afbVar.e[i]);
                }
                afbVar.invalidate();
                return;
            case 1:
                lpb lpbVar = (lpb) obj2;
                lpbVar.getClass();
                ((kpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lpbVar.i();
                return;
            case 2:
                ((View) ((rcd) ((kx8) obj2).b).d.getParent()).invalidate();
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
                gxc gxcVar = (gxc) obj2;
                stc stcVar = (stc) obj;
                stcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                stcVar.c();
                int i2 = stcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && gxcVar.S) {
                    gxcVar.R.pause();
                    AnimatorSet animatorSet = gxcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((lyc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ba7) obj).invalidate();
                return;
            default:
                syc sycVar = (syc) obj2;
                int i3 = sycVar.e;
                sycVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (sycVar.c - i3)) + i3);
                int i4 = sycVar.f;
                sycVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (sycVar.d - i4)) + i4);
                ((dxc) obj).invalidate();
                return;
        }
    }
}
