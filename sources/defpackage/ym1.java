package defpackage;

import java.util.Arrays;
public final class ym1 extends ey5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final ey5[] f;

    public ym1(String str, boolean z, boolean z2, String[] strArr, ey5[] ey5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = ey5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ym1.class == obj.getClass()) {
                ym1 ym1Var = (ym1) obj;
                if (this.c == ym1Var.c && this.d == ym1Var.d && this.b.equals(ym1Var.b) && Arrays.equals(this.e, ym1Var.e) && Arrays.equals(this.f, ym1Var.f)) {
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
