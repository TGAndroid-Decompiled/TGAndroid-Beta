package defpackage;
public final class zs2 extends ys2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final at2 u(mt2 mt2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        at2 at2Var = new at2(s(), this.d, this.e, this.f, this.g, this.a);
        q(mt2Var, at2Var);
        return at2Var;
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
