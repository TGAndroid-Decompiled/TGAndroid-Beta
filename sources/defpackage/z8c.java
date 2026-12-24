package defpackage;
public enum z8c extends t9c {
    public z8c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        u6c u6cVar = d7cVar.m;
        if (rl1Var.o()) {
            u6cVar.e.append(rl1Var.e());
            return;
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                o7c o7cVar = t9c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            u6cVar.e.append(d);
                            return;
                        }
                    } else {
                        d7cVar.l(this);
                        d7cVar.j();
                        d7cVar.c = o7cVar;
                        return;
                    }
                } else {
                    d7cVar.j();
                    d7cVar.c = o7cVar;
                    return;
                }
            }
            d7cVar.c = t9c.r0;
            return;
        }
        d7cVar.m(this);
        u6cVar.e.append((char) 65533);
    }
}
