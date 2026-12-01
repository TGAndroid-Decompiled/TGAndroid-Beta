package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class yn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ho3 b;

    public yn3(ho3 ho3Var, byte b) {
        this.a = b;
        this.b = ho3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ho3 ho3Var = this.b;
        switch (b) {
            case 0:
                d dVar = ho3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.x2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ho3Var.c0 = floatValue2;
                ho3Var.f.e(floatValue2);
                return;
            default:
                ho3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu1 gu1Var = ho3Var.F0;
                if (gu1Var != null && !gu1Var.e0()) {
                    ho3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
