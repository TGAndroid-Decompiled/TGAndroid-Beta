package defpackage;
public enum y3c extends a5c {
    public y3c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        a2c a2cVar = k2cVar.n;
        char d = rl1Var.d();
        z3c z3cVar = a5c.k0;
        if (d != 0) {
            if (d != '-') {
                v2c v2cVar = a5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        a2cVar.e.append(d);
                        k2cVar.c = z3cVar;
                        return;
                    }
                    k2cVar.l(this);
                    k2cVar.i();
                    k2cVar.c = v2cVar;
                    return;
                }
                k2cVar.m(this);
                k2cVar.i();
                k2cVar.c = v2cVar;
                return;
            }
            k2cVar.c = a5c.j0;
            return;
        }
        k2cVar.m(this);
        a2cVar.e.append((char) 65533);
        k2cVar.c = z3cVar;
    }
}
