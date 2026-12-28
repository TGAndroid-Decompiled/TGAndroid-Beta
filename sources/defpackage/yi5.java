package defpackage;

import android.view.View;
public final class yi5 implements View.OnClickListener {
    public final byte a;
    public final jj5 b;

    public yi5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 0:
                jj5Var.b0 = null;
                jj5Var.d0.b();
                jj5Var.h.b();
                jj5Var.u0();
                jj5Var.E0();
                jj5Var.F0();
                return;
            case 1:
                jj5Var.f.r.clearFocus();
                jj5Var.f.r.requestFocus();
                nm.J3(jj5Var.f.r);
                return;
            case 2:
                jj5Var.A0();
                return;
            case 3:
                jj5Var.z0(jj5Var.w0());
                return;
            default:
                jj5Var.z0(jj5Var.w0());
                return;
        }
    }
}
