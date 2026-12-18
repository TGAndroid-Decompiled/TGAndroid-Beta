package defpackage;
public enum xdc extends lfc {
    public xdc() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        String h = qm1Var.h(lfc.K0);
        qcc qccVar = vccVar.i;
        String str = qccVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        qccVar.g = h;
        char d = qm1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        gdc gdcVar = lfc.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        vccVar.c = lfc.d0;
                                        return;
                                    case '>':
                                        vccVar.k();
                                        vccVar.c = gdcVar;
                                        return;
                                    default:
                                        vccVar.i.u(d);
                                        return;
                                }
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
                vccVar.i.u(d);
                return;
            }
            vccVar.c = lfc.c0;
            return;
        }
        vccVar.m(this);
        vccVar.i.u((char) 65533);
    }
}
