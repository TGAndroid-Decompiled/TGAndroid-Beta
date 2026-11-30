package defpackage;
public final class yc3 {
    public final String a;
    public int b;
    public long c;
    public final a27 d;
    public boolean e;
    public boolean f;
    public final zc3 g;

    public yc3(zc3 zc3Var, String str, int i, a27 a27Var) {
        long j;
        this.g = zc3Var;
        this.a = str;
        this.b = i;
        if (a27Var == null) {
            j = -1;
        } else {
            j = a27Var.d;
        }
        this.c = j;
        if (a27Var != null && a27Var.c()) {
            this.d = a27Var;
        }
    }

    public final boolean a(uj ujVar) {
        a27 a27Var = ujVar.d;
        xvb xvbVar = ujVar.b;
        if (a27Var == null) {
            if (this.b != ujVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (a27Var.d <= j) {
                a27 a27Var2 = this.d;
                if (a27Var2 != null) {
                    int i = a27Var2.b;
                    int b = xvbVar.b(a27Var.a);
                    int b2 = xvbVar.b(a27Var2.a);
                    if (a27Var.d >= a27Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (a27Var.c()) {
                                int i2 = a27Var.b;
                                int i3 = a27Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > a27Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = a27Var.e;
                            if (i4 == -1 || i4 > i) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean b(defpackage.xvb r7, defpackage.xvb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc3.b(xvb, xvb):boolean");
    }
}
