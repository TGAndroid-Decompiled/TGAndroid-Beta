package defpackage;
public enum y0c extends v1c {
    public y0c() {
        super("CommentEndBang", 49);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char d = wk1Var.d();
        u0c u0cVar = v1c.k0;
        if (d != 0) {
            if (d != '-') {
                qzb qzbVar = v1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        StringBuilder sb = vybVar.e;
                        sb.append("--!");
                        sb.append(d);
                        fzbVar.c = u0cVar;
                        return;
                    }
                    fzbVar.l(this);
                    fzbVar.i();
                    fzbVar.c = qzbVar;
                    return;
                }
                fzbVar.i();
                fzbVar.c = qzbVar;
                return;
            }
            vybVar.e.append("--!");
            fzbVar.c = v1c.l0;
            return;
        }
        fzbVar.m(this);
        StringBuilder sb2 = vybVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        fzbVar.c = u0cVar;
    }
}
