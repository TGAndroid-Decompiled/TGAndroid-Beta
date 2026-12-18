package defpackage;
public enum xec extends lfc {
    public xec() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    gdc gdcVar = lfc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            vccVar.m(this);
                            vccVar.c = lfc.G0;
                            return;
                        }
                        vccVar.l(this);
                        vccVar.j();
                        vccVar.c = gdcVar;
                        return;
                    }
                    vccVar.j();
                    vccVar.c = gdcVar;
                    return;
                }
                vccVar.m(this);
                vccVar.c = lfc.E0;
                return;
            }
            vccVar.m(this);
            vccVar.c = lfc.D0;
            return;
        }
        vccVar.c = lfc.A0;
    }
}
