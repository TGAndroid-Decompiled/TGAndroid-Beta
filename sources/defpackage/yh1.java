package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class yh1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public yh1(Object obj, View view, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = view;
        this.c = obj2;
    }

    @Override
    public final boolean onPreDraw() {
        a aVar;
        a aVar2;
        a aVar3;
        final float f;
        byte b = this.a;
        int i = 0;
        boolean z = false;
        Object obj = this.c;
        View view = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                ci1 ci1Var = ((zh1) obj2).n;
                int measuredHeight = ci1Var.w.getMeasuredHeight();
                int top = view.getTop();
                view.getBottom();
                if (top < 0) {
                    i = -top;
                }
                int i2 = i;
                int measuredHeight2 = view.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i2 + measuredHeight;
                }
                View view2 = ((co9) obj).a;
                if (view2 instanceof bf2) {
                    int i3 = measuredHeight2 - i2;
                    int heightWithKeyboard = (ci1Var.b0.getHeightWithKeyboard() - cm.M(48.0f)) - ci1Var.w.getTop();
                    float y = view.getY();
                    aVar3 = ((e) ci1Var).actionBar;
                    ((bf2) view).K3(i2, i3, heightWithKeyboard, 0.0f, (y + aVar3.getMeasuredHeight()) - ci1Var.b0.getBackgroundTranslationY(), ci1Var.b0.getMeasuredWidth(), ci1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                } else if (view2 instanceof hn1) {
                    aVar = ((e) ci1Var).actionBar;
                    if (aVar != null && ci1Var.b0 != null) {
                        float y2 = view.getY();
                        aVar2 = ((e) ci1Var).actionBar;
                        ((hn1) view).g0((y2 + aVar2.getMeasuredHeight()) - ci1Var.b0.getBackgroundTranslationY(), ci1Var.b0.getBackgroundSizeY());
                    }
                }
                return true;
            default:
                final d42 d42Var = (d42) obj2;
                d42Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                r32 r32Var = (r32) view;
                if (d42Var.L1 == r32Var) {
                    us0 us0Var = (us0) obj;
                    x62 x62Var = d42Var.l2;
                    AnimatorSet animatorSet = d42Var.s2;
                    if (animatorSet != null) {
                        d42Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = r32Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (le9.g(13.0f, d42Var.p0(), currentItemTop) <= r32Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = x62Var.f;
                    }
                    final float f2 = x62Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    j7b j7bVar = new j7b(new ns4(0.0f));
                    j7bVar.b(new ey3() {
                        @Override
                        public final void a(j7b j7bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            d42 d42Var2 = d42.this;
                            j32 j32Var = d42Var2.m1;
                            r32 r32Var2 = d42Var2.K1;
                            j32Var.getClass();
                            j32Var.b(r32Var2, f5);
                            d42Var2.l2.b(cm.U1(f2, f, f5));
                            d42Var2.q1(d42Var2.K1, 0);
                            d42Var2.q1(d42Var2.L1, 0);
                        }
                    });
                    j7bVar.a(new y31(d42Var, us0Var, (byte) 1));
                    k7b k7bVar = new k7b(500.0f);
                    j7bVar.m = k7bVar;
                    k7bVar.a(1.0f);
                    j7bVar.m.b(1000.0f);
                    j7bVar.h();
                    d42Var.C2 = j7bVar;
                }
                return true;
        }
    }
}
