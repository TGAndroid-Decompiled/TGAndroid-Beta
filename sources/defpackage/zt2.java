package defpackage;
public final class zt2 extends yt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final au2 u(cl2 cl2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        au2 au2Var = new au2(s(), this.d, this.e, this.f, this.g, this.a);
        q(cl2Var, au2Var);
        return au2Var;
    }

    public final void v(double d) {
        if (d >= 0.0d) {
            this.g = d;
            return;
        }
        throw new IllegalArgumentException("precision " + d);
    }

    public final void w() {
        this.e = 0.0d;
        this.f = Double.MAX_VALUE;
    }
}
