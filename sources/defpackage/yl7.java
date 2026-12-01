package defpackage;

import android.content.Context;
public final class yl7 extends o51 {
    public final byte m0;
    public final zy0 n0;

    public yl7(zy0 zy0Var, Context context, vsb vsbVar, byte b) {
        super(vsbVar, context, true);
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
                am7 am7Var = (am7) zy0Var;
                if (am7Var.e2 != 0.0f) {
                    z = false;
                }
                am7Var.e2 = f;
                if (z) {
                    am7Var.f2 = new wh2(am7Var, (byte) 2);
                    am7Var.U0(false);
                }
                return f;
            default:
                sgc sgcVar = (sgc) zy0Var;
                if (sgcVar.j2 != 0.0f) {
                    z = false;
                }
                sgcVar.j2 = f;
                if (z) {
                    sgcVar.k2 = new wh2(sgcVar, (byte) 4);
                    sgcVar.Z0(false);
                }
                return f;
        }
    }
}
