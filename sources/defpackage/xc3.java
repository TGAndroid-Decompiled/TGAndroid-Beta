package defpackage;

import java.util.ArrayDeque;
public final class xc3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final djc c = new djc();
    public nz3 d;
    public byte e;
    public int f;
    public long g;

    public final boolean a(defpackage.bd3 r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc3.a(bd3):boolean");
    }

    public final long b(bd3 bd3Var, int i) {
        byte[] bArr = this.a;
        bd3Var.c(bArr, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
