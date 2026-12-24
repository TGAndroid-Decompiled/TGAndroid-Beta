package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wi1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public wi1(Object obj, View view, Object obj2, byte b) {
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
                aj1 aj1Var = ((xi1) obj2).n;
                int measuredHeight = aj1Var.w.getMeasuredHeight();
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
                View view2 = ((vp9) obj).a;
                if (view2 instanceof eg2) {
                    int i3 = measuredHeight2 - i2;
                    int heightWithKeyboard = (aj1Var.b0.getHeightWithKeyboard() - cn.M(48.0f)) - aj1Var.w.getTop();
                    float y = view.getY();
                    aVar3 = ((e) aj1Var).actionBar;
                    ((eg2) view).T3(i2, i3, heightWithKeyboard, 0.0f, (y + aVar3.getMeasuredHeight()) - aj1Var.b0.getBackgroundTranslationY(), aj1Var.b0.getMeasuredWidth(), aj1Var.b0.getBackgroundSizeY(), 0, 0, 0);
                } else if (view2 instanceof fo1) {
                    aVar = ((e) aj1Var).actionBar;
                    if (aVar != null && aj1Var.b0 != null) {
                        float y2 = view.getY();
                        aVar2 = ((e) aj1Var).actionBar;
                        ((fo1) view).f0((y2 + aVar2.getMeasuredHeight()) - aj1Var.b0.getBackgroundTranslationY(), aj1Var.b0.getBackgroundSizeY());
                    }
                }
                return true;
            default:
                final a52 a52Var = (a52) obj2;
                a52Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                o42 o42Var = (o42) view;
                if (a52Var.L1 == o42Var) {
                    ut0 ut0Var = (ut0) obj;
                    u72 u72Var = a52Var.l2;
                    AnimatorSet animatorSet = a52Var.s2;
                    if (animatorSet != null) {
                        a52Var.s2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = o42Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (dg9.f(13.0f, a52Var.p0(), currentItemTop) <= o42Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = u72Var.f;
                    }
                    final float f2 = u72Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    g9b g9bVar = new g9b(new tt4(0.0f));
                    g9bVar.b(new mz3() {
                        @Override
                        public final void a(g9b g9bVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            a52 a52Var2 = a52.this;
                            g42 g42Var = a52Var2.m1;
                            o42 o42Var2 = a52Var2.K1;
                            Float valueOf = Float.valueOf(f5);
                            g42Var.getClass();
                            g42Var.a(o42Var2, valueOf);
                            a52Var2.l2.b(cn.V1(f2, f, f5));
                            a52Var2.q1(a52Var2.K1, 0);
                            a52Var2.q1(a52Var2.L1, 0);
                        }
                    });
                    g9bVar.a(new y41(a52Var, ut0Var, (byte) 1));
                    h9b h9bVar = new h9b(500.0f);
                    g9bVar.m = h9bVar;
                    h9bVar.a(1.0f);
                    g9bVar.m.b(1000.0f);
                    g9bVar.h();
                    a52Var.C2 = g9bVar;
                }
                return true;
        }
    }
}
