package defpackage;
public final class z3b extends zp4 {
    public final r2a b;
    public final ih2 c;

    public z3b(ih2 ih2Var, r2a r2aVar, r2a r2aVar2) {
        super(r2aVar);
        this.c = ih2Var;
        this.b = r2aVar2;
    }

    @Override
    public final q2a e(long j) {
        q2a e = this.b.e(j);
        t2a t2aVar = e.a;
        long j2 = t2aVar.a;
        long j3 = t2aVar.b;
        long j4 = this.c.b;
        t2a t2aVar2 = new t2a(j2, j3 + j4);
        t2a t2aVar3 = e.b;
        return new q2a(t2aVar2, new t2a(t2aVar3.a, t2aVar3.b + j4));
    }
}
