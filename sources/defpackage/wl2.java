package defpackage;
public final class wl2 extends vs4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public wl2(l2c l2cVar, long j, long j2, boolean z) {
        super(l2cVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new xl2(j, 2, j2);
        }
        boolean z2 = false;
        if (l2cVar.h() == 1) {
            k2c m = l2cVar.m(0, new k2c(), 0L);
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
    public final i2c f(int i, i2c i2cVar, boolean z) {
        this.e.f(0, i2cVar, z);
        long j = i2cVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = i2cVar.a;
        Object obj2 = i2cVar.b;
        ha haVar = ha.c;
        i2cVar.h(obj, obj2, 0, j3, j, i2cVar.f);
        return i2cVar;
    }

    @Override
    public final k2c m(int i, k2c k2cVar, long j) {
        this.e.m(0, k2cVar, 0L);
        long j2 = k2cVar.o;
        long j3 = this.f;
        k2cVar.o = j2 + j3;
        k2cVar.l = this.h;
        k2cVar.h = this.i;
        long j4 = k2cVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            k2cVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            k2cVar.k = max - j3;
        }
        long i0 = smc.i0(j3);
        long j6 = k2cVar.d;
        if (j6 != -9223372036854775807L) {
            k2cVar.d = j6 + i0;
        }
        long j7 = k2cVar.e;
        if (j7 != -9223372036854775807L) {
            k2cVar.e = j7 + i0;
        }
        return k2cVar;
    }
}
