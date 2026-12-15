package defpackage;
public final class y9b extends rs4 {
    public final u7a b;
    public final jj2 c;

    public y9b(jj2 jj2Var, u7a u7aVar, u7a u7aVar2) {
        super(u7aVar);
        this.c = jj2Var;
        this.b = u7aVar2;
    }

    @Override
    public final t7a f(long j) {
        t7a f = this.b.f(j);
        w7a w7aVar = f.a;
        long j2 = w7aVar.a;
        long j3 = w7aVar.b;
        long j4 = this.c.b;
        w7a w7aVar2 = new w7a(j2, j3 + j4);
        w7a w7aVar3 = f.b;
        return new t7a(w7aVar2, new w7a(w7aVar3.a, w7aVar3.b + j4));
    }
}
