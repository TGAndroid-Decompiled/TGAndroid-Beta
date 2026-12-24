package defpackage;
public enum yfc extends rhc {
    public yfc() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        wfc wfcVar = rhc.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        bfcVar.f(d);
                        bfcVar.c = wfcVar;
                        return;
                    }
                    bfcVar.l(this);
                    bfcVar.c = rhc.a;
                    return;
                }
                bfcVar.f(d);
                bfcVar.c = rhc.Y;
                return;
            }
            bfcVar.f(d);
            bfcVar.c = rhc.X;
            return;
        }
        bfcVar.m(this);
        bfcVar.f((char) 65533);
        bfcVar.c = wfcVar;
    }
}
