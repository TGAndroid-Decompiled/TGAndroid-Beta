package defpackage;
public enum z0c extends s1c {
    public z0c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        nzb nzbVar = s1c.a;
        if (j) {
            czbVar.l(this);
            czbVar.j();
            czbVar.c = nzbVar;
        } else if (wk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            wk1Var.a();
        } else if (wk1Var.m('>')) {
            czbVar.j();
            czbVar.a(nzbVar);
        } else if (wk1Var.l("PUBLIC")) {
            czbVar.c = s1c.s0;
        } else if (wk1Var.l("SYSTEM")) {
            czbVar.c = s1c.y0;
        } else {
            czbVar.m(this);
            czbVar.a(s1c.D0);
        }
    }
}
