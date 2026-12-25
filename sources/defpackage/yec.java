package defpackage;
public enum yec extends hgc {
    public yec() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char i = mn1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        rdcVar.h(mn1Var.g('&', '<', 0));
                        return;
                    } else {
                        rdcVar.g(new jdc());
                        return;
                    }
                }
                rdcVar.a(hgc.s);
                return;
            }
            rdcVar.a(hgc.d);
            return;
        }
        rdcVar.m(this);
        mn1Var.a();
        rdcVar.f((char) 65533);
    }
}
