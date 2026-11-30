package defpackage;
public final class xy0 implements vy0 {
    public final b08 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public xy0(fj7 fj7Var) {
        b08 b08Var = fj7Var.e;
        this.a = b08Var;
        b08Var.N(12);
        this.c = b08Var.E() & 255;
        this.b = b08Var.E();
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
        b08 b08Var = this.a;
        int i = this.c;
        if (i == 8) {
            return b08Var.A();
        }
        if (i == 16) {
            return b08Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = b08Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}
