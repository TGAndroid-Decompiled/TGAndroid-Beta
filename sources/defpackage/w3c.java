package defpackage;
public enum w3c extends m4c {
    public w3c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        n1c n1cVar = w1cVar.m;
        char d = pl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                h2c h2cVar = m4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        n1cVar.f.append(d);
                        return;
                    }
                    w1cVar.l(this);
                    w1cVar.j();
                    w1cVar.c = h2cVar;
                    return;
                }
                w1cVar.m(this);
                w1cVar.j();
                w1cVar.c = h2cVar;
                return;
            }
            w1cVar.c = m4c.w0;
            return;
        }
        w1cVar.m(this);
        n1cVar.f.append((char) 65533);
    }
}
