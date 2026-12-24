package defpackage;
public final class wl2 extends vs4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public wl2(y4c y4cVar, long j, long j2, boolean z) {
        super(y4cVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new xl2(j, 2, j2);
        }
        boolean z2 = false;
        if (y4cVar.h() == 1) {
            x4c m = y4cVar.m(0, new x4c(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new xl2(1);
            }
            if (i == 0) {
                max = m.l;
            } else {
                max = Math.max(0L, j2);
            }
            long j3 = m.l;
            int i2 = (j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1));
            if (i2 != 0) {
                max = max > j3 ? j3 : max;
                if (max2 > max) {
                    max2 = max;
                }
            }
            this.f = max2;
            this.g = max;
            int i3 = (max > (-9223372036854775807L) ? 1 : (max == (-9223372036854775807L) ? 0 : -1));
            this.h = i3 != 0 ? max - max2 : -9223372036854775807L;
            if (m.h && (i3 == 0 || (i2 != 0 && max == j3))) {
                z2 = true;
            }
            this.i = z2;
            return;
        }
        throw new xl2(0);
    }

    @Override
    public final v4c f(int i, v4c v4cVar, boolean z) {
        this.e.f(0, v4cVar, z);
        long j = v4cVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = v4cVar.a;
        Object obj2 = v4cVar.b;
        ha haVar = ha.c;
        v4cVar.h(obj, obj2, 0, j3, j, v4cVar.f);
        return v4cVar;
    }

    @Override
    public final x4c m(int i, x4c x4cVar, long j) {
        this.e.m(0, x4cVar, 0L);
        long j2 = x4cVar.o;
        long j3 = this.f;
        x4cVar.o = j2 + j3;
        x4cVar.l = this.h;
        x4cVar.h = this.i;
        long j4 = x4cVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            x4cVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            x4cVar.k = max - j3;
        }
        long i0 = spc.i0(j3);
        long j6 = x4cVar.d;
        if (j6 != -9223372036854775807L) {
            x4cVar.d = j6 + i0;
        }
        long j7 = x4cVar.e;
        if (j7 != -9223372036854775807L) {
            x4cVar.e = j7 + i0;
        }
        return x4cVar;
    }
}
