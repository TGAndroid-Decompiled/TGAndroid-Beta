package defpackage;
public final class yt2 extends xt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final zt2 u(bl2 bl2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        zt2 zt2Var = new zt2(s(), this.d, this.e, this.f, this.g, this.a);
        q(bl2Var, zt2Var);
        return zt2Var;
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
