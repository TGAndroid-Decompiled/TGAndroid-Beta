package defpackage;
public final class wl2 extends us4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public wl2(h2c h2cVar, long j, long j2, boolean z) {
        super(h2cVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new xl2(j, 2, j2);
        }
        boolean z2 = false;
        if (h2cVar.h() == 1) {
            g2c m = h2cVar.m(0, new g2c(), 0L);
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
    public final e2c f(int i, e2c e2cVar, boolean z) {
        this.e.f(0, e2cVar, z);
        long j = e2cVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = e2cVar.a;
        Object obj2 = e2cVar.b;
        ha haVar = ha.c;
        e2cVar.h(obj, obj2, 0, j3, j, e2cVar.f);
        return e2cVar;
    }

    @Override
    public final g2c m(int i, g2c g2cVar, long j) {
        this.e.m(0, g2cVar, 0L);
        long j2 = g2cVar.o;
        long j3 = this.f;
        g2cVar.o = j2 + j3;
        g2cVar.l = this.h;
        g2cVar.h = this.i;
        long j4 = g2cVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            g2cVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            g2cVar.k = max - j3;
        }
        long i0 = nmc.i0(j3);
        long j6 = g2cVar.d;
        if (j6 != -9223372036854775807L) {
            g2cVar.d = j6 + i0;
        }
        long j7 = g2cVar.e;
        if (j7 != -9223372036854775807L) {
            g2cVar.e = j7 + i0;
        }
        return g2cVar;
    }
}
