package defpackage;
public enum w2c extends f4c {
    public w2c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        p1cVar.h(jl1Var.g('&', '<', 0));
                        return;
                    } else {
                        p1cVar.g(new h1c());
                        return;
                    }
                }
                p1cVar.a(f4c.s);
                return;
            }
            p1cVar.a(f4c.d);
            return;
        }
        p1cVar.m(this);
        jl1Var.a();
        p1cVar.f((char) 65533);
    }
}
