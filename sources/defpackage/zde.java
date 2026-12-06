package defpackage;
public final class zde {
    public final byte a;

    public static int a(long j, byte[] bArr, int i, int i2) {
        int i3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    byte a = xce.a(j, bArr);
                    byte a2 = xce.a(j + 1, bArr);
                    zde zdeVar = ode.a;
                    if (i > -12 || a > -65 || a2 > -65) {
                        return -1;
                    }
                    i ^= a << 8;
                    i3 = a2 << 16;
                } else {
                    ka5.h();
                    return 0;
                }
            } else {
                byte a3 = xce.a(j, bArr);
                zde zdeVar2 = ode.a;
                if (i > -12 || a3 > -65) {
                    return -1;
                }
                i3 = a3 << 8;
            }
            return i ^ i3;
        }
        zde zdeVar3 = ode.a;
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public final boolean b(byte[] r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zde.b(byte[], int, int):boolean");
    }
}
