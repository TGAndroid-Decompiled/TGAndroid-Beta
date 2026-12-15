package defpackage;
public final class vv5 implements c8a {
    public final long a;
    public final long b;
    public final int c;
    public final uv5 d;

    public vv5(long j, long j2, long j3) {
        this.d = new uv5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = m5f.a(j3 - j2, j);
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
        uv5 uv5Var = this.d;
        qd qdVar = uv5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.g0(nmc.c(uv5Var.a, j));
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
    public final w7a f(long j) {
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
