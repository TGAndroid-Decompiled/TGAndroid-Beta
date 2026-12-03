package defpackage;
public enum x1c extends q2c {
    public x1c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        boolean j = kl1Var.j();
        l0c l0cVar = q2c.a;
        if (j) {
            a0cVar.l(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else if (kl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            kl1Var.a();
        } else if (kl1Var.m('>')) {
            a0cVar.j();
            a0cVar.a(l0cVar);
        } else if (kl1Var.l("PUBLIC")) {
            a0cVar.c = q2c.s0;
        } else if (kl1Var.l("SYSTEM")) {
            a0cVar.c = q2c.y0;
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.D0);
        }
    }
}
