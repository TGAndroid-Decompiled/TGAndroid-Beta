package defpackage;
public enum w1c extends p2c {
    public w1c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        k0c k0cVar = p2c.a;
        if (j) {
            zzbVar.l(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        } else if (jl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            jl1Var.a();
        } else if (jl1Var.m('>')) {
            zzbVar.j();
            zzbVar.a(k0cVar);
        } else if (jl1Var.l("PUBLIC")) {
            zzbVar.c = p2c.s0;
        } else if (jl1Var.l("SYSTEM")) {
            zzbVar.c = p2c.y0;
        } else {
            zzbVar.m(this);
            zzbVar.a(p2c.D0);
        }
    }
}
