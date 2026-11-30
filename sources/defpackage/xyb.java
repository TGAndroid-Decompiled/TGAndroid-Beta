package defpackage;
public enum xyb extends p0c {
    public xyb() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        uyb uybVar = p0c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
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
                    zxbVar.c = p0c.f;
                    return;
                }
                zxbVar.f(d);
                zxbVar.c = p0c.V;
                return;
            }
            zxbVar.f(d);
            return;
        }
        zxbVar.m(this);
        zxbVar.f((char) 65533);
        zxbVar.c = uybVar;
    }
}
