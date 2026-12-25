package defpackage;
public enum wfc extends hgc {
    public wfc() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    cec cecVar = hgc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            rdcVar.m(this);
                            rdcVar.j();
                            return;
                        }
                        rdcVar.l(this);
                        rdcVar.j();
                        rdcVar.c = cecVar;
                        return;
                    }
                    rdcVar.m(this);
                    rdcVar.j();
                    rdcVar.c = cecVar;
                    return;
                }
                rdcVar.m(this);
                rdcVar.c = hgc.E0;
                return;
            }
            rdcVar.m(this);
            rdcVar.c = hgc.D0;
            return;
        }
        rdcVar.c = hgc.C0;
    }
}
