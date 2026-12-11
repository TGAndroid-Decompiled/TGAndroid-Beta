package defpackage;
public enum w3c extends a5c {
    public w3c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.k("--")) {
            k2cVar.n.s();
            k2cVar.c = a5c.i0;
        } else if (rl1Var.l("DOCTYPE")) {
            k2cVar.c = a5c.o0;
        } else if (rl1Var.k("[CDATA[")) {
            k2cVar.e();
            k2cVar.c = a5c.E0;
        } else {
            k2cVar.m(this);
            k2cVar.a(a5c.g0);
        }
    }
}
