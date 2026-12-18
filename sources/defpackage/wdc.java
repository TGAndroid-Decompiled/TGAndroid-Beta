package defpackage;
public enum wdc extends lfc {
    public wdc() {
        super("BeforeAttributeName", 33);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        xdc xdcVar = lfc.b0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        gdc gdcVar = lfc.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        vccVar.k();
                                        vccVar.c = gdcVar;
                                        return;
                                    default:
                                        vccVar.i.A();
                                        qm1Var.q();
                                        vccVar.c = xdcVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            vccVar.l(this);
                            vccVar.c = gdcVar;
                            return;
                        }
                    } else {
                        vccVar.c = lfc.i0;
                        return;
                    }
                }
                vccVar.m(this);
                vccVar.i.A();
                vccVar.i.u(d);
                vccVar.c = xdcVar;
                return;
            }
            return;
        }
        vccVar.m(this);
        vccVar.i.A();
        qm1Var.q();
        vccVar.c = xdcVar;
    }
}
