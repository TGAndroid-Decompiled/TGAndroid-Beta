package defpackage;
public enum wec extends hgc {
    public wec() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String g = mn1Var.g(hgc.J0);
        int length = g.length();
        mdc mdcVar = rdcVar.i;
        if (length > 0) {
            mdcVar.w(g);
        } else {
            mdcVar.j = true;
        }
        char d = mn1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        rdcVar.i.v(d);
                        return;
                    }
                    rdcVar.l(this);
                    rdcVar.c = hgc.a;
                    return;
                }
                int[] c = rdcVar.c('\"', true);
                mdc mdcVar2 = rdcVar.i;
                if (c != null) {
                    mdcVar2.x(c);
                    return;
                } else {
                    mdcVar2.v('&');
                    return;
                }
            }
            rdcVar.c = hgc.h0;
            return;
        }
        rdcVar.m(this);
        rdcVar.i.v((char) 65533);
    }
}
