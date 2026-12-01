package defpackage;
public enum w0c extends s1c {
    public w0c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        x0c x0cVar = s1c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    czbVar.m(this);
                    czbVar.c = x0cVar;
                    return;
                }
                czbVar.l(this);
            }
            czbVar.m(this);
            czbVar.m.s();
            czbVar.j();
            czbVar.c = s1c.a;
            return;
        }
        czbVar.c = x0cVar;
    }
}
