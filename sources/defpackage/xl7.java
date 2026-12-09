package defpackage;

import java.util.Arrays;
import java.util.List;
public final class xl7 {
    public final vl7[] a;
    public final long b;

    public xl7(List list) {
        this((vl7[]) list.toArray(new vl7[0]));
    }

    public final xl7 a(vl7... vl7VarArr) {
        if (vl7VarArr.length == 0) {
            return this;
        }
        String str = wkc.a;
        vl7[] vl7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(vl7VarArr2, vl7VarArr2.length + vl7VarArr.length);
        System.arraycopy(vl7VarArr, 0, copyOf, vl7VarArr2.length, vl7VarArr.length);
        return new xl7(this.b, (vl7[]) copyOf);
    }

    public final xl7 b(xl7 xl7Var) {
        if (xl7Var == null) {
            return this;
        }
        return a(xl7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xl7.class == obj.getClass()) {
            xl7 xl7Var = (xl7) obj;
            if (Arrays.equals(this.a, xl7Var.a) && this.b == xl7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return i2f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String n;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            n = "";
        } else {
            n = j07.n(j, ", presentationTimeUs=");
        }
        sb.append(n);
        return sb.toString();
    }

    public xl7(long j, vl7... vl7VarArr) {
        this.b = j;
        this.a = vl7VarArr;
    }

    public xl7(vl7... vl7VarArr) {
        this(-9223372036854775807L, vl7VarArr);
    }
}
