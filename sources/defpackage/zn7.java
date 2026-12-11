package defpackage;

import android.content.Context;
public final class zn7 extends l61 {
    public final byte m0;
    public final wz0 n0;

    public zn7(wz0 wz0Var, Context context, ewb ewbVar, byte b) {
        super(ewbVar, context, true);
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
                co7 co7Var = (co7) wz0Var;
                if (co7Var.e2 != 0.0f) {
                    z = false;
                }
                co7Var.e2 = f;
                if (z) {
                    co7Var.f2 = new si2(co7Var, (byte) 2);
                    co7Var.U0(false);
                }
                return f;
            default:
                yjc yjcVar = (yjc) wz0Var;
                if (yjcVar.j2 != 0.0f) {
                    z = false;
                }
                yjcVar.j2 = f;
                if (z) {
                    yjcVar.k2 = new si2(yjcVar, (byte) 4);
                    yjcVar.Z0(false);
                }
                return f;
        }
    }
}
