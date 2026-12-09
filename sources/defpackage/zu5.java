package defpackage;
public final class zu5 implements b7a {
    public final long a;
    public final long b;
    public final int c;
    public final yu5 d;

    public zu5(long j, long j2, long j3) {
        this.d = new yu5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = o3f.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.b;
    }

    @Override
    public final long b() {
        return this.a;
    }

    @Override
    public final boolean c() {
        return this.d.c();
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final long e(long j) {
        yu5 yu5Var = this.d;
        qd qdVar = yu5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.i0(wkc.c(yu5Var.a, j));
    }

    @Override
    public final v6a f(long j) {
        return this.d.f(j);
    }

    @Override
    public final int g() {
        return this.c;
    }

    @Override
    public final long h() {
        return this.d.c;
    }
}
