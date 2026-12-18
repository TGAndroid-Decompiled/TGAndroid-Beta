package defpackage;
public final class zcb {
    public uo7 a;
    public f6c b;
    public int c;
    public int d;
    public float e;

    public final void a(uo7 uo7Var) {
        int a;
        int i;
        this.a = uo7Var;
        if (uo7Var == null) {
            this.c = j6c.u0(j6c.u8, this.b);
            this.d = j6c.u0(j6c.m8, this.b);
            this.c = lq2.f(this.e, this.c, 603979776);
            this.d = lq2.f(this.e, this.d, -1);
            return;
        }
        int c = uo7Var.c(j6c.I.o());
        int d = uo7Var.d(j6c.I.o());
        f6c f6cVar = this.b;
        int f = lq2.f(0.75f, d, c);
        if (cm.B(f) > 0.721f) {
            a = j6c.u0(j6c.p6, f6cVar);
        } else {
            a = j6c.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (cm.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = lq2.f(this.e, this.c, 603979776);
        this.d = lq2.f(this.e, this.d, -1);
    }
}
