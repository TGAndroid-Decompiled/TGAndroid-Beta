package defpackage;
public enum z3c extends g5c {
    public z3c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        r3c r3cVar = g5c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                b3c b3cVar = g5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        q2cVar.m(this);
                        ul1Var.q();
                        q2cVar.c = r3cVar;
                        return;
                    }
                    q2cVar.l(this);
                    q2cVar.c = b3cVar;
                    return;
                }
                q2cVar.k();
                q2cVar.c = b3cVar;
                return;
            }
            q2cVar.c = g5c.f0;
            return;
        }
        q2cVar.c = r3cVar;
    }
}
