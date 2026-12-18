package defpackage;

import java.nio.ByteBuffer;
public final class wbc extends yg0 {
    public final byte i;

    public static void m(int i, ByteBuffer byteBuffer) {
        int floatToIntBits;
        float f = (float) (i * 4.656612875245797E-10d);
        if (Float.isNaN(f)) {
            floatToIntBits = 0;
        } else {
            floatToIntBits = Float.floatToIntBits(f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override
    public final c40 a(c40 c40Var) {
        switch (this.i) {
            case 0:
                int i = c40Var.c;
                if (ovc.P(i)) {
                    if (i != 4) {
                        return new c40(c40Var.a, c40Var.b, 4);
                    }
                    return c40.e;
                }
                throw new f40(c40Var);
            default:
                int i2 = c40Var.c;
                if (ovc.P(i2)) {
                    if (i2 != 2) {
                        return new c40(c40Var.a, c40Var.b, 2);
                    }
                    return c40.e;
                }
                throw new f40(c40Var);
        }
    }

    @Override
    public final void f(java.nio.ByteBuffer r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbc.f(java.nio.ByteBuffer):void");
    }
}
