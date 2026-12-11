package defpackage;
public enum y4c extends a5c {
    public y4c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (rl1Var.o()) {
                        k2cVar.d(true);
                        k2cVar.c = a5c.r;
                        return;
                    }
                    k2cVar.m(this);
                    k2cVar.f('<');
                    k2cVar.c = a5c.a;
                    return;
                }
                k2cVar.a(a5c.g0);
                return;
            }
            k2cVar.a(a5c.n);
            return;
        }
        k2cVar.a(a5c.h0);
    }
}
