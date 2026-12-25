package defpackage;
public final class wb3 {
    public final vb3 a;
    public final vb3 b;
    public final double c;

    public wb3(vb3 vb3Var, vb3 vb3Var2, double d) {
        this.a = vb3Var;
        this.b = vb3Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wb3) {
                wb3 wb3Var = (wb3) obj;
                if (this.a != wb3Var.a || this.b != wb3Var.b || Double.compare(this.c, wb3Var.c) != 0) {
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
