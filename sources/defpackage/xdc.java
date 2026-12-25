package defpackage;
public enum xdc extends hgc {
    public xdc() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            rdcVar.d(false);
            rdcVar.c = hgc.I;
            return;
        }
        rdcVar.h("</");
        rdcVar.c = hgc.e;
    }
}
