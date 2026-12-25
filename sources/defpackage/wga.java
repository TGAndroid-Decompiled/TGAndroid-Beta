package defpackage;
public final class wga extends xga {
    public final long d;
    public final long e;

    public wga(ij9 ij9Var, long j, long j2, long j3, long j4) {
        super(ij9Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final xga a() {
        return new wga(this.a, this.b, 0L, this.d, this.e);
    }
}
