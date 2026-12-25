package defpackage;
public enum zec extends hgc {
    public zec() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String h = mn1Var.h(hgc.L0);
        if (h.length() > 0) {
            rdcVar.i.w(h);
        }
        char d = mn1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    cec cecVar = hgc.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            rdcVar.k();
                                            rdcVar.c = cecVar;
                                            return;
                                        default:
                                            rdcVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = rdcVar.c('>', true);
                                mdc mdcVar = rdcVar.i;
                                if (c != null) {
                                    mdcVar.x(c);
                                    return;
                                } else {
                                    mdcVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        rdcVar.l(this);
                        rdcVar.c = cecVar;
                        return;
                    }
                }
                rdcVar.m(this);
                rdcVar.i.v(d);
                return;
            }
            rdcVar.c = hgc.a0;
            return;
        }
        rdcVar.m(this);
        rdcVar.i.v((char) 65533);
    }
}
