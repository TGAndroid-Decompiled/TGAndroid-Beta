package defpackage;
public final class yb3 {
    public final xb3 a;
    public final xb3 b;
    public final double c;

    public yb3(xb3 xb3Var, xb3 xb3Var2, double d) {
        this.a = xb3Var;
        this.b = xb3Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yb3) {
                yb3 yb3Var = (yb3) obj;
                if (this.a != yb3Var.a || this.b != yb3Var.b || Double.compare(this.c, yb3Var.c) != 0) {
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
