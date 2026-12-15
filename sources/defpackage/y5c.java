package defpackage;
public enum y5c extends t6c {
    public y5c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        t3c t3cVar = d4cVar.m;
        boolean o = ul1Var.o();
        z5c z5cVar = t6c.q0;
        if (o) {
            t3cVar.s();
            d4cVar.c = z5cVar;
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        t3cVar.s();
                        t3cVar.e.append(d);
                        d4cVar.c = z5cVar;
                        return;
                    }
                    return;
                }
                d4cVar.l(this);
                t3cVar.s();
                d4cVar.j();
                d4cVar.c = t6c.a;
                return;
            }
            return;
        }
        d4cVar.m(this);
        t3cVar.s();
        t3cVar.e.append((char) 65533);
        d4cVar.c = z5cVar;
    }
}
