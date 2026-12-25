package defpackage;

import java.io.EOFException;
public final class w68 {
    public final x68 a = new x68();
    public final yd8 b = new yd8(0, new byte[65025]);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            x68 x68Var = this.a;
            if (i5 >= x68Var.c) {
                break;
            }
            int[] iArr = x68Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(vg3 vg3Var) {
        boolean z;
        boolean z2;
        int i;
        if (vg3Var != null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        boolean z3 = this.e;
        yd8 yd8Var = this.b;
        if (z3) {
            this.e = false;
            yd8Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            x68 x68Var = this.a;
            if (i2 < 0) {
                if (x68Var.b(vg3Var, -1L) && x68Var.a(vg3Var, true)) {
                    int i3 = x68Var.d;
                    if ((x68Var.a & 1) == 1 && yd8Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        vg3Var.i(i3, false);
                        this.c = i;
                        i2 = i;
                    } catch (EOFException unused) {
                        return false;
                    }
                }
                return false;
            }
            int a = a(i2);
            int i4 = this.c + this.d;
            if (a > 0) {
                yd8Var.c(yd8Var.c + a);
                try {
                    vg3Var.f(yd8Var.a, yd8Var.c, a, false);
                    yd8Var.M(yd8Var.c + a);
                    if (x68Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == x68Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
