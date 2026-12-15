package defpackage;
public enum y5c extends e7c {
    public y5c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        z4c z4cVar = e7c.a;
        if (d != '>') {
            if (d != 65535) {
                o4cVar.m(this);
                ul1Var.q();
                o4cVar.c = e7c.X;
                return;
            }
            o4cVar.l(this);
            o4cVar.c = z4cVar;
            return;
        }
        o4cVar.i.l = true;
        o4cVar.k();
        o4cVar.c = z4cVar;
    }
}
