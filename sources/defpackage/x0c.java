package defpackage;
public enum x0c extends s1c {
    public x0c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        tyb tybVar = czbVar.m;
        boolean o = wk1Var.o();
        y0c y0cVar = s1c.q0;
        if (o) {
            tybVar.s();
            czbVar.c = y0cVar;
            return;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        tybVar.s();
                        tybVar.e.append(d);
                        czbVar.c = y0cVar;
                        return;
                    }
                    return;
                }
                czbVar.l(this);
                tybVar.s();
                czbVar.j();
                czbVar.c = s1c.a;
                return;
            }
            return;
        }
        czbVar.m(this);
        tybVar.s();
        tybVar.e.append((char) 65533);
        czbVar.c = y0cVar;
    }
}
