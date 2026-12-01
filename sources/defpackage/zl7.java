package defpackage;

import android.content.Context;
public final class zl7 extends o51 {
    public final byte m0;
    public final zy0 n0;

    public zl7(zy0 zy0Var, Context context, ysb ysbVar, byte b) {
        super(ysbVar, context, true);
        this.m0 = b;
        this.n0 = zy0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        zy0 zy0Var = this.n0;
        switch (b) {
            case 0:
                bm7 bm7Var = (bm7) zy0Var;
                if (bm7Var.e2 != 0.0f) {
                    z = false;
                }
                bm7Var.e2 = f;
                if (z) {
                    bm7Var.f2 = new wh2(bm7Var, (byte) 2);
                    bm7Var.U0(false);
                }
                return f;
            default:
                vgc vgcVar = (vgc) zy0Var;
                if (vgcVar.j2 != 0.0f) {
                    z = false;
                }
                vgcVar.j2 = f;
                if (z) {
                    vgcVar.k2 = new wh2(vgcVar, (byte) 4);
                    vgcVar.Z0(false);
                }
                return f;
        }
    }
}
