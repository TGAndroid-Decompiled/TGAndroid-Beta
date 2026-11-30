package defpackage;
public enum yxb extends izb {
    public yxb() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        String g = kk1Var.g(izb.F0);
        int length = g.length();
        nwb nwbVar = swbVar.i;
        if (length > 0) {
            nwbVar.w(g);
        } else {
            nwbVar.j = true;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        swbVar.i.v(d);
                        return;
                    } else {
                        swbVar.c = izb.e0;
                        return;
                    }
                }
                int[] c = swbVar.c('\'', true);
                nwb nwbVar2 = swbVar.i;
                if (c != null) {
                    nwbVar2.x(c);
                    return;
                } else {
                    nwbVar2.v('&');
                    return;
                }
            }
            swbVar.l(this);
            swbVar.c = izb.a;
            return;
        }
        swbVar.m(this);
        swbVar.i.v((char) 65533);
    }
}
