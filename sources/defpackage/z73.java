package defpackage;
public final class z73 {
    public final y73 a;
    public final y73 b;
    public final double c;

    public z73(y73 y73Var, y73 y73Var2, double d) {
        this.a = y73Var;
        this.b = y73Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof z73) {
                z73 z73Var = (z73) obj;
                if (this.a != z73Var.a || this.b != z73Var.b || Double.compare(this.c, z73Var.c) != 0) {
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
