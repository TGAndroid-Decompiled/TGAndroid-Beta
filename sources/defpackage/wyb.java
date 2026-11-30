package defpackage;
public enum wyb extends p0c {
    public wyb() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        uyb uybVar = p0c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        zxbVar.f(d);
                        zxbVar.c = uybVar;
                        return;
                    }
                    zxbVar.l(this);
                    zxbVar.c = p0c.a;
                    return;
                }
                zxbVar.f(d);
                zxbVar.c = p0c.V;
                return;
            }
            zxbVar.f(d);
            zxbVar.c = p0c.U;
            return;
        }
        zxbVar.m(this);
        zxbVar.f((char) 65533);
        zxbVar.c = uybVar;
    }
}
