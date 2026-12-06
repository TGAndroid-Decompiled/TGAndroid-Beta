package defpackage;

import java.io.EOFException;
public final class yx7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final r48 g = new r48(255);

    public final boolean a(hd3 hd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        r48 r48Var = this.g;
        r48Var.K(27);
        try {
            z2 = hd3Var.d(r48Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && r48Var.C() == 1332176723) {
            if (r48Var.A() != 0) {
                if (!z) {
                    throw u48.d("unsupported bit stream revision");
                }
            } else {
                this.a = r48Var.A();
                this.b = r48Var.p();
                r48Var.r();
                r48Var.r();
                r48Var.r();
                ?? A = r48Var.A();
                this.c = A;
                this.d = A + 27;
                r48Var.K(A);
                try {
                    z3 = hd3Var.d(r48Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = r48Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.hd3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx7.b(hd3, long):boolean");
    }
}
