package defpackage;

import android.animation.ValueAnimator;
public final class w6a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r8a b;
    public final boolean c;

    public w6a(r8a r8aVar, boolean z, byte b) {
        this.a = b;
        this.b = r8aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        r8a r8aVar = this.b;
        switch (b) {
            case 0:
                o7a o7aVar = r8aVar.i0;
                e7a e7aVar = r8aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                o7aVar.setAlpha(f);
                o7aVar.setTranslationY(ul.M(8.0f) * floatValue);
                e7aVar.setAlpha(floatValue);
                e7aVar.setTranslationY(ul.M(8.0f) * f);
                r8aVar.k0.setAlpha(e7aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                r8aVar.k0.setAlpha(r8aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
