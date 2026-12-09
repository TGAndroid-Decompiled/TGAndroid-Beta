package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class xk4 extends je3 {
    @Override
    public final void D(ig9 ig9Var) {
        View view = ig9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ig9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new k22(this, ig9Var, animate, view, (byte) 3)).start();
    }

    @Override
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override
    public final long L() {
        return 0L;
    }

    @Override
    public final long h() {
        return 220L;
    }

    @Override
    public final long j() {
        return 220L;
    }

    @Override
    public final void p(ig9 ig9Var) {
        super.p(ig9Var);
        View view = ig9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
