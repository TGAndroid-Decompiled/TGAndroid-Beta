package defpackage;

import android.view.View;
public final class zf5 implements View.OnClickListener {
    public final byte a;
    public final lg5 b;

    public zf5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 0:
                lg5Var.Y = null;
                lg5Var.a0.b();
                lg5Var.h.b();
                lg5Var.m0();
                lg5Var.w0();
                lg5Var.x0();
                return;
            case 1:
                lg5Var.f.r.clearFocus();
                lg5Var.f.r.requestFocus();
                ol.F3(lg5Var.f.r);
                return;
            case 2:
                lg5Var.s0();
                return;
            case 3:
                lg5Var.r0(lg5Var.o0());
                return;
            default:
                lg5Var.r0(lg5Var.o0());
                return;
        }
    }
}
