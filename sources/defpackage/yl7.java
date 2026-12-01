package defpackage;

import android.content.Context;
public final class yl7 extends w7a {
    public final byte L;
    public boolean M;
    public final zy0 N;

    public yl7(zy0 zy0Var, Context context, ysb ysbVar, byte b) {
        super(context, ysbVar);
        this.L = b;
        this.N = zy0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        zy0 zy0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                bm7 bm7Var = (bm7) zy0Var;
                bm7Var.c2 = gl.M(64.0f) + getMeasuredHeight();
                bm7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = bm7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        tb9 tb9Var = bm7Var.j1;
                        d86 d86Var = new d86(bm7Var.getContext(), 2, 0.6f);
                        d86Var.a = 1;
                        d86Var.p = gl.M(36.0f);
                        tb9Var.getLayoutManager().v0(d86Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                vgc vgcVar = (vgc) zy0Var;
                vgcVar.g2 = gl.M(64.0f) + getMeasuredHeight();
                vgcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = vgcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        tb9 tb9Var2 = vgcVar.j1;
                        d86 d86Var2 = new d86(vgcVar.getContext(), 2, 0.6f);
                        d86Var2.a = 1;
                        d86Var2.p = gl.M(36.0f);
                        tb9Var2.getLayoutManager().v0(d86Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
