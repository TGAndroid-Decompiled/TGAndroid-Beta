package defpackage;
public abstract class yl9 {
    public final float a;
    public final float b;

    public yl9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(yl9 yl9Var, yl9 yl9Var2) {
        return e2f.a(yl9Var.a, yl9Var.b, yl9Var2.a, yl9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yl9) {
            yl9 yl9Var = (yl9) obj;
            if (this.a == yl9Var.a && this.b == yl9Var.b) {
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
