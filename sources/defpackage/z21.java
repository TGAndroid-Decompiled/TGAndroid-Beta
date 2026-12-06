package defpackage;

import android.animation.ObjectAnimator;
public final class z21 implements c31 {
    public long a;

    public z21(k97 k97Var) {
        this.a = k97.B0(k97Var.k);
        k97Var.f1();
    }

    public final boolean a(nn6 nn6Var) {
        if (nn6Var.b == this.a && ln5.c(nn6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(d31 d31Var, n21 n21Var, ys0 ys0Var, o62 o62Var) {
        d31Var.setInOutOffset(d31Var.getMeasuredHeight());
        o62Var.accept(Float.valueOf(d31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d31Var, d31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(lv3.d);
        ofFloat.addListener(new v5(n21Var, ys0Var, false, (byte) 6));
        ofFloat.addUpdateListener(new zk(o62Var, d31Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void v(d31 d31Var, n21 n21Var, o21 o21Var, yw ywVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d31Var, d31.IN_OUT_OFFSET_Y2, d31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(lv3.c);
        ofFloat.addListener(new v5(n21Var, o21Var, false, (byte) 7));
        ofFloat.addUpdateListener(new zk(ywVar, d31Var, (byte) 4));
        ofFloat.start();
    }
}
