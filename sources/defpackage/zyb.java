package defpackage;
public enum zyb extends szb {
    public zyb() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        boolean j = il1Var.j();
        nxb nxbVar = szb.a;
        if (j) {
            cxbVar.l(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
        } else if (il1Var.n('\t', '\n', '\r', '\f', ' ')) {
            il1Var.a();
        } else if (il1Var.m('>')) {
            cxbVar.j();
            cxbVar.a(nxbVar);
        } else if (il1Var.l("PUBLIC")) {
            cxbVar.c = szb.s0;
        } else if (il1Var.l("SYSTEM")) {
            cxbVar.c = szb.y0;
        } else {
            cxbVar.m(this);
            cxbVar.a(szb.D0);
        }
    }
}
