package defpackage;

import android.os.SystemClock;
public final class yg2 implements ds6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((ipb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((ipb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(pn8 pn8Var) {
        if (this.c) {
            a(k());
        }
        this.e = pn8Var;
    }

    @Override
    public final pn8 j() {
        return (pn8) this.e;
    }

    @Override
    public final long k() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((ipb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            pn8 pn8Var = (pn8) this.e;
            if (pn8Var.a == 1.0f) {
                j = wkc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * pn8Var.c;
            }
            return j + j2;
        }
        return j2;
    }

    @Override
    public final boolean l() {
        return false;
    }
}
