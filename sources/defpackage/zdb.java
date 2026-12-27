package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class zdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ceb b;

    public zdb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                cebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cebVar.d(cebVar.f0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = w50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                cebVar.E0 = y;
                FrameLayout frameLayout = cebVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(cebVar.E0);
                cebVar.invalidate();
                return;
            default:
                cebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cebVar.d(cebVar.f0);
                return;
        }
    }
}
