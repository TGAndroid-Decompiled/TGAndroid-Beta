package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zg1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final View b;
    public final Object c;
    public final Object d;

    public zg1(Object obj, View view, Object obj2, byte b) {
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
                dh1 dh1Var = ((ah1) obj2).n;
                int measuredHeight = dh1Var.w.getMeasuredHeight();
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
                View view2 = ((ef9) obj).a;
                if (view2 instanceof qd2) {
                    int i3 = measuredHeight2 - i2;
                    int heightWithKeyboard = (dh1Var.Y.getHeightWithKeyboard() - ul.M(48.0f)) - dh1Var.w.getTop();
                    float y = view.getY();
                    aVar3 = ((e) dh1Var).actionBar;
                    ((qd2) view).B3(i2, i3, heightWithKeyboard, 0.0f, (y + aVar3.getMeasuredHeight()) - dh1Var.Y.getBackgroundTranslationY(), dh1Var.Y.getMeasuredWidth(), dh1Var.Y.getBackgroundSizeY(), 0, 0, 0);
                } else if (view2 instanceof km1) {
                    aVar = ((e) dh1Var).actionBar;
                    if (aVar != null && dh1Var.Y != null) {
                        float y2 = view.getY();
                        aVar2 = ((e) dh1Var).actionBar;
                        ((km1) view).j0((y2 + aVar2.getMeasuredHeight()) - dh1Var.Y.getBackgroundTranslationY(), dh1Var.Y.getBackgroundSizeY());
                    }
                }
                return true;
            default:
                final b32 b32Var = (b32) obj2;
                b32Var.d.getViewTreeObserver().removeOnPreDrawListener(this);
                p22 p22Var = (p22) view;
                if (b32Var.I1 == p22Var) {
                    yr0 yr0Var = (yr0) obj;
                    v52 v52Var = b32Var.i2;
                    AnimatorSet animatorSet = b32Var.p2;
                    if (animatorSet != null) {
                        b32Var.p2 = null;
                        animatorSet.cancel();
                    }
                    int currentItemTop = p22Var.getCurrentItemTop();
                    if (currentItemTop != Integer.MAX_VALUE) {
                        if (to9.f(13.0f, b32Var.q0(), currentItemTop) <= p22Var.getButtonsHideOffset()) {
                            z = true;
                        }
                    } else {
                        z = v52Var.f;
                    }
                    final float f2 = v52Var.d;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    jxa jxaVar = new jxa(new ao4(0.0f));
                    jxaVar.b(new yu3() {
                        @Override
                        public final void a(jxa jxaVar2, float f3, float f4) {
                            float f5 = f3 / 500.0f;
                            b32 b32Var2 = b32.this;
                            h22 h22Var = b32Var2.j1;
                            p22 p22Var2 = b32Var2.H1;
                            h22Var.getClass();
                            h22Var.b(p22Var2, f5);
                            b32Var2.i2.b(ul.T1(f2, f, f5));
                            b32Var2.q1(b32Var2.H1, 0);
                            b32Var2.q1(b32Var2.I1, 0);
                        }
                    });
                    jxaVar.a(new b31(b32Var, yr0Var, (byte) 1));
                    kxa kxaVar = new kxa(500.0f);
                    jxaVar.m = kxaVar;
                    kxaVar.a(1.0f);
                    jxaVar.m.b(1000.0f);
                    jxaVar.h();
                    b32Var.z2 = jxaVar;
                }
                return true;
        }
    }
}
