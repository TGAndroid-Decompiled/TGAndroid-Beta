package defpackage;
public abstract class xv9 {
    public final float a;
    public final float b;

    public xv9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(xv9 xv9Var, xv9 xv9Var2) {
        return phf.a(xv9Var.a, xv9Var.b, xv9Var2.a, xv9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xv9) {
            xv9 xv9Var = (xv9) obj;
            if (this.a == xv9Var.a && this.b == xv9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
