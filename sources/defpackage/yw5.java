package defpackage;
public final class yw5 {
    public final int a;
    public final int b;

    public yw5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yw5.class == obj.getClass()) {
            yw5 yw5Var = (yw5) obj;
            if (this.a == yw5Var.a && this.b == yw5Var.b) {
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
        return op9.l(sb, this.b, ")");
    }
}
