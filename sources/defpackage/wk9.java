package defpackage;

import java.util.ArrayList;
public final class wk9 extends yk9 implements e93 {
    public final j8a f;

    public wk9(is4 is4Var, bv5 bv5Var, j8a j8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, bv5Var, j8aVar, arrayList, arrayList2, arrayList3);
        this.f = j8aVar;
    }

    @Override
    public final long A0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override
    public final long F(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override
    public final long P1() {
        return this.f.d;
    }

    @Override
    public final long T(long j, long j2) {
        j8a j8aVar = this.f;
        if (j8aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = j8aVar.c(j, j2) + j8aVar.d(j, j2);
        return (j8aVar.f(c, j) + j8aVar.h(c)) - j8aVar.i;
    }

    @Override
    public final sb9 V(long j) {
        return this.f.i(this, j);
    }

    @Override
    public final long Z1(long j) {
        return this.f.e(j);
    }

    @Override
    public final long c(long j) {
        return this.f.h(j);
    }

    @Override
    public final long g2(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override
    public final boolean i1() {
        return this.f.j();
    }

    @Override
    public final long y(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override
    public final e93 b() {
        return this;
    }
}
