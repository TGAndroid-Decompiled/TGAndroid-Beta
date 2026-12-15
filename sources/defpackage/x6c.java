package defpackage;
public enum x6c extends e7c {
    public x6c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            z4c z4cVar = e7c.a;
            if (d != '>') {
                if (d != 65535) {
                    o4cVar.m(this);
                    o4cVar.c = e7c.D0;
                    return;
                }
                o4cVar.l(this);
                o4cVar.j();
                o4cVar.c = z4cVar;
                return;
            }
            o4cVar.j();
            o4cVar.c = z4cVar;
        }
    }
}
