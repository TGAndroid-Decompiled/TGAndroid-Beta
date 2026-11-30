package defpackage;

import android.animation.ObjectAnimator;
public final class w11 implements z11 {
    public long a;

    public w11(a77 a77Var) {
        this.a = a77.B0(a77Var.k);
        a77Var.e1();
    }

    public final boolean a(fl6 fl6Var) {
        if (fl6Var.b == this.a && fl5.c(fl6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        a21Var.setInOutOffset(a21Var.getMeasuredHeight());
        d52Var.accept(Float.valueOf(a21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a21Var, a21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(rt3.d);
        ofFloat.addListener(new v5(k11Var, fv0Var, false, (byte) 5));
        ofFloat.addUpdateListener(new lk(d52Var, a21Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void p(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a21Var, a21.IN_OUT_OFFSET_Y2, a21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(rt3.c);
        ofFloat.addListener(new v5(k11Var, l11Var, false, (byte) 6));
        ofFloat.addUpdateListener(new lk(gwVar, a21Var, (byte) 4));
        ofFloat.start();
    }
}
