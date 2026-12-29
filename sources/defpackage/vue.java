package defpackage;
public enum vue extends wue {
    public vue() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        boolean j = yl1Var.j();
        rse rseVar = wue.a;
        if (j) {
            gseVar.l(this);
            gseVar.h("</");
            gseVar.c = rseVar;
        } else if (yl1Var.o()) {
            gseVar.d(false);
            gseVar.c = wue.r;
        } else if (yl1Var.m('>')) {
            gseVar.m(this);
            gseVar.a(rseVar);
        } else {
            gseVar.m(this);
            gseVar.a(wue.j0);
        }
    }
}
