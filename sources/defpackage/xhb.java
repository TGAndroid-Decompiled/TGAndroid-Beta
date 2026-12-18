package defpackage;
public final class xhb extends qw4 {
    public final sfa b;
    public final mk2 c;

    public xhb(mk2 mk2Var, sfa sfaVar, sfa sfaVar2) {
        super(sfaVar);
        this.c = mk2Var;
        this.b = sfaVar2;
    }

    @Override
    public final rfa f(long j) {
        rfa f = this.b.f(j);
        ufa ufaVar = f.a;
        long j2 = ufaVar.a;
        long j3 = ufaVar.b;
        long j4 = this.c.b;
        ufa ufaVar2 = new ufa(j2, j3 + j4);
        ufa ufaVar3 = f.b;
        return new rfa(ufaVar2, new ufa(ufaVar3.a, ufaVar3.b + j4));
    }
}
