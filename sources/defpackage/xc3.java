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
public final class xc3 implements qt3 {
    public final List a;
    public final i84 b;
    public final fj2 c;
    public final ad3 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final gz2 h;
    public final lff i;
    public final cn8 j;
    public final dl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public vc3 s;
    public tu4 t;
    public pt3 u;
    public byte[] v;
    public byte[] w;
    public g84 x;
    public xu4 y;
    public h84 z;

    public xc3(UUID uuid, i84 i84Var, fj2 fj2Var, ad3 ad3Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, dl4 dl4Var, Looper looper, lff lffVar, cn8 cn8Var) {
        this.l = uuid;
        this.c = fj2Var;
        this.d = ad3Var;
        this.b = i84Var;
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
        this.k = dl4Var;
        this.h = new gz2();
        this.i = lffVar;
        this.j = cn8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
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
    public final void c(tt3 tt3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            vnd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = dkc.a;
            d1Var.removeCallbacksAndMessages(null);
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
                this.b.m(bArr);
                this.v = null;
            }
        }
        if (tt3Var != null) {
            this.h.i(tt3Var);
            if (this.h.h(tt3Var) == 0) {
                tt3Var.e();
            }
        }
        ad3 ad3Var = this.d;
        int i3 = this.q;
        bd3 bd3Var = (bd3) ad3Var.b;
        if (i3 == 1 && bd3Var.F > 0 && bd3Var.w != -9223372036854775807L) {
            bd3Var.E.add(this);
            Handler handler = bd3Var.K;
            handler.getClass();
            handler.postAtTime(new ge2(this, (byte) 29), this, SystemClock.uptimeMillis() + bd3Var.w);
        } else if (i3 == 0) {
            bd3Var.x.remove(this);
            if (bd3Var.H == this) {
                bd3Var.H = null;
            }
            if (bd3Var.I == this) {
                bd3Var.I = null;
            }
            fj2 fj2Var = bd3Var.n;
            HashSet hashSet = (HashSet) fj2Var.b;
            hashSet.remove(this);
            if (((xc3) fj2Var.c) == this) {
                fj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    xc3 xc3Var = (xc3) hashSet.iterator().next();
                    fj2Var.c = xc3Var;
                    h84 e = xc3Var.b.e();
                    xc3Var.z = e;
                    vc3 vc3Var = xc3Var.s;
                    String str2 = dkc.a;
                    e.getClass();
                    vc3Var.getClass();
                    vc3Var.obtainMessage(1, new wc3(ze6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e)).sendToTarget();
                }
            }
            if (bd3Var.w != -9223372036854775807L) {
                Handler handler2 = bd3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                bd3Var.E.remove(this);
            }
        }
        bd3Var.i();
    }

    @Override
    public final void d(tt3 tt3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            vnd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (tt3Var != null) {
            gz2 gz2Var = this.h;
            synchronized (gz2Var.a) {
                ArrayList arrayList = new ArrayList(gz2Var.d);
                arrayList.add(tt3Var);
                gz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) gz2Var.b.get(tt3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(gz2Var.c);
                    hashSet.add(tt3Var);
                    gz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = gz2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(tt3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            u4f.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new vc3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (tt3Var != null && k() && this.h.h(tt3Var) == 1) {
            tt3Var.c(this.p);
        }
        bd3 bd3Var = (bd3) this.d.b;
        if (bd3Var.w != -9223372036854775807L) {
            bd3Var.E.remove(this);
            Handler handler = bd3Var.K;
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
        return this.b.z(str, bArr);
    }

    @Override
    public final pt3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final tu4 h() {
        p();
        return this.t;
    }

    public final void i(ov2 ov2Var) {
        Set<tt3> set;
        gz2 gz2Var = this.h;
        synchronized (gz2Var.a) {
            set = gz2Var.c;
        }
        for (tt3 tt3Var : set) {
            ov2Var.accept(tt3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc3.j(boolean):void");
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
        Set<tt3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = dkc.A(dkc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !cse.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof cic) {
                        i2 = 6001;
                    } else if (th instanceof yc3) {
                        i2 = 6003;
                    } else if (th instanceof f26) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            hb8.i();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new pt3(i2, th);
        vnd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            gz2 gz2Var = this.h;
            synchronized (gz2Var.a) {
                set = gz2Var.c;
            }
            for (tt3 tt3Var : set) {
                tt3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!cse.c(th) && !cse.b(th)) {
                throw ((Error) th);
            }
        } else {
            du3.e("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !cse.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.K(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new xu4((byte) 7);
                List list = this.a;
                if (list != null) {
                    ys5.q(list);
                }
            }
            g84 s = this.b.s(bArr, this.a, i, this.g);
            this.x = s;
            vc3 vc3Var = this.s;
            String str = dkc.a;
            s.getClass();
            vc3Var.getClass();
            vc3Var.obtainMessage(2, new wc3(ze6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), s)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            vnd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
