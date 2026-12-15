package defpackage;
public enum z5c extends t6c {
    public z5c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        t3c t3cVar = d4cVar.m;
        if (ul1Var.o()) {
            t3cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                o4c o4cVar = t6c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            t3cVar.e.append(d);
                            return;
                        }
                    } else {
                        d4cVar.l(this);
                        d4cVar.j();
                        d4cVar.c = o4cVar;
                        return;
                    }
                } else {
                    d4cVar.j();
                    d4cVar.c = o4cVar;
                    return;
                }
            }
            d4cVar.c = t6c.r0;
            return;
        }
        d4cVar.m(this);
        t3cVar.e.append((char) 65533);
    }
}
