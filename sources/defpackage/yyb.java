package defpackage;
public enum yyb extends szb {
    public yyb() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        twb twbVar = cxbVar.m;
        if (il1Var.o()) {
            twbVar.e.append(il1Var.e());
            return;
        }
        char d = il1Var.d();
        if (d != 0) {
            if (d != ' ') {
                nxb nxbVar = szb.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            twbVar.e.append(d);
                            return;
                        }
                    } else {
                        cxbVar.l(this);
                        cxbVar.j();
                        cxbVar.c = nxbVar;
                        return;
                    }
                } else {
                    cxbVar.j();
                    cxbVar.c = nxbVar;
                    return;
                }
            }
            cxbVar.c = szb.r0;
            return;
        }
        cxbVar.m(this);
        twbVar.e.append((char) 65533);
    }
}
