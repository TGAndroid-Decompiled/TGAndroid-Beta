package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yn1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final Object c;

    public yn1(Object obj, float f, byte b) {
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
                int i2 = ChatActivityEnterView.U7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az1 az1Var = chatActivityEnterView.F0;
                if (az1Var != null) {
                    az1Var.setAlpha(1.0f - floatValue2);
                }
                yx1 yx1Var = chatActivityEnterView.N4;
                float U1 = bm.U1(1.0f, 0.6f, floatValue2);
                yx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = yx1Var.b;
                chatActivityEnterView2.h = U1;
                chatActivityEnterView2.v2();
                yx1 yx1Var2 = chatActivityEnterView.P4;
                yx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = yx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.v2();
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                yx1 yx1Var3 = chatActivityEnterView4.N4;
                float U12 = bm.U1(0.6f, 1.0f, floatValue3);
                yx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = yx1Var3.b;
                chatActivityEnterView5.h = U12;
                chatActivityEnterView5.v2();
                yx1 yx1Var4 = chatActivityEnterView4.P4;
                yx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = yx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.v2();
                return;
            case 3:
                ((v82) obj).Q.setTranslationY(bm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                up4 up4Var = (up4) obj;
                WindowManager.LayoutParams layoutParams = up4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                up4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                up4Var.v();
                return;
            case 6:
                ((tq8) obj).S.setTranslationY(bm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                p69 p69Var = (p69) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float U13 = bm.U1(0.0f, f, floatValue6);
                p69Var.a.setTranslationX(U13);
                p69Var.b.setTranslationX(U13);
                ImageView imageView = p69Var.c;
                imageView.setTranslationX(U13);
                yi2 yi2Var = p69Var.f;
                if (ki6.a0) {
                    i = bm.M(32.0f);
                } else {
                    i = -bm.M(32.0f);
                }
                yi2Var.setTranslationX(i + U13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                yi2Var.setScaleX(f2);
                yi2Var.setScaleY(f2);
                yi2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                return;
            case 8:
                qzc qzcVar = (qzc) obj;
                qzcVar.getClass();
                qzcVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                qzcVar.a.invalidate();
                return;
            default:
                d4d d4dVar = (d4d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d4dVar.c = d4dVar.c();
                d4dVar.d = f * floatValue7;
                if (floatValue7 > 0.0f) {
                    z = true;
                }
                d4dVar.s = z;
                return;
        }
    }
}
