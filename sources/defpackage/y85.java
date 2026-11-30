package defpackage;

import android.view.TextureView;
public final class y85 implements cg8 {
    public final ha5 a;

    public y85(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override
    public final TextureView D() {
        return null;
    }

    @Override
    public final void J(y57 y57Var) {
        this.a.b.invalidate();
    }

    @Override
    public final void k(y57 y57Var) {
        ha5 ha5Var = this.a;
        ha5Var.J1.L0(true);
        ha5Var.V3.f.r0(gl.M(13.0f), gl.M(13.0f), 0, 0);
        ha5Var.b.invalidate();
    }
}
