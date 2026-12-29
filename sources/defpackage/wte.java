package defpackage;
public enum wte extends wue {
    public wte() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char d = yl1Var.d();
        vte vteVar = wue.n0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = wreVar.e;
                    sb.append('-');
                    sb.append(d);
                    gseVar.c = vteVar;
                    return;
                }
                gseVar.l(this);
                gseVar.i();
                gseVar.c = wue.a;
                return;
            }
            gseVar.c = wue.p0;
            return;
        }
        gseVar.m(this);
        StringBuilder sb2 = wreVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        gseVar.c = vteVar;
    }
}
