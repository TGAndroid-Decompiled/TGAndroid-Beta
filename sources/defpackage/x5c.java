package defpackage;
public enum x5c extends t6c {
    public x5c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        y5c y5cVar = t6c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    d4cVar.m(this);
                    d4cVar.c = y5cVar;
                    return;
                }
                d4cVar.l(this);
            }
            d4cVar.m(this);
            d4cVar.m.s();
            d4cVar.j();
            d4cVar.c = t6c.a;
            return;
        }
        d4cVar.c = y5cVar;
    }
}
