package defpackage;

import android.content.Context;
public final class xj7 extends d51 {
    public final byte m0;
    public final oy0 n0;

    public xj7(oy0 oy0Var, Context context, kqb kqbVar, byte b) {
        super(kqbVar, context, true);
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
                zj7 zj7Var = (zj7) oy0Var;
                if (zj7Var.i2 != 0.0f) {
                    z = false;
                }
                zj7Var.i2 = f;
                if (z) {
                    zj7Var.j2 = new ch2(zj7Var, (byte) 2);
                    zj7Var.a1(false);
                }
                return f;
            default:
                jec jecVar = (jec) oy0Var;
                if (jecVar.n2 != 0.0f) {
                    z = false;
                }
                jecVar.n2 = f;
                if (z) {
                    jecVar.o2 = new ch2(jecVar, (byte) 4);
                    jecVar.f1(false);
                }
                return f;
        }
    }
}
