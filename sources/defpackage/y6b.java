package defpackage;
public final class y6b {
    public fk7 a;
    public k0c b;
    public int c;
    public int d;
    public float e;

    public final void a(fk7 fk7Var) {
        int a;
        int i;
        this.a = fk7Var;
        if (fk7Var == null) {
            this.c = p0c.u0(p0c.u8, this.b);
            this.d = p0c.u0(p0c.m8, this.b);
            this.c = fp2.f(this.e, this.c, 603979776);
            this.d = fp2.f(this.e, this.d, -1);
            return;
        }
        int c = fk7Var.c(p0c.I.o());
        int d = fk7Var.d(p0c.I.o());
        k0c k0cVar = this.b;
        int f = fp2.f(0.75f, d, c);
        if (bm.B(f) > 0.721f) {
            a = p0c.u0(p0c.p6, k0cVar);
        } else {
            a = p0c.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (bm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = fp2.f(this.e, this.c, 603979776);
        this.d = fp2.f(this.e, this.d, -1);
    }
}
