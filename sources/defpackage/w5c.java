package defpackage;
public enum w5c extends e7c {
    public w5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String h = ul1Var.h(e7c.I0);
        if (h.length() > 0) {
            o4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    z4c z4cVar = e7c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            o4cVar.k();
                                            o4cVar.c = z4cVar;
                                            return;
                                        default:
                                            o4cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = o4cVar.c('>', true);
                                i4c i4cVar = o4cVar.i;
                                if (c != null) {
                                    i4cVar.x(c);
                                    return;
                                } else {
                                    i4cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        o4cVar.l(this);
                        o4cVar.c = z4cVar;
                        return;
                    }
                }
                o4cVar.m(this);
                o4cVar.i.v(d);
                return;
            }
            o4cVar.c = e7c.X;
            return;
        }
        o4cVar.m(this);
        o4cVar.i.v((char) 65533);
    }
}
