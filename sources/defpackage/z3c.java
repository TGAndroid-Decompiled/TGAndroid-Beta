package defpackage;
public enum z3c extends a5c {
    public z3c() {
        super("Comment", 46);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        a2c a2cVar = k2cVar.n;
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    a2cVar.e.append(rl1Var.g('-', 0));
                    return;
                }
                k2cVar.l(this);
                k2cVar.i();
                k2cVar.c = a5c.a;
                return;
            }
            k2cVar.a(a5c.l0);
            return;
        }
        k2cVar.m(this);
        rl1Var.a();
        a2cVar.e.append((char) 65533);
    }
}
