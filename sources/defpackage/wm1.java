package defpackage;

import java.util.Arrays;
public final class wm1 extends ey5 implements vm1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final ey5[] g;

    public wm1(String str, int i, int i2, long j, long j2, ey5[] ey5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = ey5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                ey5 ey5Var = ey5VarArr[i3];
                if (ey5Var instanceof n4c) {
                    n4c n4cVar = (n4c) ey5Var;
                    x06 x06Var = n4cVar.c;
                    if (n4cVar.a.equals("TIT2") && !x06Var.isEmpty()) {
                        str2 = (String) x06Var.get(0);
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
            new xb6(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = ey5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wm1.class == obj.getClass()) {
                wm1 wm1Var = (wm1) obj;
                if (this.c == wm1Var.c && this.d == wm1Var.d && this.e == wm1Var.e && this.f == wm1Var.f && this.b.equals(wm1Var.b) && Arrays.equals(this.g, wm1Var.g)) {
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
