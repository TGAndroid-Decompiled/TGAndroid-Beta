package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class zha implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xja b;

    public zha(xja xjaVar, byte b) {
        this.a = b;
        this.b = xjaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xja xjaVar = this.b;
        switch (b) {
            case 0:
                xjaVar.getClass();
                xjaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                sia siaVar = xjaVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xjaVar.setTranslationY((1.0f - floatValue) * cn.M(8.0f));
                View view = xjaVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                na2 na2Var = xjaVar.r0;
                if (na2Var != null) {
                    na2Var.setAlpha(floatValue * floatValue);
                }
                siaVar.setAlpha(floatValue);
                siaVar.invalidate();
                xjaVar.invalidate();
                return;
            case 2:
                xjaVar.k();
                return;
            default:
                View view2 = xjaVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = l8c.s(l8c.u0(l8c.A8, xjaVar.d1), or2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = xjaVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                na2 na2Var2 = xjaVar.r0;
                if (na2Var2 != null) {
                    na2Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
