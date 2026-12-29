package defpackage;
public final class zn7 {
    public final jo7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final zn7 e;
    public final int f;

    public zn7(tm4 tm4Var, jo7 jo7Var, int i, int i2, int i3, zn7 zn7Var, fdf fdfVar) {
        int i4;
        int i5;
        this.a = jo7Var;
        this.b = i;
        jo7 jo7Var2 = jo7.BYTE;
        if (jo7Var != jo7Var2 && zn7Var != null) {
            i4 = zn7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = zn7Var;
        boolean z = false;
        if (zn7Var != null) {
            i5 = zn7Var.f;
        } else {
            i5 = 0;
        }
        if ((jo7Var == jo7Var2 && zn7Var == null && i4 != 0) || (zn7Var != null && i4 != zn7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (zn7Var == null || jo7Var != zn7Var.a || z) ? i5 + jo7Var.a(fdfVar) + 4 : i5;
        int ordinal = jo7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) tm4Var.c).substring(i, i3 + i).getBytes(((nw3) tm4Var.d).a[i2].charset()).length << 3;
                    if (z) {
                        i5 += 12;
                    }
                }
            } else {
                i5 += i3 != 1 ? 11 : 6;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    i6 = 7;
                } else {
                    i6 = 10;
                }
            }
            i5 += i6;
        }
        this.f = i5;
    }
}
