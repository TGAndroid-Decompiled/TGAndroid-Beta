package defpackage;
public enum w0c extends v1c {
    public w0c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char d = wk1Var.d();
        u0c u0cVar = v1c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    qzb qzbVar = v1c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            fzbVar.m(this);
                            StringBuilder sb = vybVar.e;
                            sb.append("--");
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
                fzbVar.m(this);
                vybVar.e.append('-');
                return;
            }
            fzbVar.m(this);
            fzbVar.c = v1c.n0;
            return;
        }
        fzbVar.m(this);
        StringBuilder sb2 = vybVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        fzbVar.c = u0cVar;
    }
}
