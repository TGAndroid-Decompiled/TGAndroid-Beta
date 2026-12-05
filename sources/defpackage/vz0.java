package defpackage;
public final class vz0 implements tz0 {
    public final l48 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public vz0(jm7 jm7Var) {
        l48 l48Var = jm7Var.e;
        this.a = l48Var;
        l48Var.N(12);
        this.c = l48Var.E() & 255;
        this.b = l48Var.E();
    }

    @Override
    public final int a() {
        return -1;
    }

    @Override
    public final int b() {
        return this.b;
    }

    @Override
    public final int c() {
        l48 l48Var = this.a;
        int i = this.c;
        if (i == 8) {
            return l48Var.A();
        }
        if (i == 16) {
            return l48Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = l48Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}
