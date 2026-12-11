package defpackage;

import android.os.SystemClock;
public final class xg2 implements cs6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((epb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (!this.c) {
            ((epb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
            this.c = true;
        }
    }

    @Override
    public final void c(fn8 fn8Var) {
        if (this.c) {
            a(k());
        }
        this.e = fn8Var;
    }

    @Override
    public final fn8 j() {
        return (fn8) this.e;
    }

    @Override
    public final long k() {
        long j;
        long j2 = this.a;
        if (this.c) {
            ((epb) this.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            fn8 fn8Var = (fn8) this.e;
            if (fn8Var.a == 1.0f) {
                j = nkc.T(elapsedRealtime);
            } else {
                j = elapsedRealtime * fn8Var.c;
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
