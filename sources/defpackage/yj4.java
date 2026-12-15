package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class yj4 extends ve3 {
    public final gk4 F;

    public yj4(gk4 gk4Var) {
        this.F = gk4Var;
    }

    @Override
    public final void C(hh9 hh9Var, ue3 ue3Var) {
        super.C(hh9Var, ue3Var);
        View view = hh9Var.a;
        if (view instanceof ek4) {
            ek4 ek4Var = (ek4) view;
            if (ek4Var.x) {
                ValueAnimator valueAnimator = ek4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ek4Var.a.removeAllUpdateListeners();
                    ek4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new xj4(ek4Var, (byte) 0));
                ofFloat.addListener(new zi2(ek4Var, (byte) 27));
                ek4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(hh9 hh9Var) {
        super.f(hh9Var);
        View view = hh9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ek4) {
            ((ek4) view).a();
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
            ofFloat.addUpdateListener(new nd4(this, (byte) 5));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.hh9 r23, defpackage.r99 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj4.r(hh9, r99, int, int, int, int):boolean");
    }

    @Override
    public final void x(hh9 hh9Var) {
        hh9Var.a.setTranslationX(0.0f);
        View view = hh9Var.a;
        if (view instanceof ek4) {
            ((ek4) view).a();
        }
    }
}
