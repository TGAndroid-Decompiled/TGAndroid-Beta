package defpackage;
public enum wzb extends p0c {
    public wzb() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        boolean j = kk1Var.j();
        kyb kybVar = p0c.a;
        if (j) {
            zxbVar.l(this);
            zxbVar.j();
            zxbVar.c = kybVar;
        } else if (kk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            kk1Var.a();
        } else if (kk1Var.m('>')) {
            zxbVar.j();
            zxbVar.a(kybVar);
        } else if (kk1Var.l("PUBLIC")) {
            zxbVar.c = p0c.s0;
        } else if (kk1Var.l("SYSTEM")) {
            zxbVar.c = p0c.y0;
        } else {
            zxbVar.m(this);
            zxbVar.a(p0c.D0);
        }
    }
}
