package defpackage;
public enum zgc extends rhc {
    public zgc() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    mfc mfcVar = rhc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            bfcVar.m(this);
                            bfcVar.c = rhc.G0;
                            return;
                        }
                        bfcVar.l(this);
                        bfcVar.j();
                        bfcVar.c = mfcVar;
                        return;
                    }
                    bfcVar.m(this);
                    bfcVar.j();
                    bfcVar.c = mfcVar;
                    return;
                }
                bfcVar.m(this);
                bfcVar.c = rhc.y0;
                return;
            }
            bfcVar.m(this);
            bfcVar.c = rhc.x0;
            return;
        }
        bfcVar.c = rhc.w0;
    }
}
