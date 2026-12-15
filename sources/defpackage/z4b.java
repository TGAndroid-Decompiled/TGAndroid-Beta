package defpackage;
public final class z4b {
    public xi7 a;
    public rxb b;
    public int c;
    public int d;
    public float e;

    public final void a(xi7 xi7Var) {
        int a;
        int i;
        this.a = xi7Var;
        if (xi7Var == null) {
            this.c = vxb.u0(vxb.u8, this.b);
            this.d = vxb.u0(vxb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = xi7Var.c(vxb.I.o());
        int d = xi7Var.d(vxb.I.o());
        rxb rxbVar = this.b;
        int f = hp2.f(0.75f, d, c);
        if (bm.B(f) > 0.721f) {
            a = vxb.u0(vxb.p6, rxbVar);
        } else {
            a = vxb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (bm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = hp2.f(this.e, this.c, 603979776);
        this.d = hp2.f(this.e, this.d, -1);
    }
}
