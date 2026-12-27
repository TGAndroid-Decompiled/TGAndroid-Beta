package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
public final class zf3 implements zx3 {
    public final List a;
    public final bd4 b;
    public final sa7 c;
    public final g4a d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final u13 h;
    public final yhg i;
    public final ex8 j;
    public final mq4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public xf3 s;
    public p05 t;
    public yx3 u;
    public byte[] v;
    public byte[] w;
    public zc4 x;
    public zo4 y;
    public ad4 z;

    public zf3(UUID uuid, bd4 bd4Var, sa7 sa7Var, g4a g4aVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, mq4 mq4Var, Looper looper, yhg yhgVar, ex8 ex8Var) {
        this.l = uuid;
        this.c = sa7Var;
        this.d = g4aVar;
        this.b = bd4Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = DesugarCollections.unmodifiableList(list);
        }
        this.g = hashMap;
        this.k = mq4Var;
        this.h = new u13();
        this.i = yhgVar;
        this.j = ex8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override
    public final UUID a() {
        p();
        return this.l;
    }

    @Override
    public final boolean b() {
        p();
        return this.e;
    }

    @Override
    public final void c(cy3 cy3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            rmf.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = ghe.a;
            c1Var.removeCallbacksAndMessages(null);
            this.s.b();
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            synchronized (this.o) {
                this.y = null;
            }
            this.z = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.p(bArr);
                this.v = null;
            }
        }
        if (cy3Var != null) {
            this.h.g(cy3Var);
            if (this.h.c(cy3Var) == 0) {
                cy3Var.e();
            }
        }
        g4a g4aVar = this.d;
        int i3 = this.q;
        dg3 dg3Var = (dg3) g4aVar.b;
        if (i3 == 1 && dg3Var.I > 0 && dg3Var.w != -9223372036854775807L) {
            dg3Var.H.add(this);
            Handler handler = dg3Var.N;
            handler.getClass();
            handler.postAtTime(new bg3(this, (byte) 1), this, SystemClock.uptimeMillis() + dg3Var.w);
        } else if (i3 == 0) {
            dg3Var.x.remove(this);
            if (dg3Var.K == this) {
                dg3Var.K = null;
            }
            if (dg3Var.L == this) {
                dg3Var.L = null;
            }
            sa7 sa7Var = dg3Var.n;
            HashSet hashSet = (HashSet) sa7Var.b;
            hashSet.remove(this);
            if (((zf3) sa7Var.c) == this) {
                sa7Var.c = null;
                if (!hashSet.isEmpty()) {
                    zf3 zf3Var = (zf3) hashSet.iterator().next();
                    sa7Var.c = zf3Var;
                    ad4 c = zf3Var.b.c();
                    zf3Var.z = c;
                    xf3 xf3Var = zf3Var.s;
                    String str2 = ghe.a;
                    c.getClass();
                    xf3Var.getClass();
                    xf3Var.obtainMessage(1, new yf3(kn6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (dg3Var.w != -9223372036854775807L) {
                Handler handler2 = dg3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                dg3Var.H.remove(this);
            }
        }
        dg3Var.i();
    }

    @Override
    public final void d(cy3 cy3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            rmf.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (cy3Var != null) {
            u13 u13Var = this.h;
            synchronized (u13Var.a) {
                ArrayList arrayList = new ArrayList(u13Var.d);
                arrayList.add(cy3Var);
                u13Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) u13Var.b.get(cy3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(u13Var.c);
                    hashSet.add(cy3Var);
                    u13Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = u13Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(cy3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            i4h.q(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new xf3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (cy3Var != null && k() && this.h.c(cy3Var) == 1) {
            cy3Var.c(this.p);
        }
        dg3 dg3Var = (dg3) this.d.b;
        if (dg3Var.w != -9223372036854775807L) {
            dg3Var.H.remove(this);
            Handler handler = dg3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override
    public final int e() {
        p();
        return this.p;
    }

    @Override
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.D(str, bArr);
    }

    @Override
    public final yx3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final p05 h() {
        p();
        return this.t;
    }

    public final void i(fy2 fy2Var) {
        Set<cy3> set;
        u13 u13Var = this.h;
        synchronized (u13Var.a) {
            set = u13Var.c;
        }
        for (cy3 cy3Var : set) {
            fy2Var.accept(cy3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf3.j(boolean):void");
    }

    public final boolean k() {
        byte b = this.p;
        if (b != 3 && b != 4) {
            return false;
        }
        return true;
    }

    public final void l(int i, Throwable th) {
        int i2;
        Set<cy3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = ghe.C(ghe.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !org.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof vee) {
                        i2 = 6001;
                    } else if (th instanceof ag3) {
                        i2 = 6003;
                    } else if (th instanceof na6) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            lf8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new yx3(i2, th);
        rmf.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            u13 u13Var = this.h;
            synchronized (u13Var.a) {
                set = u13Var.c;
            }
            for (cy3 cy3Var : set) {
                cy3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!org.c(th) && !org.b(th)) {
                throw ((Error) th);
            }
        } else {
            bv3.e("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !org.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.E(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new zo4((byte) 12);
                List list = this.a;
                if (list != null) {
                    t06.q(list);
                }
            }
            zc4 y = this.b.y(bArr, this.a, i, this.g);
            this.x = y;
            xf3 xf3Var = this.s;
            String str = ghe.a;
            y.getClass();
            xf3Var.getClass();
            xf3Var.obtainMessage(2, new yf3(kn6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), y)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            rmf.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
