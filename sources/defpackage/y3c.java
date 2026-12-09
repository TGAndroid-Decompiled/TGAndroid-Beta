package defpackage;
public enum y3c extends g5c {
    public y3c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String h = ul1Var.h(g5c.I0);
        if (h.length() > 0) {
            q2cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    b3c b3cVar = g5c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            q2cVar.k();
                                            q2cVar.c = b3cVar;
                                            return;
                                        default:
                                            q2cVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = q2cVar.c('>', true);
                                l2c l2cVar = q2cVar.i;
                                if (c != null) {
                                    l2cVar.x(c);
                                    return;
                                } else {
                                    l2cVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        q2cVar.l(this);
                        q2cVar.c = b3cVar;
                        return;
                    }
                }
                q2cVar.m(this);
                q2cVar.i.v(d);
                return;
            }
            q2cVar.c = g5c.X;
            return;
        }
        q2cVar.m(this);
        q2cVar.i.v((char) 65533);
    }
}
