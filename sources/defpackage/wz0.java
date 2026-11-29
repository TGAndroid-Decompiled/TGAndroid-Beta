package defpackage;
public final class wz0 implements uz0 {
    public final n08 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public wz0(ak7 ak7Var) {
        n08 n08Var = ak7Var.e;
        this.a = n08Var;
        n08Var.N(12);
        this.c = n08Var.E() & 255;
        this.b = n08Var.E();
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
        n08 n08Var = this.a;
        int i = this.c;
        if (i == 8) {
            return n08Var.A();
        }
        if (i == 16) {
            return n08Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = n08Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}
