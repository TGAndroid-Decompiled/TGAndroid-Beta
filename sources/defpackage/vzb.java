package defpackage;
public enum vzb extends p0c {
    public vzb() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        qxb qxbVar = zxbVar.m;
        if (kk1Var.o()) {
            qxbVar.e.append(kk1Var.e());
            return;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                kyb kybVar = p0c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            qxbVar.e.append(d);
                            return;
                        }
                    } else {
                        zxbVar.l(this);
                        zxbVar.j();
                        zxbVar.c = kybVar;
                        return;
                    }
                } else {
                    zxbVar.j();
                    zxbVar.c = kybVar;
                    return;
                }
            }
            zxbVar.c = p0c.r0;
            return;
        }
        zxbVar.m(this);
        qxbVar.e.append((char) 65533);
    }
}
