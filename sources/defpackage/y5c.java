package defpackage;
public enum y5c extends c7c {
    public y5c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.k("--")) {
            m4cVar.n.s();
            m4cVar.c = c7c.i0;
        } else if (ul1Var.l("DOCTYPE")) {
            m4cVar.c = c7c.o0;
        } else if (ul1Var.k("[CDATA[")) {
            m4cVar.e();
            m4cVar.c = c7c.E0;
        } else {
            m4cVar.m(this);
            m4cVar.a(c7c.g0);
        }
    }
}
