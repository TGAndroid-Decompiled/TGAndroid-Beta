package defpackage;
public final class x4a extends y4a {
    public final long d;
    public final long e;

    public x4a(x79 x79Var, long j, long j2, long j3, long j4) {
        super(x79Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final y4a a() {
        return new x4a(this.a, this.b, 0L, this.d, this.e);
    }
}
