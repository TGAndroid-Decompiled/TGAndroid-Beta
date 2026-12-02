package defpackage;
public final class x5b extends pr4 {
    public final k4a b;
    public final oi2 c;

    public x5b(oi2 oi2Var, k4a k4aVar, k4a k4aVar2) {
        super(k4aVar);
        this.c = oi2Var;
        this.b = k4aVar2;
    }

    @Override
    public final j4a e(long j) {
        j4a e = this.b.e(j);
        m4a m4aVar = e.a;
        long j2 = m4aVar.a;
        long j3 = m4aVar.b;
        long j4 = this.c.b;
        m4a m4aVar2 = new m4a(j2, j3 + j4);
        m4a m4aVar3 = e.b;
        return new j4a(m4aVar2, new m4a(m4aVar3.a, m4aVar3.b + j4));
    }
}
