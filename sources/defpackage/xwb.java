package defpackage;
public enum xwb extends izb {
    public xwb() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.m('/')) {
            swbVar.e();
            swbVar.a(izb.E);
            return;
        }
        swbVar.f('<');
        swbVar.c = izb.e;
    }
}
