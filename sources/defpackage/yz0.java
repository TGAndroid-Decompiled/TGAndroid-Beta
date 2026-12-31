package defpackage;

import android.os.SystemClock;
public final class yz0 implements jx7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public yz0(long j, int i) {
        boolean z;
        if (((vk) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        this.a = j;
        this.b = j + i;
    }

    public final tc4 a(int i, long j) {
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
        tc4 tc4Var = (tc4) this.c;
        if (z) {
            str = "opened";
        } else {
            str = "neighbour";
        }
        return new tc4(tc4Var.a, tc4Var.b, str);
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((k60) ((db3) this.d).r).getClass();
            synchronized (i60.s) {
                if (i60.u > 0) {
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
    public final long f(ec3 ec3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override
    public final a3a h() {
        boolean z;
        if (this.a != -1) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        return new ke0((mm4) this.c, this.a, (byte) 1);
    }

    @Override
    public final void v(long j) {
        long[] jArr = (long[]) ((nw3) this.d).b;
        this.b = jArr[pjf.f(jArr, j, true)];
    }

    public yz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public yz0(db3 db3Var) {
        this.d = db3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
