package defpackage;

import android.content.Context;
public final class zl7 extends k61 {
    public final byte p0;
    public final sz0 q0;

    public zl7(sz0 sz0Var, Context context, wue wueVar, byte b) {
        super(wueVar, context, true);
        this.p0 = b;
        this.q0 = sz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.p0;
        boolean z = true;
        sz0 sz0Var = this.q0;
        switch (b) {
            case 0:
                bm7 bm7Var = (bm7) sz0Var;
                if (bm7Var.h2 != 0.0f) {
                    z = false;
                }
                bm7Var.h2 = f;
                if (z) {
                    bm7Var.i2 = new ch2(bm7Var, (byte) 2);
                    bm7Var.V0(false);
                }
                return f;
            default:
                qif qifVar = (qif) sz0Var;
                if (qifVar.m2 != 0.0f) {
                    z = false;
                }
                qifVar.m2 = f;
                if (z) {
                    qifVar.n2 = new ch2(qifVar, (byte) 4);
                    qifVar.a1(false);
                }
                return f;
        }
    }
}
