package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class yh4 extends fd3 {
    public final gi4 F;

    public yh4(gi4 gi4Var) {
        this.F = gi4Var;
    }

    @Override
    public final void C(yc9 yc9Var, ed3 ed3Var) {
        super.C(yc9Var, ed3Var);
        View view = yc9Var.a;
        if (view instanceof ei4) {
            ei4 ei4Var = (ei4) view;
            if (ei4Var.x) {
                ValueAnimator valueAnimator = ei4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ei4Var.a.removeAllUpdateListeners();
                    ei4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new xh4(ei4Var, (byte) 0));
                ofFloat.addListener(new rh2(ei4Var, (byte) 23));
                ei4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(yc9 yc9Var) {
        super.f(yc9Var);
        View view = yc9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ei4) {
            ((ei4) view).a();
        }
    }

    @Override
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new dh4(this, (byte) 2));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.yc9 r23, defpackage.c59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh4.r(yc9, c59, int, int, int, int):boolean");
    }

    @Override
    public final void x(yc9 yc9Var) {
        yc9Var.a.setTranslationX(0.0f);
        View view = yc9Var.a;
        if (view instanceof ei4) {
            ((ei4) view).a();
        }
    }
}
