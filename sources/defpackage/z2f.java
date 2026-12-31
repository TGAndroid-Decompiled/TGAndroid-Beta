package defpackage;
public enum z2f extends s3f {
    public z2f() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        boolean j = fl1Var.j();
        n1f n1fVar = s3f.a;
        if (j) {
            c1fVar.l(this);
            c1fVar.j();
            c1fVar.c = n1fVar;
        } else if (fl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            fl1Var.a();
        } else if (fl1Var.m('>')) {
            c1fVar.j();
            c1fVar.a(n1fVar);
        } else if (fl1Var.l("PUBLIC")) {
            c1fVar.c = s3f.v0;
        } else if (fl1Var.l("SYSTEM")) {
            c1fVar.c = s3f.B0;
        } else {
            c1fVar.m(this);
            c1fVar.a(s3f.G0);
        }
    }
}
