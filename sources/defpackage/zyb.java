package defpackage;

import java.nio.ByteBuffer;
public final class zyb extends cg0 {
    public final byte i;

    public zyb(byte b) {
        this.i = b;
    }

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
    public final void d(java.nio.ByteBuffer r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyb.d(java.nio.ByteBuffer):void");
    }

    @Override
    public final j30 h(j30 j30Var) {
        switch (this.i) {
            case 0:
                int i = j30Var.c;
                if (hic.N(i)) {
                    if (i != 4) {
                        return new j30(j30Var.a, j30Var.b, 4);
                    }
                    return j30.e;
                }
                throw new m30(j30Var);
            default:
                int i2 = j30Var.c;
                if (hic.N(i2)) {
                    if (i2 != 2) {
                        return new j30(j30Var.a, j30Var.b, 2);
                    }
                    return j30.e;
                }
                throw new m30(j30Var);
        }
    }
}
