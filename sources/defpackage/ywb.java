package defpackage;
public enum ywb extends izb {
    public ywb() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            swbVar.d(false);
            swbVar.c = izb.F;
            return;
        }
        swbVar.h("</");
        swbVar.c = izb.e;
    }
}
