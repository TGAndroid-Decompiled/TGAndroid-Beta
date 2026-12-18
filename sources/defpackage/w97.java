package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class w97 {
    public static final lra B = new lra(1);
    public static final sxb C = rlf.a(new f60((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final u97 c;
    public final t97 d;
    public final e4g e;
    public final Context f;
    public final pb7 g;
    public final na7 h;
    public final String i;
    public final pra j;
    public final x87 k;
    public final Handler l;
    public final tl0 m;
    public final q97 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final hp9 r;
    public yv8 s;
    public cw8 t;
    public hc4 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final hp9 y;
    public final hp9 z;

    public w97(x87 x87Var, Context context, String str, rv8 rv8Var, hp9 hp9Var, hp9 hp9Var2, hp9 hp9Var3, e4g e4gVar, Bundle bundle, Bundle bundle2, tl0 tl0Var) {
        v0e.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ovc.a + "]");
        this.k = x87Var;
        this.f = context;
        this.i = str;
        this.y = hp9Var;
        this.z = hp9Var2;
        this.r = hp9Var3;
        this.e = e4gVar;
        this.A = bundle2;
        this.m = tl0Var;
        this.p = true;
        this.q = true;
        pb7 pb7Var = new pb7(this);
        this.g = pb7Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = rv8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = yv8.H;
        this.c = new u97(this, B0);
        this.d = new t97(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        na7 na7Var = new na7(this, build, handler, bundle, hp9Var, hp9Var2, t87.f, t87.h, bundle2);
        this.h = na7Var;
        this.j = new pra(Process.myUid(), context.getPackageName(), pb7Var, bundle, ((e97) na7Var.p.a).c.b);
        cw8 cw8Var = new cw8(rv8Var);
        this.t = cw8Var;
        ovc.c0(handler, new ps6(this, cw8Var, (byte) 25));
        this.w = (short) 3000;
        this.n = new q97(this, (byte) 1);
        ovc.c0(handler, new q97(this, (byte) 2));
    }

    public static boolean j(v87 v87Var) {
        if (v87Var != null && Objects.equals(v87Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w97.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final uj6 b(v87 v87Var, vw6 vw6Var) {
        int i;
        uj6 uj6Var;
        pb7 pb7Var = this.g;
        try {
            s01 V = pb7Var.b.V(v87Var);
            if (V != null) {
                jpa a = V.a(B);
                i = a.n;
                uj6Var = a;
            } else if (!g(v87Var)) {
                return l9f.c(new lra(-100));
            } else {
                i = 0;
                uj6Var = l9f.c(new lra(0));
            }
            u87 u87Var = v87Var.e;
            if (u87Var != null) {
                Bundle bundle = Bundle.EMPTY;
                u87Var.a(i, (mqa) vw6Var.b);
            }
            return uj6Var;
        } catch (DeadObjectException unused) {
            pb7Var.b.k0(v87Var);
            return l9f.c(new lra(-100));
        } catch (RemoteException e) {
            v0e.h("MediaSessionImpl", "Exception in " + v87Var, e);
            return l9f.c(new lra(-1));
        }
    }

    public final void c(v87 v87Var, v97 v97Var) {
        int i;
        pb7 pb7Var = this.g;
        try {
            s01 V = pb7Var.b.V(v87Var);
            if (V != null) {
                i = V.d();
            } else if (g(v87Var)) {
                i = 0;
            } else {
                return;
            }
            u87 u87Var = v87Var.e;
            if (u87Var != null) {
                v97Var.f(u87Var, i);
            }
        } catch (DeadObjectException unused) {
            pb7Var.b.k0(v87Var);
        } catch (RemoteException e) {
            v0e.h("MediaSessionImpl", "Exception in " + v87Var, e);
        }
    }

    public final void d(v97 v97Var) {
        uz5 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            c((v87) P.get(i), v97Var);
        }
        try {
            v97Var.f(this.h.l, 0);
        } catch (RemoteException e) {
            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final v87 e() {
        t();
        uz5 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            v87 v87Var = (v87) P.get(i);
            if (h(v87Var)) {
                return v87Var;
            }
        }
        return null;
    }

    public final void f(nv8 nv8Var) {
        this.c.a(false, false);
        d(new vw6(nv8Var, (byte) 5));
        try {
            u80 u80Var = this.h.l;
            gk3 gk3Var = this.s.s;
            u80Var.n();
        } catch (RemoteException e) {
            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(v87 v87Var) {
        if (!this.g.b.b0(v87Var) && !this.h.g.b0(v87Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(v87 v87Var) {
        if (!Objects.equals(v87Var.a.a.a, this.f.getPackageName()) || v87Var.b == 0 || !new Bundle(v87Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final uj6 k(v87 v87Var, hp9 hp9Var) {
        q(v87Var);
        this.e.getClass();
        return e4g.m(hp9Var);
    }

    public final uj6 l(v87 v87Var) {
        nqa nqaVar;
        nv8 nv8Var;
        uz5 q;
        uz5 uz5Var;
        uz5 uz5Var2;
        uz5 q2;
        if (this.x && j(v87Var)) {
            na7 na7Var = this.h;
            na7Var.getClass();
            nqa nqaVar2 = nqa.b;
            nv8 nv8Var2 = nv8.b;
            nqa nqaVar3 = na7Var.z;
            nqaVar3.getClass();
            nv8 nv8Var3 = na7Var.A;
            nv8Var3.getClass();
            if (!na7Var.y.isEmpty()) {
                uz5 uz5Var3 = na7Var.y;
                if (uz5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = uz5.q(uz5Var3);
                }
                uz5Var2 = q2;
                uz5Var = null;
            } else {
                uz5 uz5Var4 = na7Var.x;
                if (uz5Var4 == null) {
                    q = null;
                } else {
                    q = uz5.q(uz5Var4);
                }
                uz5Var = q;
                uz5Var2 = null;
            }
            return l9f.c(new t87(nqaVar3, nv8Var3, uz5Var, uz5Var2, null));
        }
        this.e.getClass();
        Object obj = x87.c;
        x87 x87Var = this.k;
        t87 t87Var = x87Var.b;
        if (t87Var == null) {
            Bundle m = xv2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            nqa nqaVar4 = nqa.b;
            nv8 nv8Var4 = nv8.b;
            nqa nqaVar5 = nqa.b;
            nqaVar5.getClass();
            nv8 nv8Var5 = nv8.b;
            nv8Var5.getClass();
            t87 t87Var2 = new t87(nqaVar5, nv8Var5, null, null, m);
            x87Var.b = t87Var2;
            t87Var = t87Var2;
        }
        Bundle bundle = t87Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (v87Var.d) {
                nqaVar = t87.f;
                nv8Var = t87.h;
            } else {
                nqaVar = t87.g;
                nv8Var = t87.i;
            }
            return ovc.m0(l9f.c(new t87(nqaVar, nv8Var, null, null, null)), new mt6(this, v87Var, (byte) 3));
        }
        s(v87Var, t87Var);
        return l9f.c(t87Var);
    }

    public final jz5 m(v87 v87Var) {
        q(v87Var);
        this.e.getClass();
        return l9f.c(new lra(-6));
    }

    public final void n(v87 v87Var) {
        q(v87Var);
        this.e.getClass();
    }

    public final msa o(v87 v87Var, hp9 hp9Var, final int i, final long j) {
        q(v87Var);
        this.e.getClass();
        return ovc.m0(e4g.m(hp9Var), new py() {
            @Override
            public final uj6 apply(Object obj) {
                return l9f.c(new w87((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        v0e.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ovc.a + "] [" + h57.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            t97 t97Var = this.d;
            qs6 qs6Var = t97Var.a;
            if (qs6Var != null) {
                t97Var.removeCallbacks(qs6Var);
                t97Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                v0e.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ovc.c0(this.l, new qs6(this, atomicBoolean, countDownLatch, (byte) 12));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        v0e.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final v87 q(v87 v87Var) {
        v87 e;
        if (this.x && j(v87Var) && (e = e()) != null) {
            return e;
        }
        return v87Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        q97 q97Var = this.n;
        handler.removeCallbacks(q97Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(q97Var, j);
            }
        }
    }

    public final void s(v87 v87Var, t87 t87Var) {
        if (h(v87Var)) {
            t87Var.getClass();
            boolean z = true;
            this.x = true;
            uz5 uz5Var = t87Var.d;
            x87 x87Var = this.k;
            if (uz5Var == null) {
                w97 w97Var = x87Var.a;
                w97Var.t();
                uz5Var = w97Var.z;
            }
            boolean isEmpty = uz5Var.isEmpty();
            na7 na7Var = this.h;
            if (isEmpty) {
                uz5 uz5Var2 = t87Var.c;
                if (uz5Var2 == null) {
                    w97 w97Var2 = x87Var.a;
                    w97Var2.t();
                    uz5Var2 = w97Var2.y;
                }
                na7Var.x = uz5Var2;
            } else {
                na7Var.y = uz5Var;
                na7Var.p0();
            }
            nqa nqaVar = t87Var.a;
            nv8 nv8Var = t87Var.b;
            if (na7Var.A.a(17) == nv8Var.a(17)) {
                z = false;
            }
            na7Var.z = nqaVar;
            na7Var.A = nv8Var;
            if (!na7Var.y.isEmpty()) {
                na7Var.p0();
            }
            w97 w97Var3 = na7Var.j;
            if (z) {
                w97Var3.t();
                na7Var.m0(new ia7(na7Var, w97Var3.t, (byte) 0));
                return;
            }
            w97Var3.t();
            na7Var.q0(w97Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        wzb.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
