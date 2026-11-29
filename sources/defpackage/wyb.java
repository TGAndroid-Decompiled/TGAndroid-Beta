package defpackage;
public enum wyb extends szb {
    public wyb() {
        super("Doctype", 50);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        xyb xybVar = szb.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    cxbVar.m(this);
                    cxbVar.c = xybVar;
                    return;
                }
                cxbVar.l(this);
            }
            cxbVar.m(this);
            cxbVar.m.s();
            cxbVar.j();
            cxbVar.c = szb.a;
            return;
        }
        cxbVar.c = xybVar;
    }
}
