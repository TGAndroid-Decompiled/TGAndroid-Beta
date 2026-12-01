package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class x02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public x02(i12 i12Var, int i, int i2, e32 e32Var, boolean z, dw0 dw0Var) {
        this.e = i12Var;
        this.c = i;
        this.d = i2;
        this.f = e32Var;
        this.b = z;
        this.g = dw0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.g;
        int i = this.d;
        int i2 = this.c;
        boolean z = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                e32 e32Var = (e32) obj2;
                dw0 dw0Var = (dw0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = yn2.f(floatValue, i2, i);
                j22 j22Var = ((i12) obj3).e;
                x12 x12Var = j22Var.H1;
                a aVar = j22Var.g2;
                lqa lqaVar = j22Var.h2;
                if (x12Var != e32Var && j22Var.I1 != e32Var) {
                    e32Var.setCustomActionBarBackground(i);
                    e32Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                j22Var.m3 = f;
                j22Var.l3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                j22Var.J4.a(f);
                j22Var.o1();
                b12 b12Var = j22Var.e1;
                if (b12Var != null) {
                    b12Var.invalidate();
                }
                e32Var.setCustomActionBarBackground(f);
                e32Var.setCustomActionBarColorsOverride(j22Var.b1);
                j22Var.H1.invalidate();
                j22Var.y2.invalidate();
                dw0Var.b(aVar, floatValue);
                if (lqaVar != null) {
                    int a = dw0Var.a(etb.G6);
                    lqaVar.setTitleColor(a);
                    lqaVar.d0(a, false);
                    lqaVar.c0(dw0Var.a(etb.u8), false);
                    lqaVar.h0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                kz6 kz6Var = ((va9) obj3).e;
                ub9 ub9Var = (ub9) kz6Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= ub9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - ub9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                ub9Var.invalidate();
                xa9 xa9Var = (xa9) kz6Var.n;
                if (xa9Var != null) {
                    xa9Var.e();
                    return;
                }
                return;
        }
    }

    public x02(va9 va9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = va9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}
