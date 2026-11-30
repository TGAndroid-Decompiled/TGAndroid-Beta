package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Object f;

    public zl(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                gm gmVar = (gm) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmVar.lastDrawnCy = gl.S1(f4, f3, floatValue);
                gmVar.lastDrawnCx = gl.S1(f2, f, floatValue);
                return;
            case 1:
                wk1 wk1Var = (wk1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wk1Var.k = me4.A(f3, f4, floatValue2, f4);
                wk1Var.l = me4.A(f, f2, floatValue2, f2);
                wk1Var.a.a(f3, f, false);
                return;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.X7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = me4.A(f3, f4, floatValue3, f4);
                paa paaVar = chatActivityEnterView.q0;
                if (paaVar != null) {
                    paaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.B2();
                return;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vt4 vt4Var = ((jm3) ((im3) obj).b).a;
                vt4Var.d = me4.A(f3, f4, floatValue4, f4);
                vt4Var.i = me4.A(f, f2, floatValue4, f2);
                return;
            default:
                zb1 zb1Var = (zb1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yq9 yq9Var = zb1Var.a;
                yq9Var.setScaleX(gl.S1(f4, f3, floatValue5));
                yq9Var.setScaleY(gl.S1(f4, f3, floatValue5));
                yq9Var.setTranslationX(f2 * floatValue5);
                yq9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                yq9Var.setAlpha(f5);
                zb1Var.s = f5;
                zb1Var.invalidate();
                return;
        }
    }
}
