package defpackage;
public final class wl2 extends ss4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public wl2(a2c a2cVar, long j, long j2, boolean z) {
        super(a2cVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new xl2(j, 2, j2);
        }
        boolean z2 = false;
        if (a2cVar.h() == 1) {
            z1c m = a2cVar.m(0, new z1c(), 0L);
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
    public final x1c f(int i, x1c x1cVar, boolean z) {
        this.e.f(0, x1cVar, z);
        long j = x1cVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = x1cVar.a;
        Object obj2 = x1cVar.b;
        ha haVar = ha.c;
        x1cVar.h(obj, obj2, 0, j3, j, x1cVar.f);
        return x1cVar;
    }

    @Override
    public final z1c m(int i, z1c z1cVar, long j) {
        this.e.m(0, z1cVar, 0L);
        long j2 = z1cVar.o;
        long j3 = this.f;
        z1cVar.o = j2 + j3;
        z1cVar.l = this.h;
        z1cVar.h = this.i;
        long j4 = z1cVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            z1cVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            z1cVar.k = max - j3;
        }
        long i0 = gmc.i0(j3);
        long j6 = z1cVar.d;
        if (j6 != -9223372036854775807L) {
            z1cVar.d = j6 + i0;
        }
        long j7 = z1cVar.e;
        if (j7 != -9223372036854775807L) {
            z1cVar.e = j7 + i0;
        }
        return z1cVar;
    }
}
