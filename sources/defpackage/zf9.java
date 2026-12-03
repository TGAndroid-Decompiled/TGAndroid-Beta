package defpackage;
public final class zf9 {
    public static final zf9 c = new zf9(0, false);
    public final byte a;
    public final boolean b;

    public zf9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zf9.class == obj.getClass()) {
                zf9 zf9Var = (zf9) obj;
                if (this.a == zf9Var.a && this.b == zf9Var.b) {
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
