package defpackage;
public enum wwb extends izb {
    public wwb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(swb swbVar, kk1 kk1Var) {
        swbVar.h("</".concat(swbVar.h.toString()));
        kk1Var.q();
        swbVar.c = izb.c;
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            String e = kk1Var.e();
            swbVar.i.y(e);
            swbVar.h.append(e);
            return;
        }
        char d = kk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(swbVar, kk1Var);
                } else if (swbVar.n()) {
                    swbVar.k();
                    swbVar.c = izb.a;
                } else {
                    e(swbVar, kk1Var);
                }
            } else if (swbVar.n()) {
                swbVar.c = izb.f0;
            } else {
                e(swbVar, kk1Var);
            }
        } else if (swbVar.n()) {
            swbVar.c = izb.X;
        } else {
            e(swbVar, kk1Var);
        }
    }
}
