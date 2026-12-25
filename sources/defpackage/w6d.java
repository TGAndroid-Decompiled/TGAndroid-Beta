package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class w6d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z6d b;

    public w6d(z6d z6dVar, byte b) {
        this.a = b;
        this.b = z6dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z6d z6dVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = z6dVar.d;
                layoutParams.x = (int) floatValue;
                cn.R3(z6dVar.c, z6dVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = z6dVar.d;
                layoutParams2.y = (int) floatValue2;
                cn.R3(z6dVar.c, z6dVar.a, layoutParams2);
                return;
        }
    }
}
