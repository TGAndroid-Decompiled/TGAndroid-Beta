package defpackage;
public enum xse extends wue {
    public xse() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            gseVar.e();
            gseVar.h.append(yl1Var.i());
            gseVar.h("<" + yl1Var.i());
            gseVar.a(wue.U);
        } else if (yl1Var.m('/')) {
            gseVar.e();
            gseVar.a(wue.S);
        } else {
            gseVar.f('<');
            gseVar.c = wue.O;
        }
    }
}
