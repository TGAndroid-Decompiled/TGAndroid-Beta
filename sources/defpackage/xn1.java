package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xn1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public xn1(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        boolean z = false;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Z8 = floatValue;
                gw1Var.d9 = floatValue / f;
                View view = gw1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i2 = ChatActivityEnterView.W7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az1 az1Var = chatActivityEnterView.F0;
                if (az1Var != null) {
                    az1Var.setAlpha(1.0f - floatValue2);
                }
                xx1 xx1Var = chatActivityEnterView.N4;
                float T1 = ul.T1(1.0f, 0.6f, floatValue2);
                xx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = xx1Var.b;
                chatActivityEnterView2.h = T1;
                chatActivityEnterView2.v2();
                xx1 xx1Var2 = chatActivityEnterView.P4;
                xx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = xx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.v2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                xx1 xx1Var3 = chatActivityEnterView4.N4;
                float T12 = ul.T1(0.6f, 1.0f, floatValue3);
                xx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = xx1Var3.b;
                chatActivityEnterView5.h = T12;
                chatActivityEnterView5.v2();
                xx1 xx1Var4 = chatActivityEnterView4.P4;
                xx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = xx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.v2();
                return;
            case 3:
                ((t82) obj).Q.setTranslationY(ul.T1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 4:
                ArrayList arrayList = (ArrayList) obj;
                float floatValue4 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    View view2 = (View) arrayList.get(i3);
                    if (view2 != null) {
                        view2.setTranslationY(f * floatValue4);
                    }
                }
                return;
            case 5:
                ap4 ap4Var = (ap4) obj;
                WindowManager.LayoutParams layoutParams = ap4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ap4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                ap4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                ap4Var.v();
                return;
            case 6:
                ((qo8) obj).S.setTranslationY(ul.T1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                i49 i49Var = (i49) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float T13 = ul.T1(0.0f, f, floatValue6);
                i49Var.a.setTranslationX(T13);
                i49Var.b.setTranslationX(T13);
                ImageView imageView = i49Var.c;
                imageView.setTranslationX(T13);
                ii2 ii2Var = i49Var.f;
                if (fg6.a0) {
                    i = ul.M(32.0f);
                } else {
                    i = -ul.M(32.0f);
                }
                ii2Var.setTranslationX(i + T13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                ii2Var.setScaleX(f2);
                ii2Var.setScaleY(f2);
                ii2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                return;
            case 8:
                axc axcVar = (axc) obj;
                axcVar.getClass();
                axcVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                axcVar.a.invalidate();
                return;
            default:
                l1d l1dVar = (l1d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l1dVar.c = l1dVar.c();
                l1dVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                l1dVar.s = z;
                return;
        }
    }
}
