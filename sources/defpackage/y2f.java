package defpackage;
public enum y2f extends s3f {
    public y2f() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        t0f t0fVar = c1fVar.m;
        if (fl1Var.o()) {
            t0fVar.e.append(fl1Var.e());
            return;
        }
        char d = fl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                n1f n1fVar = s3f.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            t0fVar.e.append(d);
                            return;
                        }
                    } else {
                        c1fVar.l(this);
                        c1fVar.j();
                        c1fVar.c = n1fVar;
                        return;
                    }
                } else {
                    c1fVar.j();
                    c1fVar.c = n1fVar;
                    return;
                }
            }
            c1fVar.c = s3f.u0;
            return;
        }
        c1fVar.m(this);
        t0fVar.e.append((char) 65533);
    }
}
