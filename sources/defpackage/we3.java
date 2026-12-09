package defpackage;
public final class we3 {
    public final String a;
    public int b;
    public long c;
    public final n57 d;
    public boolean e;
    public boolean f;
    public final xe3 g;

    public we3(xe3 xe3Var, String str, int i, n57 n57Var) {
        long j;
        this.g = xe3Var;
        this.a = str;
        this.b = i;
        if (n57Var == null) {
            j = -1;
        } else {
            j = n57Var.d;
        }
        this.c = j;
        if (n57Var != null && n57Var.c()) {
            this.d = n57Var;
        }
    }

    public final boolean a(ok okVar) {
        n57 n57Var = okVar.d;
        o0c o0cVar = okVar.b;
        if (n57Var == null) {
            if (this.b != okVar.c) {
                return true;
            }
            return false;
        }
        long j = this.c;
        if (j != -1) {
            if (n57Var.d <= j) {
                n57 n57Var2 = this.d;
                if (n57Var2 != null) {
                    int i = n57Var2.b;
                    int b = o0cVar.b(n57Var.a);
                    int b2 = o0cVar.b(n57Var2.a);
                    if (n57Var.d >= n57Var2.d && b >= b2) {
                        if (b <= b2) {
                            if (n57Var.c()) {
                                int i2 = n57Var.b;
                                int i3 = n57Var.c;
                                if (i2 <= i) {
                                    if (i2 == i && i3 > n57Var2.c) {
                                        return true;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i4 = n57Var.e;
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

    public final boolean b(defpackage.o0c r7, defpackage.o0c r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we3.b(o0c, o0c):boolean");
    }
}
