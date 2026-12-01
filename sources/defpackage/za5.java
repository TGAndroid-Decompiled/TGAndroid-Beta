package defpackage;

import android.view.TextureView;
public final class za5 implements pi8 {
    public final jc5 a;

    public za5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final TextureView B() {
        return null;
    }

    @Override
    public final void c0(z77 z77Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void o(z77 z77Var) {
        jc5 jc5Var = this.a;
        jc5Var.F1.M0(true);
        jc5Var.R3.f.r0(gl.M(13.0f), gl.M(13.0f), 0, 0);
        jc5Var.b.invalidate();
    }
}
