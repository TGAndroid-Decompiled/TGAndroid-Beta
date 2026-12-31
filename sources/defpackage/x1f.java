package defpackage;
public enum x1f extends s3f {
    public x1f() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char i = fl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        c1fVar.h(fl1Var.g('-', '<', 0));
                        return;
                    }
                    c1fVar.l(this);
                    c1fVar.c = s3f.a;
                    return;
                }
                c1fVar.f(i);
                c1fVar.a(s3f.Y);
                return;
            }
            c1fVar.f(i);
            c1fVar.a(s3f.W);
            return;
        }
        c1fVar.m(this);
        fl1Var.a();
        c1fVar.f((char) 65533);
    }
}
