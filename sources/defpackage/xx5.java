package defpackage;
public final class xx5 {
    public final int a;
    public final int b;

    public xx5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xx5.class == obj.getClass()) {
            xx5 xx5Var = (xx5) obj;
            if (this.a == xx5Var.a && this.b == xx5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntSize(");
        sb.append(this.a);
        sb.append(", ");
        return ss9.k(sb, this.b, ")");
    }
}
