package defpackage;
public enum vyb extends szb {
    public vyb() {
        super("CommentEndBang", 49);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        swb swbVar = cxbVar.n;
        char d = il1Var.d();
        ryb rybVar = szb.k0;
        if (d != 0) {
            if (d != '-') {
                nxb nxbVar = szb.a;
                if (d != '>') {
                    if (d != 65535) {
                        StringBuilder sb = swbVar.e;
                        sb.append("--!");
                        sb.append(d);
                        cxbVar.c = rybVar;
                        return;
                    }
                    cxbVar.l(this);
                    cxbVar.i();
                    cxbVar.c = nxbVar;
                    return;
                }
                cxbVar.i();
                cxbVar.c = nxbVar;
                return;
            }
            swbVar.e.append("--!");
            cxbVar.c = szb.l0;
            return;
        }
        cxbVar.m(this);
        StringBuilder sb2 = swbVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        cxbVar.c = rybVar;
    }
}
