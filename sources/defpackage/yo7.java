package defpackage;

import android.content.Context;
public final class yo7 extends o61 {
    public final byte m0;
    public final wz0 n0;

    public yo7(wz0 wz0Var, Context context, yxb yxbVar, byte b) {
        super(yxbVar, context, true);
        this.m0 = b;
        this.n0 = wz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        wz0 wz0Var = this.n0;
        switch (b) {
            case 0:
                bp7 bp7Var = (bp7) wz0Var;
                if (bp7Var.e2 != 0.0f) {
                    z = false;
                }
                bp7Var.e2 = f;
                if (z) {
                    bp7Var.f2 = new ej2(bp7Var, (byte) 2);
                    bp7Var.U0(false);
                }
                return f;
            default:
                ylc ylcVar = (ylc) wz0Var;
                if (ylcVar.j2 != 0.0f) {
                    z = false;
                }
                ylcVar.j2 = f;
                if (z) {
                    ylcVar.k2 = new ej2(ylcVar, (byte) 4);
                    ylcVar.Z0(false);
                }
                return f;
        }
    }
}
