package defpackage;
public enum y4c extends g5c {
    public y4c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        h2c h2cVar = q2cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\'') {
                b3c b3cVar = g5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        h2cVar.g.append(d);
                        return;
                    }
                    q2cVar.l(this);
                    q2cVar.j();
                    q2cVar.c = b3cVar;
                    return;
                }
                q2cVar.m(this);
                q2cVar.j();
                q2cVar.c = b3cVar;
                return;
            }
            q2cVar.c = g5c.C0;
            return;
        }
        q2cVar.m(this);
        h2cVar.g.append((char) 65533);
    }
}
