package defpackage;
public enum y0c extends s1c {
    public y0c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        tyb tybVar = czbVar.m;
        if (wk1Var.o()) {
            tybVar.e.append(wk1Var.e());
            return;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                nzb nzbVar = s1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            tybVar.e.append(d);
                            return;
                        }
                    } else {
                        czbVar.l(this);
                        czbVar.j();
                        czbVar.c = nzbVar;
                        return;
                    }
                } else {
                    czbVar.j();
                    czbVar.c = nzbVar;
                    return;
                }
            }
            czbVar.c = s1c.r0;
            return;
        }
        czbVar.m(this);
        tybVar.e.append((char) 65533);
    }
}
