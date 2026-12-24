package defpackage;
public final class wx8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public wx8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(wx8 wx8Var) {
        return (float) Math.sqrt(Math.pow(this.c - wx8Var.c, 2.0d) + Math.pow(this.b - wx8Var.b, 2.0d) + Math.pow(this.a - wx8Var.a, 2.0d));
    }

    public final wx8 b(wx8 wx8Var) {
        return new wx8((this.a + wx8Var.a) * 0.5d, (this.b + wx8Var.b) * 0.5d, (this.c + wx8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wx8)) {
            return false;
        }
        wx8 wx8Var = (wx8) obj;
        if (this.a != wx8Var.a || this.b != wx8Var.b || this.c != wx8Var.c) {
            return false;
        }
        return true;
    }

    public wx8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
