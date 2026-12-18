package defpackage;

import android.content.Context;
public final class wu7 extends f71 {
    public final byte p0;
    public final k01 q0;

    public wu7(k01 k01Var, Context context, f6c f6cVar, byte b) {
        super(f6cVar, context, true);
        this.p0 = b;
        this.q0 = k01Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.p0;
        boolean z = true;
        k01 k01Var = this.q0;
        switch (b) {
            case 0:
                zu7 zu7Var = (zu7) k01Var;
                if (zu7Var.h2 != 0.0f) {
                    z = false;
                }
                zu7Var.h2 = f;
                if (z) {
                    zu7Var.i2 = new hk2(zu7Var, (byte) 2);
                    zu7Var.U0(false);
                }
                return f;
            default:
                tuc tucVar = (tuc) k01Var;
                if (tucVar.m2 != 0.0f) {
                    z = false;
                }
                tucVar.m2 = f;
                if (z) {
                    tucVar.n2 = new hk2(tucVar, (byte) 4);
                    tucVar.Z0(false);
                }
                return f;
        }
    }
}
