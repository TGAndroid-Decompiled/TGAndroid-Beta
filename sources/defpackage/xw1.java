package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class xw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public xw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = 1.0f;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView.G5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.p();
                return;
            case 1:
                int i2 = ChatActivityEnterView.W7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.O1 = floatValue;
                tb2 F0 = chatActivityEnterView.F0();
                if (F0 != null) {
                    F0.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                yx1 yx1Var = chatActivityEnterView.f1;
                if (yx1Var != null) {
                    yx1Var.invalidate();
                    return;
                }
                return;
            case 2:
                int i3 = ChatActivityEnterView.W7;
                jy1 jy1Var = chatActivityEnterView.y2;
                if (jy1Var != null) {
                    jy1Var.setTranslationX(jy1Var.a);
                    return;
                }
                return;
            case 3:
                int i4 = ChatActivityEnterView.W7;
                chatActivityEnterView.b2.invalidate();
                return;
            case 4:
                int i5 = ChatActivityEnterView.W7;
                chatActivityEnterView.b2.invalidate();
                return;
            case 5:
                int i6 = ChatActivityEnterView.W7;
                chatActivityEnterView.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    tz1Var.Z();
                    return;
                }
                return;
            case 6:
                int i7 = ChatActivityEnterView.W7;
                chatActivityEnterView.y2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                int i8 = ChatActivityEnterView.W7;
                jy1 jy1Var2 = chatActivityEnterView.y2;
                if (jy1Var2 != null) {
                    jy1Var2.setTranslationX(jy1Var2.a);
                    return;
                }
                return;
            case 8:
                int i9 = ChatActivityEnterView.W7;
                chatActivityEnterView.T6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar = chatActivityEnterView.D2;
                if (lVar != null) {
                    lVar.invalidate();
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 9:
                int i10 = ChatActivityEnterView.W7;
                chatActivityEnterView.C2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.d1) {
                    wc9 wc9Var = chatActivityEnterView.i1;
                    if (!chatActivityEnterView.J1) {
                        f = chatActivityEnterView.C2.getTransformToSeekbarProgressStep3();
                    }
                    wc9Var.setAlpha(f);
                    chatActivityEnterView.i1.invalidate();
                }
                chatActivityEnterView.X0();
                return;
            case 10:
                int i11 = ChatActivityEnterView.W7;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.l2.setScaleX(ul.T1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setScaleY(ul.T1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setAlpha(floatValue2);
                return;
            case 11:
                int i12 = ChatActivityEnterView.W7;
                chatActivityEnterView.v(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                int i13 = ChatActivityEnterView.W7;
                chatActivityEnterView.B7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.q2();
                return;
        }
    }
}
