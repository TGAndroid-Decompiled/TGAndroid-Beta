package defpackage;
public enum xte extends wue {
    public xte() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char d = yl1Var.d();
        vte vteVar = wue.n0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    rse rseVar = wue.a;
                    if (d != '>') {
                        if (d != 65535) {
                            gseVar.m(this);
                            StringBuilder sb = wreVar.e;
                            sb.append("--");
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
                gseVar.m(this);
                wreVar.e.append('-');
                return;
            }
            gseVar.m(this);
            gseVar.c = wue.q0;
            return;
        }
        gseVar.m(this);
        StringBuilder sb2 = wreVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        gseVar.c = vteVar;
    }
}
