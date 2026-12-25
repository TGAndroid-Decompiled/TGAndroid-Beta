package defpackage;
public enum yfc extends hgc {
    public yfc() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        idc idcVar = rdcVar.m;
        char d = mn1Var.d();
        if (d != 0) {
            if (d != '\"') {
                cec cecVar = hgc.a;
                if (d != '>') {
                    if (d != 65535) {
                        idcVar.g.append(d);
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
            rdcVar.c = hgc.F0;
            return;
        }
        rdcVar.m(this);
        idcVar.g.append((char) 65533);
    }
}
