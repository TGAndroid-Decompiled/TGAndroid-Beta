package defpackage;
public class zx2 implements aha {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;

    public zx2(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
            return;
        }
        long j3 = j - j2;
        this.d = j3;
        this.f = ((Math.max(0L, j3) << 3) * 1000000) / i;
    }

    @Override
    public final boolean c() {
        if (this.d == -1 && !this.g) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        return this.h;
    }

    @Override
    public zga e(long j) {
        long j2 = this.d;
        int i = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
        long j3 = this.b;
        if (i == 0 && !this.g) {
            cha chaVar = new cha(0L, j3);
            return new zga(chaVar, chaVar);
        }
        int i2 = this.e;
        long j4 = this.c;
        long j5 = (((i2 * j) / 8000000) / j4) * j4;
        if (i != 0) {
            j5 = Math.min(j5, j2 - j4);
        }
        long max = Math.max(j5, 0L) + j3;
        long max2 = ((Math.max(0L, max - j3) << 3) * 1000000) / i2;
        cha chaVar2 = new cha(max2, max);
        if (i != 0 && max2 < j) {
            long j6 = max + j4;
            if (j6 < this.a) {
                return new zga(chaVar2, new cha(((Math.max(0L, j6 - j3) << 3) * 1000000) / i2, j6));
            }
        }
        return new zga(chaVar2, chaVar2);
    }

    @Override
    public long h() {
        return this.f;
    }
}
