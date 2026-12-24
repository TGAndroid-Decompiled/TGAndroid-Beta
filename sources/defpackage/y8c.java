package defpackage;
public enum y8c extends t9c {
    public y8c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        u6c u6cVar = d7cVar.m;
        boolean o = rl1Var.o();
        z8c z8cVar = t9c.q0;
        if (o) {
            u6cVar.s();
            d7cVar.c = z8cVar;
            return;
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        u6cVar.s();
                        u6cVar.e.append(d);
                        d7cVar.c = z8cVar;
                        return;
                    }
                    return;
                }
                d7cVar.l(this);
                u6cVar.s();
                d7cVar.j();
                d7cVar.c = t9c.a;
                return;
            }
            return;
        }
        d7cVar.m(this);
        u6cVar.s();
        u6cVar.e.append((char) 65533);
        d7cVar.c = z8cVar;
    }
}
