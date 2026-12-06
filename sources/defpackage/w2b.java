package defpackage;
public final class w2b {
    public gh7 a;
    public nvb b;
    public int c;
    public int d;
    public float e;

    public final void a(gh7 gh7Var) {
        int a;
        int i;
        this.a = gh7Var;
        if (gh7Var == null) {
            this.c = svb.w0(svb.A8, this.b);
            this.d = svb.w0(svb.s8, this.b);
            this.c = qo2.f(this.e, this.c, 603979776);
            this.d = qo2.f(this.e, this.d, -1);
            return;
        }
        int c = gh7Var.c(svb.I.o());
        int d = gh7Var.d(svb.I.o());
        nvb nvbVar = this.b;
        int f = qo2.f(0.75f, d, c);
        if (ul.B(f) > 0.721f) {
            a = svb.w0(svb.v6, nvbVar);
        } else {
            a = svb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (ul.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = qo2.f(this.e, this.c, 603979776);
        this.d = qo2.f(this.e, this.d, -1);
    }
}
