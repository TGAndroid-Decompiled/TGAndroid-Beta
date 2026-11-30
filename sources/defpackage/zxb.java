package defpackage;
public enum zxb extends izb {
    public zxb() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        swbVar.h(kk1Var.g('&', '<', 0));
                        return;
                    } else {
                        swbVar.g(new kwb());
                        return;
                    }
                }
                swbVar.a(izb.s);
                return;
            }
            swbVar.a(izb.d);
            return;
        }
        swbVar.m(this);
        kk1Var.a();
        swbVar.f((char) 65533);
    }
}
