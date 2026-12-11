package defpackage;
public final class yu5 implements v6a {
    public final long a;
    public final long b;
    public final int c;
    public final xu5 d;

    public yu5(long j, long j2, long j3) {
        this.d = new xu5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = f3f.a(j3 - j2, j);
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
        xu5 xu5Var = this.d;
        pd pdVar = xu5Var.b;
        if (pdVar.b == 0) {
            return -9223372036854775807L;
        }
        return pdVar.i0(nkc.c(xu5Var.a, j));
    }

    @Override
    public final p6a f(long j) {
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
