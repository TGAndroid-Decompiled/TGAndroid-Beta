package defpackage;
public enum x2c extends f4c {
    public x2c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        String h = jl1Var.h(f4c.I0);
        if (h.length() > 0) {
            p1cVar.i.w(h);
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    a2c a2cVar = f4c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            p1cVar.k();
                                            p1cVar.c = a2cVar;
                                            return;
                                        default:
                                            p1cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = p1cVar.c('>', true);
                                k1c k1cVar = p1cVar.i;
                                if (c != null) {
                                    k1cVar.x(c);
                                    return;
                                } else {
                                    k1cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        p1cVar.l(this);
                        p1cVar.c = a2cVar;
                        return;
                    }
                }
                p1cVar.m(this);
                p1cVar.i.v(d);
                return;
            }
            p1cVar.c = f4c.X;
            return;
        }
        p1cVar.m(this);
        p1cVar.i.v((char) 65533);
    }
}
