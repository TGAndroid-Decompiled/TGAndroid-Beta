package defpackage;
public abstract class xu9 {
    public final float a;
    public final float b;

    public xu9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(xu9 xu9Var, xu9 xu9Var2) {
        return hgf.a(xu9Var.a, xu9Var.b, xu9Var2.a, xu9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xu9) {
            xu9 xu9Var = (xu9) obj;
            if (this.a == xu9Var.a && this.b == xu9Var.b) {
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
