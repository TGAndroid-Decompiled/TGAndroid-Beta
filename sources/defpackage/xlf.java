package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class xlf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final amf b;

    public xlf(amf amfVar, byte b) {
        this.a = b;
        this.b = amfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        amf amfVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = amfVar.d;
                layoutParams.x = (int) floatValue;
                nm.S3(amfVar.c, amfVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = amfVar.d;
                layoutParams2.y = (int) floatValue2;
                nm.S3(amfVar.c, amfVar.a, layoutParams2);
                return;
        }
    }
}
