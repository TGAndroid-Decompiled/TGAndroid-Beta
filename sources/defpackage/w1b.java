package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class w1b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z1b b;

    public w1b(z1b z1bVar, byte b) {
        this.a = b;
        this.b = z1bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z1b z1bVar = this.b;
        switch (b) {
            case 0:
                z1bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z1bVar.d(z1bVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = a10.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                z1bVar.A0 = x;
                FrameLayout frameLayout = z1bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(z1bVar.A0);
                z1bVar.invalidate();
                return;
            default:
                z1bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z1bVar.d(z1bVar.b0);
                return;
        }
    }
}
