package defpackage;
public enum zdc extends hgc {
    public zdc() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        if (d != '!') {
            if (d != '/') {
                rdcVar.h("<");
                mn1Var.q();
                rdcVar.c = hgc.f;
                return;
            }
            rdcVar.e();
            rdcVar.c = hgc.K;
            return;
        }
        rdcVar.h("<!");
        rdcVar.c = hgc.M;
    }
}
