package defpackage;
public final class yv5 implements f8a {
    public final long a;
    public final long b;
    public final int c;
    public final xv5 d;

    public yv5(long j, long j2, long j3) {
        this.d = new xv5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = q5f.a(j3 - j2, j);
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
    public final long c(long j) {
        xv5 xv5Var = this.d;
        qd qdVar = xv5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.g0(smc.c(xv5Var.a, j));
    }

    @Override
    public final boolean d() {
        return this.d.d();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final z7a f(long j) {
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
