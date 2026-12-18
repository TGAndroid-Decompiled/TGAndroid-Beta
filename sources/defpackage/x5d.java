package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class x5d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a6d b;

    public x5d(a6d a6dVar, byte b) {
        this.a = b;
        this.b = a6dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a6d a6dVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = a6dVar.d;
                layoutParams.x = (int) floatValue;
                cm.Q3(a6dVar.c, a6dVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = a6dVar.d;
                layoutParams2.y = (int) floatValue2;
                cm.Q3(a6dVar.c, a6dVar.a, layoutParams2);
                return;
        }
    }
}
