package defpackage;
public final class xt7 {
    public final hu7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final xt7 e;
    public final int f;

    public xt7(mq4 mq4Var, hu7 hu7Var, int i, int i2, int i3, xt7 xt7Var, bje bjeVar) {
        int i4;
        int i5;
        this.a = hu7Var;
        this.b = i;
        hu7 hu7Var2 = hu7.BYTE;
        if (hu7Var != hu7Var2 && xt7Var != null) {
            i4 = xt7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = xt7Var;
        boolean z = false;
        if (xt7Var != null) {
            i5 = xt7Var.f;
        } else {
            i5 = 0;
        }
        if ((hu7Var == hu7Var2 && xt7Var == null && i4 != 0) || (xt7Var != null && i4 != xt7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (xt7Var == null || hu7Var != xt7Var.a || z) ? i5 + hu7Var.a(bjeVar) + 4 : i5;
        int ordinal = hu7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) mq4Var.b).substring(i, i3 + i).getBytes(((nz3) mq4Var.c).a[i2].charset()).length << 3;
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
