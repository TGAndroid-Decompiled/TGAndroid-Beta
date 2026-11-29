package defpackage;

import android.view.View;
public final class zd5 implements View.OnClickListener {
    public final byte a;
    public final le5 b;

    public zd5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 0:
                le5Var.Y = null;
                le5Var.a0.b();
                le5Var.h.b();
                le5Var.m0();
                le5Var.w0();
                le5Var.x0();
                return;
            case 1:
                le5Var.f.r.clearFocus();
                le5Var.f.r.requestFocus();
                hm.E3(le5Var.f.r);
                return;
            case 2:
                le5Var.s0();
                return;
            case 3:
                le5Var.r0(le5Var.o0());
                return;
            default:
                le5Var.r0(le5Var.o0());
                return;
        }
    }
}
