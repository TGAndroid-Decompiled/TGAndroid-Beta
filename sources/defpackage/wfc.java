package defpackage;
public enum wfc extends rhc {
    public wfc() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char i = on1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        bfcVar.h(on1Var.g('-', '<', 0));
                        return;
                    }
                    bfcVar.l(this);
                    bfcVar.c = rhc.a;
                    return;
                }
                bfcVar.f(i);
                bfcVar.a(rhc.Y);
                return;
            }
            bfcVar.f(i);
            bfcVar.a(rhc.W);
            return;
        }
        bfcVar.m(this);
        on1Var.a();
        bfcVar.f((char) 65533);
    }
}
