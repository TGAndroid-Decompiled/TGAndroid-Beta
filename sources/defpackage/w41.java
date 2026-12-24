package defpackage;

import android.animation.ObjectAnimator;
public final class w41 implements z41 {
    public long a;

    public w41(fi7 fi7Var) {
        this.a = fi7.E0(fi7Var.k);
        fi7Var.i1();
    }

    public final boolean a(jw6 jw6Var) {
        if (jw6Var.b == this.a && nv5.c(jw6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void g(a51 a51Var, k41 k41Var, qu0 qu0Var, o82 o82Var) {
        a51Var.setInOutOffset(a51Var.getMeasuredHeight());
        o82Var.accept(Float.valueOf(a51Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a51Var, a51.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(zz3.d);
        ofFloat.addListener(new v5((Runnable) k41Var, (Runnable) qu0Var, (byte) 6));
        ofFloat.addUpdateListener(new gm(o82Var, a51Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void p(a51 a51Var, k41 k41Var, l41 l41Var, gy gyVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a51Var, a51.IN_OUT_OFFSET_Y2, a51Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(zz3.c);
        ofFloat.addListener(new v5((Runnable) k41Var, (Runnable) l41Var, (byte) 7));
        ofFloat.addUpdateListener(new gm(gyVar, a51Var, (byte) 4));
        ofFloat.start();
    }
}
