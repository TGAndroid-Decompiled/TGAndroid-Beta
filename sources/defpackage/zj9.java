package defpackage;

import java.util.ArrayList;
public final class zj9 extends bk9 implements j83 {
    public final q7a f;

    public zj9(dt4 dt4Var, dv5 dv5Var, q7a q7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(dt4Var, dv5Var, q7aVar, arrayList, arrayList2, arrayList3);
        this.f = q7aVar;
    }

    @Override
    public final long C(long j, long j2) {
        q7a q7aVar = this.f;
        if (q7aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = q7aVar.c(j, j2) + q7aVar.d(j, j2);
        return (q7aVar.f(c, j) + q7aVar.h(c)) - q7aVar.i;
    }

    @Override
    public final cb9 D(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final boolean F0() {
        return this.f.j();
    }

    @Override
    public final long L0() {
        return this.f.d;
    }

    @Override
    public final long M0(long j) {
        return this.f.e(j);
    }

    @Override
    public final long b(long j) {
        return this.f.h(j);
    }

    @Override
    public final long h1(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long p0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final long q(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final long x(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final j83 c() {
        return this;
    }
}
