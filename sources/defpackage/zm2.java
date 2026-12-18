package defpackage;
public final class zm2 extends rw4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public zm2(uac uacVar, long j, long j2, boolean z) {
        super(uacVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new an2(j, 2, j2);
        }
        boolean z2 = false;
        if (uacVar.h() == 1) {
            tac m = uacVar.m(0, new tac(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new an2(1);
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
        throw new an2(0);
    }

    @Override
    public final rac f(int i, rac racVar, boolean z) {
        this.e.f(0, racVar, z);
        long j = racVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = racVar.a;
        Object obj2 = racVar.b;
        ha haVar = ha.c;
        racVar.h(obj, obj2, 0, j3, j, racVar.f);
        return racVar;
    }

    @Override
    public final tac m(int i, tac tacVar, long j) {
        this.e.m(0, tacVar, 0L);
        long j2 = tacVar.o;
        long j3 = this.f;
        tacVar.o = j2 + j3;
        tacVar.l = this.h;
        tacVar.h = this.i;
        long j4 = tacVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            tacVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            tacVar.k = max - j3;
        }
        long n0 = ovc.n0(j3);
        long j6 = tacVar.d;
        if (j6 != -9223372036854775807L) {
            tacVar.d = j6 + n0;
        }
        long j7 = tacVar.e;
        if (j7 != -9223372036854775807L) {
            tacVar.e = j7 + n0;
        }
        return tacVar;
    }
}
