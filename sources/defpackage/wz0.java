package defpackage;
public final class wz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final r48 f;
    public final r48 g;
    public int h;
    public int i;

    public wz0(r48 r48Var, r48 r48Var2, boolean z) {
        this.g = r48Var;
        this.f = r48Var2;
        this.e = z;
        r48Var2.N(12);
        this.a = r48Var2.E();
        r48Var.N(12);
        this.i = r48Var.E();
        kte.a("first_chunk must be 1", r48Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        long C;
        int i;
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == this.a) {
            return false;
        }
        boolean z = this.e;
        r48 r48Var = this.f;
        if (z) {
            C = r48Var.G();
        } else {
            C = r48Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            r48 r48Var2 = this.g;
            this.c = r48Var2.E();
            r48Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = r48Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}
