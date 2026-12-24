package defpackage;

import java.util.Arrays;
public final class ym1 extends iy5 implements xm1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final iy5[] g;

    public ym1(String str, int i, int i2, long j, long j2, iy5[] iy5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = iy5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                iy5 iy5Var = iy5VarArr[i3];
                if (iy5Var instanceof t5c) {
                    t5c t5cVar = (t5c) iy5Var;
                    b16 b16Var = t5cVar.c;
                    if (t5cVar.a.equals("TIT2") && !b16Var.isEmpty()) {
                        str2 = (String) b16Var.get(0);
                        break;
                    }
                }
                i3++;
            } else {
                str2 = null;
                break;
            }
        }
        if (str2 != null) {
            new ac6(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = iy5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ym1.class == obj.getClass()) {
                ym1 ym1Var = (ym1) obj;
                if (this.c == ym1Var.c && this.d == ym1Var.d && this.e == ym1Var.e && this.f == ym1Var.f && this.b.equals(ym1Var.b) && Arrays.equals(this.g, ym1Var.g)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
