package defpackage;
public enum wdc extends hgc {
    public wdc() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.m('/')) {
            rdcVar.e();
            rdcVar.a(hgc.H);
            return;
        }
        rdcVar.f('<');
        rdcVar.c = hgc.e;
    }
}
