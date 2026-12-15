package defpackage;
public final class vx5 {
    public final int a;
    public final int b;

    public vx5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vx5.class == obj.getClass()) {
            vx5 vx5Var = (vx5) obj;
            if (this.a == vx5Var.a && this.b == vx5Var.b) {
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
        return qs9.k(sb, this.b, ")");
    }
}
