package defpackage;
public final class zm2 {
    public final an2 a;
    public final int b;
    public final int c;

    public zm2(an2 an2Var, int i, int i2) {
        this.a = an2Var;
        this.b = i;
        this.c = i2;
    }

    public final float a(float f) {
        return (f / this.a.d[this.c]) * this.b;
    }

    public final float b(float f) {
        return (f / this.a.d[this.c]) * (this.b + 1);
    }
}
