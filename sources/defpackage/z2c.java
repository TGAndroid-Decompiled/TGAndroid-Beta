package defpackage;
public enum z2c extends m4c {
    public z2c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        y2c y2cVar = m4c.Y;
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
                                        w1cVar.i.A();
                                        pl1Var.q();
                                        w1cVar.c = y2cVar;
                                        return;
                                }
                            } else {
                                return;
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
                w1cVar.i.A();
                w1cVar.i.u(d);
                w1cVar.c = y2cVar;
                return;
            }
            return;
        }
        w1cVar.m(this);
        w1cVar.i.u((char) 65533);
        w1cVar.c = y2cVar;
    }
}
