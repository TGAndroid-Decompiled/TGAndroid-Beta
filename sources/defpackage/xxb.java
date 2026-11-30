package defpackage;
public enum xxb extends izb {
    public xxb() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        String g = kk1Var.g(izb.G0);
        int length = g.length();
        nwb nwbVar = swbVar.i;
        if (length > 0) {
            nwbVar.w(g);
        } else {
            nwbVar.j = true;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        swbVar.i.v(d);
                        return;
                    }
                    swbVar.l(this);
                    swbVar.c = izb.a;
                    return;
                }
                int[] c = swbVar.c('\"', true);
                nwb nwbVar2 = swbVar.i;
                if (c != null) {
                    nwbVar2.x(c);
                    return;
                } else {
                    nwbVar2.v('&');
                    return;
                }
            }
            swbVar.c = izb.e0;
            return;
        }
        swbVar.m(this);
        swbVar.i.v((char) 65533);
    }
}
