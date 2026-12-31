package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class yba implements sy, ry {
    public static final qq4 A;
    public static final qq4 B;
    public final wd9 a;
    public final hs5 b;
    public final k49 c;
    public final qy d;
    public final u9f e;
    public final zjb f;
    public final HashMap g;
    public final HashMap h;
    public final tr5 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public sy n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public qq4 t;
    public qq4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        pq4 pq4Var = new pq4();
        pq4Var.s = rj7.n("audio/mp4a-latm");
        pq4Var.O = 44100;
        pq4Var.M = 2;
        A = new qq4(pq4Var);
        pq4 pq4Var2 = new pq4();
        pq4Var2.z = 16;
        pq4Var2.A = 16;
        pq4Var2.s = rj7.n("image/raw");
        pq4Var2.K = jm2.i;
        B = new qq4(pq4Var2);
    }

    public yba(uw3 uw3Var, va3 va3Var, qy qyVar, u9f u9fVar, Looper looper) {
        boolean z;
        boolean z2;
        hs5 hs5Var = uw3Var.b;
        this.b = hs5Var;
        wd9 wd9Var = uw3Var.a;
        if (!hs5Var.contains(-2)) {
            ?? pr5Var = new pr5(4);
            mp4 listIterator = wd9Var.listIterator(0);
            while (listIterator.hasNext()) {
                tw3 tw3Var = (tw3) listIterator.next();
                if (tw3.d(tw3Var.a)) {
                    pr5Var.c(tw3Var);
                } else {
                    sw3 a = tw3Var.a();
                    if (!tw3Var.b && hs5Var.contains(1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a.b = z;
                    if (!tw3Var.c && hs5Var.contains(2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a.c = z2;
                    pr5Var.c(new tw3(a));
                }
            }
            wd9Var = pr5Var.g();
        }
        this.a = wd9Var;
        k49 k49Var = new k49(this, va3Var, false, (byte) 7);
        this.c = k49Var;
        this.d = qyVar;
        this.e = u9fVar;
        this.f = new zjb(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new pr5(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = k49Var.r((tw3) wd9Var.get(0), looper, this, qyVar);
    }

    @Override
    public final void a(b94 b94Var) {
        this.e.a(b94Var);
    }

    @Override
    public final int b(d50 d50Var) {
        int b = this.n.b(d50Var);
        int i = this.a.d;
        if (i != 1 && b != 0) {
            int b0 = pjf.b0(this.m, i);
            if (b == 2) {
                b0 += d50Var.a / i;
            }
            d50Var.a = b0;
            return 2;
        }
        return b;
    }

    @Override
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override
    public final zr5 e() {
        return this.n.e();
    }

    @Override
    public final void f(long j) {
        boolean z;
        if (j == -9223372036854775807L && !j()) {
            z = false;
        } else {
            z = true;
        }
        a7i.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", z);
        this.x = ((tw3) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override
    public final boolean g(int i, qq4 qq4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2 = 0;
        boolean z6 = false;
        if (qdi.b(qq4Var.t) == 1) {
            z = true;
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = y93.a;
        synchronized (y93.class) {
        }
        if (z) {
            this.t = qq4Var;
        } else {
            this.u = qq4Var;
        }
        if (!this.l) {
            if (z) {
                z5 = this.p;
            } else {
                z5 = this.q;
            }
            if (z5) {
                return z5;
            }
            if ((i & 1) != 0) {
                z6 = true;
            }
            a7i.f(z6);
            return z5;
        }
        if (this.j.get() == 1) {
            if (this.b.contains(1) && !z) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.b.contains(2) && z) {
                z3 = true;
                z2 = z4;
            } else {
                z3 = false;
                z2 = z4;
            }
        } else {
            z2 = false;
            z3 = false;
        }
        if (!this.o) {
            int i3 = this.j.get();
            if (z2 || z3) {
                i2 = 1;
            }
            this.e.c(i3 + i2);
            this.o = true;
        }
        boolean g = this.e.g(i, qq4Var);
        if (z) {
            this.p = g;
        } else {
            this.q = g;
        }
        if (z2) {
            this.e.g(2, A);
            this.p = true;
        }
        if (z3) {
            this.e.g(2, B);
            this.q = true;
        }
        return g;
    }

    public final void h() {
        int i = this.r;
        wd9 wd9Var = this.a;
        int i2 = wd9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            tw3 tw3Var = (tw3) wd9Var.get(i3);
            zr5 e = this.n.e();
            this.i.c(new d94(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        xba xbaVar = (xba) this.g.get(2);
        xbaVar.getClass();
        if (xbaVar.a.e(bitmap, new vt2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new s2a(this, bitmap, (byte) 11), 10L);
        } else {
            xbaVar.f();
        }
    }

    public final boolean j() {
        if (this.m == this.a.d - 1) {
            return true;
        }
        return false;
    }

    public final void k(int i, qq4 qq4Var) {
        dy7 dy7Var = (dy7) this.h.get(Integer.valueOf(i));
        if (dy7Var == null) {
            return;
        }
        tw3 tw3Var = (tw3) this.a.get(this.m);
        long j = this.w;
        if (tw3.d(tw3Var.a) && i == 1) {
            qq4Var = null;
        }
        dy7Var.c(tw3Var, j, qq4Var, j());
    }

    @Override
    public final xba d(qq4 qq4Var) {
        String str;
        xba xbaVar;
        int b = qdi.b(qq4Var.t);
        pjf.M(b);
        LinkedHashMap linkedHashMap = y93.a;
        synchronized (y93.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            sw9 d = this.e.d(qq4Var);
            if (d == null) {
                return null;
            }
            xbaVar = new xba(this, d, b);
            this.g.put(Integer.valueOf(b), xbaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    u9f u9fVar = this.e;
                    pq4 a = A.a();
                    a.s = rj7.n("audio/raw");
                    a.P = 2;
                    sw9 d2 = u9fVar.d(new qq4(a));
                    d2.getClass();
                    this.g.put(1, new xba(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    sw9 d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new xba(this, d3, 2));
                }
            }
        } else {
            if (b == 1) {
                str = "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true.";
            } else {
                str = "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            }
            xbaVar = (xba) this.g.get(Integer.valueOf(b));
            a7i.l(xbaVar, str);
        }
        k(b, qq4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new d5a(this, (byte) 11));
                return xbaVar;
            }
            k(1, null);
        }
        return xbaVar;
    }

    @Override
    public final void release() {
        this.n.release();
        this.v = true;
    }

    @Override
    public final void start() {
        this.n.start();
        if (this.a.d <= 1) {
            return;
        }
        this.e.getClass();
    }
}
