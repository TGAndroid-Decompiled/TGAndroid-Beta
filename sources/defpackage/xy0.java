package defpackage;
public final class xy0 implements vy0 {
    public final i18 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public xy0(hk7 hk7Var) {
        i18 i18Var = hk7Var.e;
        this.a = i18Var;
        i18Var.N(12);
        this.c = i18Var.E() & 255;
        this.b = i18Var.E();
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
        i18 i18Var = this.a;
        int i = this.c;
        if (i == 8) {
            return i18Var.A();
        }
        if (i == 16) {
            return i18Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = i18Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}
