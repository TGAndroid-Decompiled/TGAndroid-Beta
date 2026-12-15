package defpackage;
public final class ym7 {
    public final in7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ym7 e;
    public final int f;

    public ym7(wl4 wl4Var, in7 in7Var, int i, int i2, int i3, ym7 ym7Var, koc kocVar) {
        int i4;
        int i5;
        this.a = in7Var;
        this.b = i;
        in7 in7Var2 = in7.BYTE;
        if (in7Var != in7Var2 && ym7Var != null) {
            i4 = ym7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = ym7Var;
        boolean z = false;
        if (ym7Var != null) {
            i5 = ym7Var.f;
        } else {
            i5 = 0;
        }
        if ((in7Var == in7Var2 && ym7Var == null && i4 != 0) || (ym7Var != null && i4 != ym7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (ym7Var == null || in7Var != ym7Var.a || z) ? i5 + in7Var.a(kocVar) + 4 : i5;
        int ordinal = in7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) wl4Var.b).substring(i, i3 + i).getBytes(((yv3) wl4Var.c).a[i2].charset()).length << 3;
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
