package defpackage;

import java.util.Arrays;
import java.util.List;
public final class zj7 {
    public final xj7[] a;
    public final long b;

    public zj7(List list) {
        this((xj7[]) list.toArray(new xj7[0]));
    }

    public final zj7 a(xj7... xj7VarArr) {
        if (xj7VarArr.length == 0) {
            return this;
        }
        String str = gic.a;
        xj7[] xj7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(xj7VarArr2, xj7VarArr2.length + xj7VarArr.length);
        System.arraycopy(xj7VarArr, 0, copyOf, xj7VarArr2.length, xj7VarArr.length);
        return new zj7(this.b, (xj7[]) copyOf);
    }

    public final zj7 b(zj7 zj7Var) {
        if (zj7Var == null) {
            return this;
        }
        return a(zj7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zj7.class == obj.getClass()) {
            zj7 zj7Var = (zj7) obj;
            if (Arrays.equals(this.a, zj7Var.a) && this.b == zj7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return qze.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = my6.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public zj7(long j, xj7... xj7VarArr) {
        this.b = j;
        this.a = xj7VarArr;
    }

    public zj7(xj7... xj7VarArr) {
        this(-9223372036854775807L, xj7VarArr);
    }
}
