package defpackage;
public enum xxb extends szb {
    public xxb() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char i = il1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        cxbVar.h(il1Var.g('-', '<', 0));
                        return;
                    }
                    cxbVar.l(this);
                    cxbVar.c = szb.a;
                    return;
                }
                cxbVar.f(i);
                cxbVar.a(szb.V);
                return;
            }
            cxbVar.f(i);
            cxbVar.a(szb.T);
            return;
        }
        cxbVar.m(this);
        il1Var.a();
        cxbVar.f((char) 65533);
    }
}
