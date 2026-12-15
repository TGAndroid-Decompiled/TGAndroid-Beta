package defpackage;
public enum x5c extends e7c {
    public x5c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        p5c p5cVar = e7c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                z4c z4cVar = e7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        o4cVar.m(this);
                        ul1Var.q();
                        o4cVar.c = p5cVar;
                        return;
                    }
                    o4cVar.l(this);
                    o4cVar.c = z4cVar;
                    return;
                }
                o4cVar.k();
                o4cVar.c = z4cVar;
                return;
            }
            o4cVar.c = e7c.f0;
            return;
        }
        o4cVar.c = p5cVar;
    }
}
