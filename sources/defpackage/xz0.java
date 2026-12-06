package defpackage;

import android.os.SystemClock;
public final class xz0 implements zx7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public xz0(long j, int i) {
        boolean z;
        if (((bk) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        this.a = j;
        this.b = j + i;
    }

    @Override
    public final c6a C() {
        boolean z;
        if (this.a != -1) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        return new td0((kn4) this.c, this.a, (byte) 1);
    }

    public final ld4 a(int i, long j) {
        boolean z;
        String str;
        boolean z2;
        if (j != 0 && j == this.a) {
            z = true;
        } else {
            z = false;
        }
        for (int i2 : (int[]) this.d) {
            if (i2 == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            z |= z2;
        }
        ld4 ld4Var = (ld4) this.c;
        if (z) {
            str = "opened";
        } else {
            str = "neighbour";
        }
        return new ld4(ld4Var.a, ld4Var.b, str);
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((p50) ((nc3) this.d).r).getClass();
            synchronized (n50.s) {
                if (n50.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                this.a = 200 + elapsedRealtime;
            }
        }
        long j = this.a;
        if (j != -9223372036854775807L && elapsedRealtime >= j) {
            Exception exc2 = (Exception) this.c;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.c;
            this.c = null;
            this.a = -9223372036854775807L;
            this.b = -9223372036854775807L;
            throw exc3;
        }
        this.b = elapsedRealtime + 50;
    }

    @Override
    public final long o(hd3 hd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override
    public final void o0(long j) {
        long[] jArr = (long[]) ((e27) this.d).b;
        this.b = jArr[dkc.f(jArr, j, true)];
    }

    public xz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public xz0(nc3 nc3Var) {
        this.d = nc3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
