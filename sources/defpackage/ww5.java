package defpackage;
public final class ww5 {
    public final int a;
    public final int b;

    public ww5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ww5.class == obj.getClass()) {
            ww5 ww5Var = (ww5) obj;
            if (this.a == ww5Var.a && this.b == ww5Var.b) {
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
        return gp9.l(sb, this.b, ")");
    }
}
