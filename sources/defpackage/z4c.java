package defpackage;
public enum z4c extends a5c {
    public z4c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        boolean j = rl1Var.j();
        v2c v2cVar = a5c.a;
        if (j) {
            k2cVar.l(this);
            k2cVar.h("</");
            k2cVar.c = v2cVar;
        } else if (rl1Var.o()) {
            k2cVar.d(false);
            k2cVar.c = a5c.r;
        } else if (rl1Var.m('>')) {
            k2cVar.m(this);
            k2cVar.a(v2cVar);
        } else {
            k2cVar.m(this);
            k2cVar.a(a5c.g0);
        }
    }
}
