package defpackage;
public final class wy9 {
    public e79 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof wy9) {
            wy9 wy9Var = (wy9) obj;
            if (this.b == wy9Var.b && this.a.h == wy9Var.a.h && this.d == wy9Var.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
