package defpackage;

import java.io.EOFException;
public final class xx7 {
    public final yx7 a = new yx7();
    public final r48 b = new r48(0, new byte[65025]);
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
            yx7 yx7Var = this.a;
            if (i5 >= yx7Var.c) {
                break;
            }
            int[] iArr = yx7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(hd3 hd3Var) {
        boolean z;
        boolean z2;
        int i;
        if (hd3Var != null) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        boolean z3 = this.e;
        r48 r48Var = this.b;
        if (z3) {
            this.e = false;
            r48Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            yx7 yx7Var = this.a;
            if (i2 < 0) {
                if (yx7Var.b(hd3Var, -1L) && yx7Var.a(hd3Var, true)) {
                    int i3 = yx7Var.d;
                    if ((yx7Var.a & 1) == 1 && r48Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        hd3Var.l(i3, false);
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
                r48Var.c(r48Var.c + a);
                try {
                    hd3Var.c(r48Var.a, r48Var.c, a, false);
                    r48Var.M(r48Var.c + a);
                    if (yx7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == yx7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
