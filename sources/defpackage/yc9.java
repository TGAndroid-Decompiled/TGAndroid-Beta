package defpackage;
public final class yc9 {
    public static final yc9 c = new yc9(0, false);
    public final byte a;
    public final boolean b;

    public yc9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && yc9.class == obj.getClass()) {
                yc9 yc9Var = (yc9) obj;
                if (this.a == yc9Var.a && this.b == yc9Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
