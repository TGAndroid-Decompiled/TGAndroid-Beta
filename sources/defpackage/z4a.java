package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class z4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x6a b;

    public z4a(x6a x6aVar, byte b) {
        this.a = b;
        this.b = x6aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x6a x6aVar = this.b;
        switch (b) {
            case 0:
                x6aVar.getClass();
                x6aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                r5a r5aVar = x6aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x6aVar.setTranslationY((1.0f - floatValue) * ol.M(8.0f));
                View view = x6aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                h82 h82Var = x6aVar.o0;
                if (h82Var != null) {
                    h82Var.setAlpha(floatValue * floatValue);
                }
                r5aVar.setAlpha(floatValue);
                r5aVar.invalidate();
                x6aVar.invalidate();
                return;
            case 2:
                x6aVar.l();
                return;
            default:
                View view2 = x6aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = wtb.v(wtb.v0(wtb.G8, x6aVar.a1), lo2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = x6aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                h82 h82Var2 = x6aVar.o0;
                if (h82Var2 != null) {
                    h82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
