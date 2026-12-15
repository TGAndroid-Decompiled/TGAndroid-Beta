package defpackage;
public enum y6c extends a7c {
    public y6c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (ul1Var.o()) {
                        k4cVar.d(true);
                        k4cVar.c = a7c.r;
                        return;
                    }
                    k4cVar.m(this);
                    k4cVar.f('<');
                    k4cVar.c = a7c.a;
                    return;
                }
                k4cVar.a(a7c.g0);
                return;
            }
            k4cVar.a(a7c.n);
            return;
        }
        k4cVar.a(a7c.h0);
    }
}
