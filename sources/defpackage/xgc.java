package defpackage;
public enum xgc extends rhc {
    public xgc() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        if (on1Var.o()) {
            secVar.e.append(on1Var.e());
            return;
        }
        char d = on1Var.d();
        if (d != 0) {
            if (d != ' ') {
                mfc mfcVar = rhc.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            secVar.e.append(d);
                            return;
                        }
                    } else {
                        bfcVar.l(this);
                        bfcVar.j();
                        bfcVar.c = mfcVar;
                        return;
                    }
                } else {
                    bfcVar.j();
                    bfcVar.c = mfcVar;
                    return;
                }
            }
            bfcVar.c = rhc.u0;
            return;
        }
        bfcVar.m(this);
        secVar.e.append((char) 65533);
    }
}
