package defpackage;
public final class wg3 {
    public static final wg3 c = new wg3(new xk7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = hic.a;
        d = "1";
        e = "2";
    }

    public wg3(xk7 xk7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wg3) {
                wg3 wg3Var = (wg3) obj;
                if (this.a == wg3Var.a && this.b == wg3Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((16337 + this.a) * 31) + this.b) * 31;
    }
}
