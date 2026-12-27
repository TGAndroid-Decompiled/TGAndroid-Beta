package defpackage;
public final class z36 {
    public final int a;
    public final int b;

    public z36(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z36.class == obj.getClass()) {
            z36 z36Var = (z36) obj;
            if (this.a == z36Var.a && this.b == z36Var.b) {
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
        return ayb.j(sb, this.b, ")");
    }
}
