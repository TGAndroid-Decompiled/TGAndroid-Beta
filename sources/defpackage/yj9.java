package defpackage;

import java.util.ArrayList;
public final class yj9 extends ak9 implements s83 {
    public final f7a f;

    public yj9(ur4 ur4Var, cu5 cu5Var, f7a f7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ur4Var, cu5Var, f7aVar, arrayList, arrayList2, arrayList3);
        this.f = f7aVar;
    }

    @Override
    public final long I(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final boolean R() {
        return this.f.j();
    }

    @Override
    public final long U() {
        return this.f.d;
    }

    @Override
    public final long X(long j) {
        return this.f.e(j);
    }

    @Override
    public final long Z(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final long e(long j) {
        return this.f.h(j);
    }

    @Override
    public final long j(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final long r(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long u(long j, long j2) {
        f7a f7aVar = this.f;
        if (f7aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = f7aVar.c(j, j2) + f7aVar.d(j, j2);
        return (f7aVar.f(c, j) + f7aVar.h(c)) - f7aVar.i;
    }

    @Override
    public final ua9 v(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final s83 b() {
        return this;
    }
}
