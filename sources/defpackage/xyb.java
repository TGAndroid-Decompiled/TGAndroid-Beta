package defpackage;
public enum xyb extends szb {
    public xyb() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        twb twbVar = cxbVar.m;
        boolean o = il1Var.o();
        yyb yybVar = szb.q0;
        if (o) {
            twbVar.s();
            cxbVar.c = yybVar;
            return;
        }
        char d = il1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        twbVar.s();
                        twbVar.e.append(d);
                        cxbVar.c = yybVar;
                        return;
                    }
                    return;
                }
                cxbVar.l(this);
                twbVar.s();
                cxbVar.j();
                cxbVar.c = szb.a;
                return;
            }
            return;
        }
        cxbVar.m(this);
        twbVar.s();
        twbVar.e.append((char) 65533);
        cxbVar.c = yybVar;
    }
}
