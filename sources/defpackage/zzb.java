package defpackage;
public enum zzb extends p0c {
    public zzb() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        qxb qxbVar = zxbVar.m;
        char d = kk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                kyb kybVar = p0c.a;
                if (d != '>') {
                    if (d != 65535) {
                        qxbVar.f.append(d);
                        return;
                    }
                    zxbVar.l(this);
                    zxbVar.j();
                    zxbVar.c = kybVar;
                    return;
                }
                zxbVar.m(this);
                zxbVar.j();
                zxbVar.c = kybVar;
                return;
            }
            zxbVar.c = p0c.w0;
            return;
        }
        zxbVar.m(this);
        qxbVar.f.append((char) 65533);
    }
}
