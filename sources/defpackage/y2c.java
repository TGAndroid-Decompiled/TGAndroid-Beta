package defpackage;
public enum y2c extends m4c {
    public y2c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String h = pl1Var.h(m4c.H0);
        r1c r1cVar = w1cVar.i;
        String str = r1cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        r1cVar.g = h;
        char d = pl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        h2c h2cVar = m4c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        w1cVar.c = m4c.a0;
                                        return;
                                    case '>':
                                        w1cVar.k();
                                        w1cVar.c = h2cVar;
                                        return;
                                    default:
                                        w1cVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            w1cVar.l(this);
                            w1cVar.c = h2cVar;
                            return;
                        }
                    } else {
                        w1cVar.c = m4c.f0;
                        return;
                    }
                }
                w1cVar.m(this);
                w1cVar.i.u(d);
                return;
            }
            w1cVar.c = m4c.Z;
            return;
        }
        w1cVar.m(this);
        w1cVar.i.u((char) 65533);
    }
}
