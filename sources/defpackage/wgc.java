package defpackage;
public enum wgc extends rhc {
    public wgc() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        boolean o = on1Var.o();
        xgc xgcVar = rhc.t0;
        if (o) {
            secVar.s();
            bfcVar.c = xgcVar;
            return;
        }
        char d = on1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        secVar.s();
                        secVar.e.append(d);
                        bfcVar.c = xgcVar;
                        return;
                    }
                    return;
                }
                bfcVar.l(this);
                secVar.s();
                bfcVar.j();
                bfcVar.c = rhc.a;
                return;
            }
            return;
        }
        bfcVar.m(this);
        secVar.s();
        secVar.e.append((char) 65533);
        bfcVar.c = xgcVar;
    }
}
