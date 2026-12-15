package defpackage;
public enum z5c extends a7c {
    public z5c() {
        super("Comment", 46);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        z3c z3cVar = k4cVar.n;
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    z3cVar.e.append(ul1Var.g('-', 0));
                    return;
                }
                k4cVar.l(this);
                k4cVar.i();
                k4cVar.c = a7c.a;
                return;
            }
            k4cVar.a(a7c.l0);
            return;
        }
        k4cVar.m(this);
        ul1Var.a();
        z3cVar.e.append((char) 65533);
    }
}
