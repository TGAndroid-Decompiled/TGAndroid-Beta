package defpackage;
public enum zzd extends u0e {
    public zzd() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        vxd vxdVar = eydVar.m;
        boolean o = in1Var.o();
        a0e a0eVar = u0e.t0;
        if (o) {
            vxdVar.s();
            eydVar.c = a0eVar;
            return;
        }
        char d = in1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        vxdVar.s();
                        vxdVar.e.append(d);
                        eydVar.c = a0eVar;
                        return;
                    }
                    return;
                }
                eydVar.l(this);
                vxdVar.s();
                eydVar.j();
                eydVar.c = u0e.a;
                return;
            }
            return;
        }
        eydVar.m(this);
        vxdVar.s();
        vxdVar.e.append((char) 65533);
        eydVar.c = a0eVar;
    }
}
