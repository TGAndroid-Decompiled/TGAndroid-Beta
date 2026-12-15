package defpackage;
public enum w5c extends a7c {
    public w5c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.k("--")) {
            k4cVar.n.s();
            k4cVar.c = a7c.i0;
        } else if (ul1Var.l("DOCTYPE")) {
            k4cVar.c = a7c.o0;
        } else if (ul1Var.k("[CDATA[")) {
            k4cVar.e();
            k4cVar.c = a7c.E0;
        } else {
            k4cVar.m(this);
            k4cVar.a(a7c.g0);
        }
    }
}
