package defpackage;
public final class x1a extends y1a {
    public final long d;
    public final long e;

    public x1a(v49 v49Var, long j, long j2, long j3, long j4) {
        super(v49Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final y1a a() {
        return new x1a(this.a, this.b, 0L, this.d, this.e);
    }
}
