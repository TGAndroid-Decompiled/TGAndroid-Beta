package defpackage;
public final class wib extends sx4 {
    public final iga b;
    public final nl2 c;

    public wib(nl2 nl2Var, iga igaVar, iga igaVar2) {
        super(igaVar);
        this.c = nl2Var;
        this.b = igaVar2;
    }

    @Override
    public final hga f(long j) {
        hga f = this.b.f(j);
        kga kgaVar = f.a;
        long j2 = kgaVar.a;
        long j3 = kgaVar.b;
        long j4 = this.c.b;
        kga kgaVar2 = new kga(j2, j3 + j4);
        kga kgaVar3 = f.b;
        return new hga(kgaVar2, new kga(kgaVar3.a, kgaVar3.b + j4));
    }
}
