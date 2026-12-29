package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class xfg {
    public static final Object i = new Object();
    public final zl6 a;
    public final int b;
    public final String c;
    public ifg g;
    public o9g h;
    public long e = -1;
    public long f = 0;
    public final yi9 d = new yi9(Looper.getMainLooper(), (byte) 3);

    public xfg(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new zl6("RequestTracker", str);
    }

    public final void a(long j, ifg ifgVar) {
        ifg ifgVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            ifgVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = ifgVar;
            this.f = currentTimeMillis;
        }
        if (ifgVar2 != null) {
            ifgVar2.v(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            o9g o9gVar = this.h;
            if (o9gVar != null) {
                this.d.removeCallbacks(o9gVar);
            }
            o9g o9gVar2 = new o9g(this, (byte) 3);
            this.h = o9gVar2;
            this.d.postDelayed(o9gVar2, this.b);
        }
    }

    public final void b(long j, int i2, w2g w2gVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, w2gVar, "request " + j + " completed");
            }
        }
    }

    public final boolean c(long j) {
        boolean z;
        synchronized (i) {
            long j2 = this.e;
            z = false;
            if (j2 != -1 && j2 == j) {
                z = true;
            }
        }
        return z;
    }

    public final boolean d() {
        boolean z;
        synchronized (i) {
            if (this.e != -1) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void e(int i2, w2g w2gVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                ifg ifgVar = this.g;
                ryh.h(ifgVar);
                ifgVar.i0(this.c, this.e, i2, w2gVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                o9g o9gVar = this.h;
                if (o9gVar != null) {
                    this.d.removeCallbacks(o9gVar);
                    this.h = null;
                }
            }
        }
    }

    public final boolean f(int i2) {
        synchronized (i) {
            if (d()) {
                Locale locale = Locale.ROOT;
                long j = this.e;
                e(i2, null, "clearing request " + j);
                return true;
            }
            return false;
        }
    }
}
