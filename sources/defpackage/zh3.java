package defpackage;
public final class zh3 {
    public final String a;
    public int b;
    public long c;
    public final xc7 d;
    public boolean e;
    public boolean f;
    public final ai3 g;

    public zh3(ai3 ai3Var, String str, int i, xc7 xc7Var) {
        long j;
        this.g = ai3Var;
        this.a = str;
        this.b = i;
        if (xc7Var == null) {
            j = -1;
        } else {
            j = xc7Var.d;
        }
        this.c = j;
        if (xc7Var != null && xc7Var.c()) {
            this.d = xc7Var;
        }
    }

    public final boolean a(nl nlVar) {
        xc7 xc7Var = nlVar.d;
        awd awdVar = nlVar.b;
        if (xc7Var == null) {
            if (this.b != nlVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (xc7Var.d <= j) {
                xc7 xc7Var2 = this.d;
                if (xc7Var2 != null) {
                    int i = xc7Var2.b;
                    int b = awdVar.b(xc7Var.a);
                    int b2 = awdVar.b(xc7Var2.a);
                    if (xc7Var.d >= xc7Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (xc7Var.c()) {
                                int i2 = xc7Var.b;
                                int i3 = xc7Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > xc7Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = xc7Var.e;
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

    public final boolean b(defpackage.awd r7, defpackage.awd r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh3.b(awd, awd):boolean");
    }
}
