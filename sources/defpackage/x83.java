package defpackage;
public final class x83 {
    public final w83 a;
    public final w83 b;
    public final double c;

    public x83(w83 w83Var, w83 w83Var2, double d) {
        this.a = w83Var;
        this.b = w83Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof x83) {
                x83 x83Var = (x83) obj;
                if (this.a != x83Var.a || this.b != x83Var.b || Double.compare(this.c, x83Var.c) != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        long doubleToLongBits = Double.doubleToLongBits(this.c);
        return ((hashCode + (this.a.hashCode() * 31)) * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.a + ", crashlytics=" + this.b + ", sessionSamplingRate=" + this.c + ')';
    }
}
