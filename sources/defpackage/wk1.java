package defpackage;

import java.util.Arrays;
public final class wk1 extends sp5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final sp5[] f;

    public wk1(String str, boolean z, boolean z2, String[] strArr, sp5[] sp5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = sp5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wk1.class == obj.getClass()) {
                wk1 wk1Var = (wk1) obj;
                if (this.c == wk1Var.c && this.d == wk1Var.d && this.b.equals(wk1Var.b) && Arrays.equals(this.e, wk1Var.e) && Arrays.equals(this.f, wk1Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
