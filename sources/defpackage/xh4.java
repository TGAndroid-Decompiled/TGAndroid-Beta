package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class xh4 extends fd3 {
    public final fi4 F;

    public xh4(fi4 fi4Var) {
        this.F = fi4Var;
    }

    @Override
    public final void C(zc9 zc9Var, ed3 ed3Var) {
        super.C(zc9Var, ed3Var);
        View view = zc9Var.a;
        if (view instanceof di4) {
            di4 di4Var = (di4) view;
            if (di4Var.x) {
                ValueAnimator valueAnimator = di4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    di4Var.a.removeAllUpdateListeners();
                    di4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wh4(di4Var, (byte) 0));
                ofFloat.addListener(new rh2(di4Var, (byte) 23));
                di4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(zc9 zc9Var) {
        super.f(zc9Var);
        View view = zc9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof di4) {
            ((di4) view).a();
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
            ofFloat.addUpdateListener(new ch4(this, (byte) 2));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.zc9 r23, defpackage.e59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.r(zc9, e59, int, int, int, int):boolean");
    }

    @Override
    public final void x(zc9 zc9Var) {
        zc9Var.a.setTranslationX(0.0f);
        View view = zc9Var.a;
        if (view instanceof di4) {
            ((di4) view).a();
        }
    }
}
