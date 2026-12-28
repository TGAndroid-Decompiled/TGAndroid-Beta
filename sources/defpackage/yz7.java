package defpackage;

import java.io.EOFException;
public final class yz7 {
    public final zz7 a = new zz7();
    public final z68 b = new z68(0, new byte[65025]);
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
            zz7 zz7Var = this.a;
            if (i5 >= zz7Var.c) {
                break;
            }
            int[] iArr = zz7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(sd3 sd3Var) {
        boolean z;
        boolean z2;
        int i;
        if (sd3Var != null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        boolean z3 = this.e;
        z68 z68Var = this.b;
        if (z3) {
            this.e = false;
            z68Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            zz7 zz7Var = this.a;
            if (i2 < 0) {
                if (zz7Var.b(sd3Var, -1L) && zz7Var.a(sd3Var, true)) {
                    int i3 = zz7Var.d;
                    if ((zz7Var.a & 1) == 1 && z68Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        sd3Var.h(i3, false);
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
                z68Var.c(z68Var.c + a);
                try {
                    sd3Var.g(z68Var.a, z68Var.c, a, false);
                    z68Var.M(z68Var.c + a);
                    if (zz7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == zz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
