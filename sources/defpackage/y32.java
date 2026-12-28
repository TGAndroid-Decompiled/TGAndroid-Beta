package defpackage;

import j$.util.Objects;
public final class y32 {
    public final int a;
    public final long b;

    public y32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static y32 a(Object obj) {
        if (obj instanceof ex2) {
            return new y32(2, ((ex2) obj).a);
        }
        if (obj instanceof qzc) {
            return new y32(1, ((qzc) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && y32.class == obj.getClass()) {
                y32 y32Var = (y32) obj;
                if (this.b == y32Var.b && this.a == y32Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(vs8.b(this.a), Long.valueOf(this.b));
    }
}
