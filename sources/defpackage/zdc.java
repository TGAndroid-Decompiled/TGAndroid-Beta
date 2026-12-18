package defpackage;
public enum zdc extends lfc {
    public zdc() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        dec decVar = lfc.g0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        gdc gdcVar = lfc.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                vccVar.m(this);
                                                vccVar.k();
                                                vccVar.c = gdcVar;
                                                return;
                                            default:
                                                qm1Var.q();
                                                vccVar.c = decVar;
                                                return;
                                        }
                                    } else {
                                        vccVar.c = lfc.f0;
                                        return;
                                    }
                                } else {
                                    qm1Var.q();
                                    vccVar.c = decVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            vccVar.l(this);
                            vccVar.k();
                            vccVar.c = gdcVar;
                            return;
                        }
                    }
                    vccVar.m(this);
                    vccVar.i.v(d);
                    vccVar.c = decVar;
                    return;
                }
                vccVar.c = lfc.e0;
                return;
            }
            return;
        }
        vccVar.m(this);
        vccVar.i.v((char) 65533);
        vccVar.c = decVar;
    }
}
