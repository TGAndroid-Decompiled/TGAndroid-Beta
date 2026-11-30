package defpackage;

import android.content.Context;
public final class zk7 extends d51 {
    public final byte m0;
    public final oy0 n0;

    public zk7(oy0 oy0Var, Context context, trb trbVar, byte b) {
        super(trbVar, context, true);
        this.m0 = b;
        this.n0 = oy0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        oy0 oy0Var = this.n0;
        switch (b) {
            case 0:
                bl7 bl7Var = (bl7) oy0Var;
                if (bl7Var.i2 != 0.0f) {
                    z = false;
                }
                bl7Var.i2 = f;
                if (z) {
                    bl7Var.j2 = new dh2(bl7Var, (byte) 2);
                    bl7Var.a1(false);
                }
                return f;
            default:
                qfc qfcVar = (qfc) oy0Var;
                if (qfcVar.n2 != 0.0f) {
                    z = false;
                }
                qfcVar.n2 = f;
                if (z) {
                    qfcVar.o2 = new dh2(qfcVar, (byte) 4);
                    qfcVar.f1(false);
                }
                return f;
        }
    }
}
