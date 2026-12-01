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
public final class zb3 implements qs3 {
    public final List a;
    public final j74 b;
    public final ni2 c;
    public final vr9 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final iy2 h;
    public final rcf i;
    public final yk8 j;
    public final wj4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public xb3 s;
    public mt4 t;
    public ps3 u;
    public byte[] v;
    public byte[] w;
    public h74 x;
    public li4 y;
    public i74 z;

    public zb3(UUID uuid, j74 j74Var, ni2 ni2Var, vr9 vr9Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, wj4 wj4Var, Looper looper, rcf rcfVar, yk8 yk8Var) {
        this.l = uuid;
        this.c = ni2Var;
        this.d = vr9Var;
        this.b = j74Var;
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
        this.k = wj4Var;
        this.h = new iy2();
        this.i = rcfVar;
        this.j = yk8Var;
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
    public final void c(ts3 ts3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            bld.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = mhc.a;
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
                this.b.l(bArr);
                this.v = null;
            }
        }
        if (ts3Var != null) {
            this.h.i(ts3Var);
            if (this.h.h(ts3Var) == 0) {
                ts3Var.e();
            }
        }
        vr9 vr9Var = this.d;
        int i3 = this.q;
        cc3 cc3Var = (cc3) vr9Var.b;
        if (i3 == 1 && cc3Var.F > 0 && cc3Var.w != -9223372036854775807L) {
            cc3Var.E.add(this);
            Handler handler = cc3Var.K;
            handler.getClass();
            handler.postAtTime(new od2(this, (byte) 29), this, SystemClock.uptimeMillis() + cc3Var.w);
        } else if (i3 == 0) {
            cc3Var.x.remove(this);
            if (cc3Var.H == this) {
                cc3Var.H = null;
            }
            if (cc3Var.I == this) {
                cc3Var.I = null;
            }
            ni2 ni2Var = cc3Var.n;
            HashSet hashSet = (HashSet) ni2Var.b;
            hashSet.remove(this);
            if (((zb3) ni2Var.c) == this) {
                ni2Var.c = null;
                if (!hashSet.isEmpty()) {
                    zb3 zb3Var = (zb3) hashSet.iterator().next();
                    ni2Var.c = zb3Var;
                    i74 d = zb3Var.b.d();
                    zb3Var.z = d;
                    xb3 xb3Var = zb3Var.s;
                    String str2 = mhc.a;
                    d.getClass();
                    xb3Var.getClass();
                    xb3Var.obtainMessage(1, new yb3(od6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (cc3Var.w != -9223372036854775807L) {
                Handler handler2 = cc3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                cc3Var.E.remove(this);
            }
        }
        cc3Var.i();
    }

    @Override
    public final void d(ts3 ts3Var) {
        int i;
        p();
        boolean z = false;
        if (this.q < 0) {
            bld.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (ts3Var != null) {
            iy2 iy2Var = this.h;
            synchronized (iy2Var.a) {
                ArrayList arrayList = new ArrayList(iy2Var.d);
                arrayList.add(ts3Var);
                iy2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) iy2Var.b.get(ts3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(iy2Var.c);
                    hashSet.add(ts3Var);
                    iy2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = iy2Var.b;
                if (num != null) {
                    i = num.intValue() + 1;
                } else {
                    i = 1;
                }
                hashMap.put(ts3Var, Integer.valueOf(i));
            }
        }
        int i2 = this.q + 1;
        this.q = i2;
        if (i2 == 1) {
            if (this.p == 2) {
                z = true;
            }
            y1f.p(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new xb3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (ts3Var != null && k() && this.h.h(ts3Var) == 1) {
            ts3Var.c(this.p);
        }
        cc3 cc3Var = (cc3) this.d.b;
        if (cc3Var.w != -9223372036854775807L) {
            cc3Var.E.remove(this);
            Handler handler = cc3Var.K;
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
    public final ps3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override
    public final mt4 h() {
        p();
        return this.t;
    }

    public final void i(ru2 ru2Var) {
        Set<ts3> set;
        iy2 iy2Var = this.h;
        synchronized (iy2Var.a) {
            set = iy2Var.c;
        }
        for (ts3 ts3Var : set) {
            ru2Var.accept(ts3Var);
        }
    }

    public final void j(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb3.j(boolean):void");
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
        Set<ts3> set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = mhc.A(mhc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !jpe.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof lfc) {
                        i2 = 6001;
                    } else if (th instanceof ac3) {
                        i2 = 6003;
                    } else if (th instanceof v06) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            af8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new ps3(i2, th);
        bld.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            iy2 iy2Var = this.h;
            synchronized (iy2Var.a) {
                set = iy2Var.c;
            }
            for (ts3 ts3Var : set) {
                ts3Var.d((Exception) th);
            }
        } else if (th instanceof Error) {
            if (!jpe.c(th) && !jpe.b(th)) {
                throw ((Error) th);
            }
        } else {
            dt3.f("Unexpected Throwable subclass", th);
            return;
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        int i;
        if (!(th instanceof NotProvisionedException) && !jpe.b(th)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            l(i, th);
            return;
        }
        this.c.M(this);
    }

    public final boolean n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb3.n():boolean");
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new li4((byte) 10);
                List list = this.a;
                if (list != null) {
                    or5.q(list);
                }
            }
            h74 u = this.b.u(bArr, this.a, i, this.g);
            this.x = u;
            xb3 xb3Var = this.s;
            String str = mhc.a;
            u.getClass();
            xb3Var.getClass();
            xb3Var.obtainMessage(2, new yb3(od6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), u)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            bld.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
