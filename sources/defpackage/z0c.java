package defpackage;
public enum z0c extends v1c {
    public z0c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        a1c a1cVar = v1c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    fzbVar.m(this);
                    fzbVar.c = a1cVar;
                    return;
                }
                fzbVar.l(this);
            }
            fzbVar.m(this);
            fzbVar.m.s();
            fzbVar.j();
            fzbVar.c = v1c.a;
            return;
        }
        fzbVar.c = a1cVar;
    }
}
