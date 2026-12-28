package defpackage;
public enum wqe extends vre {
    public wqe() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char d = xl1Var.d();
        uqe uqeVar = vre.n0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    qpe qpeVar = vre.a;
                    if (d != '>') {
                        if (d != 65535) {
                            fpeVar.m(this);
                            StringBuilder sb = voeVar.e;
                            sb.append("--");
                            sb.append(d);
                            fpeVar.c = uqeVar;
                            return;
                        }
                        fpeVar.l(this);
                        fpeVar.i();
                        fpeVar.c = qpeVar;
                        return;
                    }
                    fpeVar.i();
                    fpeVar.c = qpeVar;
                    return;
                }
                fpeVar.m(this);
                voeVar.e.append('-');
                return;
            }
            fpeVar.m(this);
            fpeVar.c = vre.q0;
            return;
        }
        fpeVar.m(this);
        StringBuilder sb2 = voeVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        fpeVar.c = uqeVar;
    }
}
