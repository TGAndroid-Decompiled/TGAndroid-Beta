package defpackage;
public enum w1c extends q2c {
    public w1c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        qzb qzbVar = a0cVar.m;
        if (kl1Var.o()) {
            qzbVar.e.append(kl1Var.e());
            return;
        }
        char d = kl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                l0c l0cVar = q2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            qzbVar.e.append(d);
                            return;
                        }
                    } else {
                        a0cVar.l(this);
                        a0cVar.j();
                        a0cVar.c = l0cVar;
                        return;
                    }
                } else {
                    a0cVar.j();
                    a0cVar.c = l0cVar;
                    return;
                }
            }
            a0cVar.c = q2c.r0;
            return;
        }
        a0cVar.m(this);
        qzbVar.e.append((char) 65533);
    }
}
