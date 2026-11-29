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
public final class vz6 {
    public static final zca B = new zca(1);
    public static final mib C = z2f.a(new l50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final tz6 c;
    public final sz6 d;
    public final bnf e;
    public final Context f;
    public final p17 g;
    public final n07 h;
    public final String i;
    public final dda j;
    public final wy6 k;
    public final Handler l;
    public final xk0 m;
    public final pz6 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final bc9 r;
    public vi8 s;
    public zi8 t;
    public iq6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final bc9 y;
    public final bc9 z;

    public vz6(wy6 wy6Var, Context context, String str, oi8 oi8Var, bc9 bc9Var, bc9 bc9Var2, bc9 bc9Var3, bnf bnfVar, Bundle bundle, Bundle bundle2, xk0 xk0Var) {
        rid.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ifc.a + "]");
        this.k = wy6Var;
        this.f = context;
        this.i = str;
        this.y = bc9Var;
        this.z = bc9Var2;
        this.r = bc9Var3;
        this.e = bnfVar;
        this.A = bundle2;
        this.m = xk0Var;
        this.p = true;
        this.q = true;
        p17 p17Var = new p17(this);
        this.g = p17Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = oi8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = vi8.H;
        this.c = new tz6(this, B0);
        this.d = new sz6(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        n07 n07Var = new n07(this, build, handler, bundle, bc9Var, bc9Var2, sy6.f, sy6.h, bundle2);
        this.h = n07Var;
        this.j = new dda(Process.myUid(), context.getPackageName(), p17Var, bundle, ((dz6) n07Var.p.b).c.b);
        zi8 zi8Var = new zi8(oi8Var);
        this.t = zi8Var;
        ifc.X(handler, new mp6(this, zi8Var, (byte) 13));
        this.w = (short) 3000;
        this.n = new pz6(this, (byte) 1);
        ifc.X(handler, new pz6(this, (byte) 2));
    }

    public static boolean j(uy6 uy6Var) {
        if (uy6Var != null && Objects.equals(uy6Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz6.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final v96 b(uy6 uy6Var, lh6 lh6Var) {
        int i;
        v96 v96Var;
        p17 p17Var = this.g;
        try {
            vz0 Q = p17Var.b.Q(uy6Var);
            if (Q != null) {
                cba a = Q.a(B);
                i = a.n;
                v96Var = a;
            } else if (!g(uy6Var)) {
                return pqe.c(new zca(-100));
            } else {
                i = 0;
                v96Var = pqe.c(new zca(0));
            }
            ty6 ty6Var = uy6Var.e;
            if (ty6Var != null) {
                Bundle bundle = Bundle.EMPTY;
                ty6Var.a(i, (aca) lh6Var.b);
            }
            return v96Var;
        } catch (DeadObjectException unused) {
            p17Var.b.g0(uy6Var);
            return pqe.c(new zca(-100));
        } catch (RemoteException e) {
            rid.g("MediaSessionImpl", "Exception in " + uy6Var, e);
            return pqe.c(new zca(-1));
        }
    }

    public final void c(uy6 uy6Var, uz6 uz6Var) {
        int i;
        p17 p17Var = this.g;
        try {
            vz0 Q = p17Var.b.Q(uy6Var);
            if (Q != null) {
                i = Q.d();
            } else if (g(uy6Var)) {
                i = 0;
            } else {
                return;
            }
            ty6 ty6Var = uy6Var.e;
            if (ty6Var != null) {
                uz6Var.c(ty6Var, i);
            }
        } catch (DeadObjectException unused) {
            p17Var.b.g0(uy6Var);
        } catch (RemoteException e) {
            rid.g("MediaSessionImpl", "Exception in " + uy6Var, e);
        }
    }

    public final void d(uz6 uz6Var) {
        kq5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            c((uy6) L.get(i), uz6Var);
        }
        try {
            uz6Var.c(this.h.l, 0);
        } catch (RemoteException e) {
            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final uy6 e() {
        t();
        kq5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            uy6 uy6Var = (uy6) L.get(i);
            if (h(uy6Var)) {
                return uy6Var;
            }
        }
        return null;
    }

    public final void f(ki8 ki8Var) {
        this.c.a(false, false);
        d(new lh6(ki8Var, (byte) 7));
        try {
            a80 a80Var = this.h.l;
            fg3 fg3Var = this.s.s;
            a80Var.n();
        } catch (RemoteException e) {
            rid.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(uy6 uy6Var) {
        if (!this.g.b.W(uy6Var) && !this.h.g.W(uy6Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(uy6 uy6Var) {
        if (!Objects.equals(uy6Var.a.a.a, this.f.getPackageName()) || uy6Var.b == 0 || !new Bundle(uy6Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final v96 k(uy6 uy6Var, bc9 bc9Var) {
        q(uy6Var);
        this.e.getClass();
        return bnf.G(bc9Var);
    }

    public final v96 l(uy6 uy6Var) {
        bca bcaVar;
        ki8 ki8Var;
        kq5 q;
        kq5 kq5Var;
        kq5 kq5Var2;
        kq5 q2;
        if (this.x && j(uy6Var)) {
            n07 n07Var = this.h;
            n07Var.getClass();
            bca bcaVar2 = bca.b;
            ki8 ki8Var2 = ki8.b;
            bca bcaVar3 = n07Var.z;
            bcaVar3.getClass();
            ki8 ki8Var3 = n07Var.A;
            ki8Var3.getClass();
            if (!n07Var.y.isEmpty()) {
                kq5 kq5Var3 = n07Var.y;
                if (kq5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = kq5.q(kq5Var3);
                }
                kq5Var2 = q2;
                kq5Var = null;
            } else {
                kq5 kq5Var4 = n07Var.x;
                if (kq5Var4 == null) {
                    q = null;
                } else {
                    q = kq5.q(kq5Var4);
                }
                kq5Var = q;
                kq5Var2 = null;
            }
            return pqe.c(new sy6(bcaVar3, ki8Var3, kq5Var, kq5Var2, null));
        }
        this.e.getClass();
        Object obj = wy6.c;
        wy6 wy6Var = this.k;
        sy6 sy6Var = wy6Var.b;
        if (sy6Var == null) {
            Bundle l = ht2.l("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            bca bcaVar4 = bca.b;
            ki8 ki8Var4 = ki8.b;
            bca bcaVar5 = bca.b;
            bcaVar5.getClass();
            ki8 ki8Var5 = ki8.b;
            ki8Var5.getClass();
            sy6 sy6Var2 = new sy6(bcaVar5, ki8Var5, null, null, l);
            wy6Var.b = sy6Var2;
            sy6Var = sy6Var2;
        }
        Bundle bundle = sy6Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (uy6Var.d) {
                bcaVar = sy6.f;
                ki8Var = sy6.h;
            } else {
                bcaVar = sy6.g;
                ki8Var = sy6.i;
            }
            return ifc.h0(pqe.c(new sy6(bcaVar, ki8Var, null, null, null)), new qo6(this, uy6Var, (byte) 1));
        }
        s(uy6Var, sy6Var);
        return pqe.c(sy6Var);
    }

    public final yp5 m(uy6 uy6Var) {
        q(uy6Var);
        this.e.getClass();
        return pqe.c(new zca(-6));
    }

    public final void n(uy6 uy6Var) {
        q(uy6Var);
        this.e.getClass();
    }

    public final zda o(uy6 uy6Var, bc9 bc9Var, final int i, final long j) {
        q(uy6Var);
        this.e.getClass();
        return ifc.h0(bnf.G(bc9Var), new ny() {
            @Override
            public final v96 apply(Object obj) {
                return pqe.c(new vy6((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        rid.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ifc.a + "] [" + ev6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            sz6 sz6Var = this.d;
            aj6 aj6Var = sz6Var.a;
            if (aj6Var != null) {
                sz6Var.removeCallbacks(aj6Var);
                sz6Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                rid.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ifc.X(this.l, new aj6(this, atomicBoolean, countDownLatch, (byte) 10));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        rid.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final uy6 q(uy6 uy6Var) {
        uy6 e;
        if (this.x && j(uy6Var) && (e = e()) != null) {
            return e;
        }
        return uy6Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        pz6 pz6Var = this.n;
        handler.removeCallbacks(pz6Var);
        if (this.q && j > 0) {
            if (this.t.i() || this.t.e()) {
                handler.postDelayed(pz6Var, j);
            }
        }
    }

    public final void s(uy6 uy6Var, sy6 sy6Var) {
        if (h(uy6Var)) {
            sy6Var.getClass();
            boolean z = true;
            this.x = true;
            kq5 kq5Var = sy6Var.d;
            wy6 wy6Var = this.k;
            if (kq5Var == null) {
                vz6 vz6Var = wy6Var.a;
                vz6Var.t();
                kq5Var = vz6Var.z;
            }
            boolean isEmpty = kq5Var.isEmpty();
            n07 n07Var = this.h;
            if (isEmpty) {
                kq5 kq5Var2 = sy6Var.c;
                if (kq5Var2 == null) {
                    vz6 vz6Var2 = wy6Var.a;
                    vz6Var2.t();
                    kq5Var2 = vz6Var2.y;
                }
                n07Var.x = kq5Var2;
            } else {
                n07Var.y = kq5Var;
                n07Var.p0();
            }
            bca bcaVar = sy6Var.a;
            ki8 ki8Var = sy6Var.b;
            if (n07Var.A.a(17) == ki8Var.a(17)) {
                z = false;
            }
            n07Var.z = bcaVar;
            n07Var.A = ki8Var;
            if (!n07Var.y.isEmpty()) {
                n07Var.p0();
            }
            vz6 vz6Var3 = n07Var.j;
            if (z) {
                vz6Var3.t();
                n07Var.m0(new h07(n07Var, vz6Var3.t, (byte) 0));
                return;
            }
            vz6Var3.t();
            n07Var.q0(vz6Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        okb.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
