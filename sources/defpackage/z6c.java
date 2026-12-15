package defpackage;
public enum z6c extends a7c {
    public z6c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        v4c v4cVar = a7c.a;
        if (j) {
            k4cVar.l(this);
            k4cVar.h("</");
            k4cVar.c = v4cVar;
        } else if (ul1Var.o()) {
            k4cVar.d(false);
            k4cVar.c = a7c.r;
        } else if (ul1Var.m('>')) {
            k4cVar.m(this);
            k4cVar.a(v4cVar);
        } else {
            k4cVar.m(this);
            k4cVar.a(a7c.g0);
        }
    }
}
