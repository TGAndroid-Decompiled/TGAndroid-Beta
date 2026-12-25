package defpackage;
public final class ww8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public ww8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(ww8 ww8Var) {
        return (float) Math.sqrt(Math.pow(this.c - ww8Var.c, 2.0d) + Math.pow(this.b - ww8Var.b, 2.0d) + Math.pow(this.a - ww8Var.a, 2.0d));
    }

    public final ww8 b(ww8 ww8Var) {
        return new ww8((this.a + ww8Var.a) * 0.5d, (this.b + ww8Var.b) * 0.5d, (this.c + ww8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ww8)) {
            return false;
        }
        ww8 ww8Var = (ww8) obj;
        if (this.a != ww8Var.a || this.b != ww8Var.b || this.c != ww8Var.c) {
            return false;
        }
        return true;
    }

    public ww8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
