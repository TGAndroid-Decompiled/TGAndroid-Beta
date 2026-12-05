package defpackage;
public final class wk7 {
    public final gl7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final wk7 e;
    public final int f;

    public wk7(bl4 bl4Var, gl7 gl7Var, int i, int i2, int i3, wk7 wk7Var, nlc nlcVar) {
        int i4;
        int i5;
        this.a = gl7Var;
        this.b = i;
        gl7 gl7Var2 = gl7.BYTE;
        if (gl7Var != gl7Var2 && wk7Var != null) {
            i4 = wk7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = wk7Var;
        boolean z = false;
        if (wk7Var != null) {
            i5 = wk7Var.f;
        } else {
            i5 = 0;
        }
        if ((gl7Var == gl7Var2 && wk7Var == null && i4 != 0) || (wk7Var != null && i4 != wk7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (wk7Var == null || gl7Var != wk7Var.a || z) ? i5 + gl7Var.a(nlcVar) + 4 : i5;
        int ordinal = gl7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) bl4Var.b).substring(i, i3 + i).getBytes(((bv3) bl4Var.c).a[i2].charset()).length << 3;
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
