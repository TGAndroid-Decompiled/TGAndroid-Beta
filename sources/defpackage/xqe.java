package defpackage;
public final class xqe {
    public final byte a;

    public static int a(long j, byte[] bArr, int i, int i2) {
        int i3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    byte a = vpe.a(j, bArr);
                    byte a2 = vpe.a(j + 1, bArr);
                    xqe xqeVar = mqe.a;
                    if (i > -12 || a > -65 || a2 > -65) {
                        return -1;
                    }
                    i ^= a << 8;
                    i3 = a2 << 16;
                } else {
                    wd5.i();
                    return 0;
                }
            } else {
                byte a3 = vpe.a(j, bArr);
                xqe xqeVar2 = mqe.a;
                if (i > -12 || a3 > -65) {
                    return -1;
                }
                i3 = a3 << 8;
            }
            return i ^ i3;
        }
        xqe xqeVar3 = mqe.a;
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public final boolean b(byte[] r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xqe.b(byte[], int, int):boolean");
    }
}
