package defpackage;

import java.util.Arrays;
public final class zk1 extends gq5 implements yk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final gq5[] g;

    public zk1(String str, int i, int i2, long j, long j2, gq5[] gq5VarArr) {
        super("CHAP");
        boolean z;
        String str2;
        if (i <= i2) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = gq5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                gq5 gq5Var = gq5VarArr[i3];
                if (gq5Var instanceof btb) {
                    btb btbVar = (btb) gq5Var;
                    ys5 ys5Var = btbVar.c;
                    if (btbVar.a.equals("TIT2") && !ys5Var.isEmpty()) {
                        str2 = (String) ys5Var.get(0);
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
            new j36(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = gq5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zk1.class == obj.getClass()) {
                zk1 zk1Var = (zk1) obj;
                if (this.c == zk1Var.c && this.d == zk1Var.d && this.e == zk1Var.e && this.f == zk1Var.f && this.b.equals(zk1Var.b) && Arrays.equals(this.g, zk1Var.g)) {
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
