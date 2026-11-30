package defpackage;
public final class vxa {
    public sd7 a;
    public kqb b;
    public int c;
    public int d;
    public float e;

    public final void a(sd7 sd7Var) {
        int a;
        int i;
        this.a = sd7Var;
        if (sd7Var == null) {
            this.c = pqb.v0(pqb.A8, this.b);
            this.d = pqb.v0(pqb.s8, this.b);
            this.c = en2.f(this.e, this.c, 603979776);
            this.d = en2.f(this.e, this.d, -1);
            return;
        }
        int c = sd7Var.c(pqb.I.o());
        int d = sd7Var.d(pqb.I.o());
        kqb kqbVar = this.b;
        int f = en2.f(0.75f, d, c);
        if (gl.B(f) > 0.721f) {
            a = pqb.v0(pqb.v6, kqbVar);
        } else {
            a = pqb.a(0.08f, -0.08f, f);
        }
        this.c = a;
        if (gl.B(a) > 0.721f) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d = i;
        this.c = en2.f(this.e, this.c, 603979776);
        this.d = en2.f(this.e, this.d, -1);
    }
}
