package defpackage;

import android.content.Context;
public final class zo7 extends o61 {
    public final byte m0;
    public final wz0 n0;

    public zo7(wz0 wz0Var, Context context, ayb aybVar, byte b) {
        super(aybVar, context, true);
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
                cp7 cp7Var = (cp7) wz0Var;
                if (cp7Var.e2 != 0.0f) {
                    z = false;
                }
                cp7Var.e2 = f;
                if (z) {
                    cp7Var.f2 = new ej2(cp7Var, (byte) 2);
                    cp7Var.U0(false);
                }
                return f;
            default:
                amc amcVar = (amc) wz0Var;
                if (amcVar.j2 != 0.0f) {
                    z = false;
                }
                amcVar.j2 = f;
                if (z) {
                    amcVar.k2 = new ej2(amcVar, (byte) 4);
                    amcVar.Z0(false);
                }
                return f;
        }
    }
}
