package defpackage;
public enum w2f extends s3f {
    public w2f() {
        super("Doctype", 50);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        x2f x2fVar = s3f.s0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    c1fVar.m(this);
                    c1fVar.c = x2fVar;
                    return;
                }
                c1fVar.l(this);
            }
            c1fVar.m(this);
            c1fVar.m.s();
            c1fVar.j();
            c1fVar.c = s3f.a;
            return;
        }
        c1fVar.c = x2fVar;
    }
}
