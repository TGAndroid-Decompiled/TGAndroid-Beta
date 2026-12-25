package defpackage;

import java.io.EOFException;
public final class x68 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final yd8 g = new yd8(255);

    public final boolean a(vg3 vg3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        yd8 yd8Var = this.g;
        yd8Var.K(27);
        try {
            z2 = vg3Var.h(yd8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && yd8Var.C() == 1332176723) {
            if (yd8Var.A() != 0) {
                if (!z) {
                    throw be8.d("unsupported bit stream revision");
                }
            } else {
                this.a = yd8Var.A();
                this.b = yd8Var.p();
                yd8Var.r();
                yd8Var.r();
                yd8Var.r();
                ?? A = yd8Var.A();
                this.c = A;
                this.d = A + 27;
                yd8Var.K(A);
                try {
                    z3 = vg3Var.h(yd8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = yd8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.vg3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.b(vg3, long):boolean");
    }
}
