package defpackage;
public enum wxb extends izb {
    public wxb() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        ayb aybVar = izb.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        dxb dxbVar = izb.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                swbVar.m(this);
                                                swbVar.k();
                                                swbVar.c = dxbVar;
                                                return;
                                            default:
                                                kk1Var.q();
                                                swbVar.c = aybVar;
                                                return;
                                        }
                                    } else {
                                        swbVar.c = izb.c0;
                                        return;
                                    }
                                } else {
                                    kk1Var.q();
                                    swbVar.c = aybVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            swbVar.l(this);
                            swbVar.k();
                            swbVar.c = dxbVar;
                            return;
                        }
                    }
                    swbVar.m(this);
                    swbVar.i.v(d);
                    swbVar.c = aybVar;
                    return;
                }
                swbVar.c = izb.b0;
                return;
            }
            return;
        }
        swbVar.m(this);
        swbVar.i.v((char) 65533);
        swbVar.c = aybVar;
    }
}
