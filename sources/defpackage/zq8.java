package defpackage;
public final class zq8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public zq8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(zq8 zq8Var) {
        return (float) Math.sqrt(Math.pow(this.c - zq8Var.c, 2.0d) + Math.pow(this.b - zq8Var.b, 2.0d) + Math.pow(this.a - zq8Var.a, 2.0d));
    }

    public final zq8 b(zq8 zq8Var) {
        return new zq8((this.a + zq8Var.a) * 0.5d, (this.b + zq8Var.b) * 0.5d, (this.c + zq8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zq8)) {
            return false;
        }
        zq8 zq8Var = (zq8) obj;
        if (this.a != zq8Var.a || this.b != zq8Var.b || this.c != zq8Var.c) {
            return false;
        }
        return true;
    }

    public zq8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
