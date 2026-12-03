package defpackage;
public final class z0b {
    public og7 a;
    public rtb b;
    public int c;
    public int d;
    public float e;

    public final void a(og7 og7Var) {
        int a;
        int i;
        this.a = og7Var;
        if (og7Var == null) {
            this.c = wtb.v0(wtb.A8, this.b);
            this.d = wtb.v0(wtb.s8, this.b);
            this.c = lo2.f(this.e, this.c, 603979776);
            this.d = lo2.f(this.e, this.d, -1);
            return;
        }
        int c = og7Var.c(wtb.I.o());
        int d = og7Var.d(wtb.I.o());
        rtb rtbVar = this.b;
        int f = lo2.f(0.75f, d, c);
        if (ol.B(f) > 0.721f) {
            a = wtb.v0(wtb.v6, rtbVar);
        } else {
            a = wtb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (ol.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = lo2.f(this.e, this.c, 603979776);
        this.d = lo2.f(this.e, this.d, -1);
    }
}
