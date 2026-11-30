package defpackage;
public enum vxb extends izb {
    public vxb() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        uxb uxbVar = izb.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        dxb dxbVar = izb.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        swbVar.c = izb.a0;
                                        return;
                                    case '>':
                                        swbVar.k();
                                        swbVar.c = dxbVar;
                                        return;
                                    default:
                                        swbVar.i.A();
                                        kk1Var.q();
                                        swbVar.c = uxbVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            swbVar.l(this);
                            swbVar.c = dxbVar;
                            return;
                        }
                    } else {
                        swbVar.c = izb.f0;
                        return;
                    }
                }
                swbVar.m(this);
                swbVar.i.A();
                swbVar.i.u(d);
                swbVar.c = uxbVar;
                return;
            }
            return;
        }
        swbVar.m(this);
        swbVar.i.u((char) 65533);
        swbVar.c = uxbVar;
    }
}
