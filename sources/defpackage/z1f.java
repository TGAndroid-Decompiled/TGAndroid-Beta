package defpackage;
public enum z1f extends s3f {
    public z1f() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        x1f x1fVar = s3f.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        c1fVar.f(d);
                        c1fVar.c = x1fVar;
                        return;
                    }
                    c1fVar.l(this);
                    c1fVar.c = s3f.a;
                    return;
                }
                c1fVar.f(d);
                c1fVar.c = s3f.Y;
                return;
            }
            c1fVar.f(d);
            c1fVar.c = s3f.X;
            return;
        }
        c1fVar.m(this);
        c1fVar.f((char) 65533);
        c1fVar.c = x1fVar;
    }
}
