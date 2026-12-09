package defpackage;
public final class wo8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public wo8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(wo8 wo8Var) {
        return (float) Math.sqrt(Math.pow(this.c - wo8Var.c, 2.0d) + Math.pow(this.b - wo8Var.b, 2.0d) + Math.pow(this.a - wo8Var.a, 2.0d));
    }

    public final wo8 b(wo8 wo8Var) {
        return new wo8((this.a + wo8Var.a) * 0.5d, (this.b + wo8Var.b) * 0.5d, (this.c + wo8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wo8)) {
            return false;
        }
        wo8 wo8Var = (wo8) obj;
        if (this.a != wo8Var.a || this.b != wo8Var.b || this.c != wo8Var.c) {
            return false;
        }
        return true;
    }

    public wo8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
