package defpackage;
public final class w5b extends or4 {
    public final j4a b;
    public final oi2 c;

    public w5b(oi2 oi2Var, j4a j4aVar, j4a j4aVar2) {
        super(j4aVar);
        this.c = oi2Var;
        this.b = j4aVar2;
    }

    @Override
    public final i4a e(long j) {
        i4a e = this.b.e(j);
        l4a l4aVar = e.a;
        long j2 = l4aVar.a;
        long j3 = l4aVar.b;
        long j4 = this.c.b;
        l4a l4aVar2 = new l4a(j2, j3 + j4);
        l4a l4aVar3 = e.b;
        return new i4a(l4aVar2, new l4a(l4aVar3.a, l4aVar3.b + j4));
    }
}
