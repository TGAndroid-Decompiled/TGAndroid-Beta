package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class vyc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yyc b;

    public vyc(yyc yycVar, byte b) {
        this.a = b;
        this.b = yycVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yyc yycVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = yycVar.d;
                layoutParams.x = (int) floatValue;
                bm.R3(yycVar.c, yycVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = yycVar.d;
                layoutParams2.y = (int) floatValue2;
                bm.R3(yycVar.c, yycVar.a, layoutParams2);
                return;
        }
    }
}
