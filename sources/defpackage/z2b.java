package defpackage;
public final class z2b extends zp4 {
    public final s1a b;
    public final gi2 c;

    public z2b(gi2 gi2Var, s1a s1aVar, s1a s1aVar2) {
        super(s1aVar);
        this.c = gi2Var;
        this.b = s1aVar2;
    }

    @Override
    public final r1a e(long j) {
        r1a e = this.b.e(j);
        u1a u1aVar = e.a;
        long j2 = u1aVar.a;
        long j3 = u1aVar.b;
        long j4 = this.c.b;
        u1a u1aVar2 = new u1a(j2, j3 + j4);
        u1a u1aVar3 = e.b;
        return new r1a(u1aVar2, new u1a(u1aVar3.a, u1aVar3.b + j4));
    }
}
