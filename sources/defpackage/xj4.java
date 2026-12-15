package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class xj4 extends ve3 {
    public final fk4 F;

    public xj4(fk4 fk4Var) {
        this.F = fk4Var;
    }

    @Override
    public final void C(eh9 eh9Var, ue3 ue3Var) {
        super.C(eh9Var, ue3Var);
        View view = eh9Var.a;
        if (view instanceof dk4) {
            dk4 dk4Var = (dk4) view;
            if (dk4Var.x) {
                ValueAnimator valueAnimator = dk4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    dk4Var.a.removeAllUpdateListeners();
                    dk4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wj4(dk4Var, (byte) 0));
                ofFloat.addListener(new zi2(dk4Var, (byte) 27));
                dk4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(eh9 eh9Var) {
        super.f(eh9Var);
        View view = eh9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof dk4) {
            ((dk4) view).a();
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
            ofFloat.addUpdateListener(new md4(this, (byte) 5));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.eh9 r23, defpackage.o99 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj4.r(eh9, o99, int, int, int, int):boolean");
    }

    @Override
    public final void x(eh9 eh9Var) {
        eh9Var.a.setTranslationX(0.0f);
        View view = eh9Var.a;
        if (view instanceof dk4) {
            ((dk4) view).a();
        }
    }
}
