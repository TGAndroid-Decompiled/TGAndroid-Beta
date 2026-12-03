package defpackage;
public enum x0c extends p2c {
    public x0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        u0c u0cVar = p2c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            zzbVar.f(d);
                            zzbVar.c = u0cVar;
                            return;
                        }
                        zzbVar.l(this);
                        zzbVar.c = p2c.a;
                        return;
                    }
                    zzbVar.f(d);
                    zzbVar.c = p2c.f;
                    return;
                }
                zzbVar.f(d);
                zzbVar.c = p2c.V;
                return;
            }
            zzbVar.f(d);
            return;
        }
        zzbVar.m(this);
        zzbVar.f((char) 65533);
        zzbVar.c = u0cVar;
    }
}
