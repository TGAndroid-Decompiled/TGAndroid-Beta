package defpackage;
public enum zte extends wue {
    public zte() {
        super("CommentEndBang", 49);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char d = yl1Var.d();
        vte vteVar = wue.n0;
        if (d != 0) {
            if (d != '-') {
                rse rseVar = wue.a;
                if (d != '>') {
                    if (d != 65535) {
                        StringBuilder sb = wreVar.e;
                        sb.append("--!");
                        sb.append(d);
                        gseVar.c = vteVar;
                        return;
                    }
                    gseVar.l(this);
                    gseVar.i();
                    gseVar.c = rseVar;
                    return;
                }
                gseVar.i();
                gseVar.c = rseVar;
                return;
            }
            wreVar.e.append("--!");
            gseVar.c = wue.o0;
            return;
        }
        gseVar.m(this);
        StringBuilder sb2 = wreVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        gseVar.c = vteVar;
    }
}
