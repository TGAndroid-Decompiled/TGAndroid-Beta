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
public final class w17 {
    public static final tfa B = new tfa(1);
    public static final ilb C = i6f.a(new j50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final u17 c;
    public final t17 d;
    public final jqf e;
    public final Context f;
    public final q37 g;
    public final o27 h;
    public final String i;
    public final xfa j;
    public final w07 k;
    public final Handler l;
    public final wk0 m;
    public final q17 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final te9 r;
    public ql8 s;
    public ul8 t;
    public js6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final te9 y;
    public final te9 z;

    public w17(w07 w07Var, Context context, String str, jl8 jl8Var, te9 te9Var, te9 te9Var2, te9 te9Var3, jqf jqfVar, Bundle bundle, Bundle bundle2, wk0 wk0Var) {
        amd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + hic.a + "]");
        this.k = w07Var;
        this.f = context;
        this.i = str;
        this.y = te9Var;
        this.z = te9Var2;
        this.r = te9Var3;
        this.e = jqfVar;
        this.A = bundle2;
        this.m = wk0Var;
        this.p = true;
        this.q = true;
        q37 q37Var = new q37(this);
        this.g = q37Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = jl8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = ql8.H;
        this.c = new u17(this, B0);
        this.d = new t17(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        o27 o27Var = new o27(this, build, handler, bundle, te9Var, te9Var2, s07.f, s07.h, bundle2);
        this.h = o27Var;
        this.j = new xfa(Process.myUid(), context.getPackageName(), q37Var, bundle, ((e17) o27Var.p.b).c.b);
        ul8 ul8Var = new ul8(jl8Var);
        this.t = ul8Var;
        hic.X(handler, new nr6(this, ul8Var, (byte) 12));
        this.w = (short) 3000;
        this.n = new q17(this, (byte) 1);
        hic.X(handler, new q17(this, (byte) 2));
    }

    public static boolean j(u07 u07Var) {
        if (u07Var != null && Objects.equals(u07Var.a.a.a, "com.android.systemui")) {
            return true;
        }
        return false;
    }

    public final boolean a(android.view.KeyEvent r8, boolean r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w17.a(android.view.KeyEvent, boolean, boolean):boolean");
    }

    public final wb6 b(u07 u07Var, bq6 bq6Var) {
        int i;
        wb6 wb6Var;
        q37 q37Var = this.g;
        try {
            uz0 S = q37Var.b.S(u07Var);
            if (S != null) {
                wda a = S.a(B);
                i = a.n;
                wb6Var = a;
            } else if (!g(u07Var)) {
                return due.c(new tfa(-100));
            } else {
                i = 0;
                wb6Var = due.c(new tfa(0));
            }
            t07 t07Var = u07Var.e;
            if (t07Var != null) {
                Bundle bundle = Bundle.EMPTY;
                t07Var.a(i, (uea) bq6Var.b);
            }
            return wb6Var;
        } catch (DeadObjectException unused) {
            q37Var.b.k0(u07Var);
            return due.c(new tfa(-100));
        } catch (RemoteException e) {
            amd.g("MediaSessionImpl", "Exception in " + u07Var, e);
            return due.c(new tfa(-1));
        }
    }

    public final void c(u07 u07Var, v17 v17Var) {
        int i;
        q37 q37Var = this.g;
        try {
            uz0 S = q37Var.b.S(u07Var);
            if (S != null) {
                i = S.d();
            } else if (g(u07Var)) {
                i = 0;
            } else {
                return;
            }
            t07 t07Var = u07Var.e;
            if (t07Var != null) {
                v17Var.b(t07Var, i);
            }
        } catch (DeadObjectException unused) {
            q37Var.b.k0(u07Var);
        } catch (RemoteException e) {
            amd.g("MediaSessionImpl", "Exception in " + u07Var, e);
        }
    }

    public final void d(v17 v17Var) {
        ks5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            c((u07) M.get(i), v17Var);
        }
        try {
            v17Var.b(this.h.l, 0);
        } catch (RemoteException e) {
            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final u07 e() {
        t();
        ks5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            u07 u07Var = (u07) M.get(i);
            if (h(u07Var)) {
                return u07Var;
            }
        }
        return null;
    }

    public final void f(fl8 fl8Var) {
        this.c.a(false, false);
        d(new bq6(fl8Var, (byte) 4));
        try {
            y70 y70Var = this.h.l;
            wg3 wg3Var = this.s.s;
            y70Var.n();
        } catch (RemoteException e) {
            amd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(u07 u07Var) {
        if (!this.g.b.Y(u07Var) && !this.h.g.Y(u07Var)) {
            return false;
        }
        return true;
    }

    public final boolean h(u07 u07Var) {
        if (!Objects.equals(u07Var.a.a.a, this.f.getPackageName()) || u07Var.b == 0 || !new Bundle(u07Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false)) {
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

    public final wb6 k(u07 u07Var, te9 te9Var) {
        q(u07Var);
        this.e.getClass();
        return jqf.I(te9Var);
    }

    public final wb6 l(u07 u07Var) {
        vea veaVar;
        fl8 fl8Var;
        ks5 q;
        ks5 ks5Var;
        ks5 ks5Var2;
        ks5 q2;
        if (this.x && j(u07Var)) {
            o27 o27Var = this.h;
            o27Var.getClass();
            vea veaVar2 = vea.b;
            fl8 fl8Var2 = fl8.b;
            vea veaVar3 = o27Var.z;
            veaVar3.getClass();
            fl8 fl8Var3 = o27Var.A;
            fl8Var3.getClass();
            if (!o27Var.y.isEmpty()) {
                ks5 ks5Var3 = o27Var.y;
                if (ks5Var3 == null) {
                    q2 = null;
                } else {
                    q2 = ks5.q(ks5Var3);
                }
                ks5Var2 = q2;
                ks5Var = null;
            } else {
                ks5 ks5Var4 = o27Var.x;
                if (ks5Var4 == null) {
                    q = null;
                } else {
                    q = ks5.q(ks5Var4);
                }
                ks5Var = q;
                ks5Var2 = null;
            }
            return due.c(new s07(veaVar3, fl8Var3, ks5Var, ks5Var2, null));
        }
        this.e.getClass();
        Object obj = w07.c;
        w07 w07Var = this.k;
        s07 s07Var = w07Var.b;
        if (s07Var == null) {
            Bundle k = zt2.k("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            vea veaVar4 = vea.b;
            fl8 fl8Var4 = fl8.b;
            vea veaVar5 = vea.b;
            veaVar5.getClass();
            fl8 fl8Var5 = fl8.b;
            fl8Var5.getClass();
            s07 s07Var2 = new s07(veaVar5, fl8Var5, null, null, k);
            w07Var.b = s07Var2;
            s07Var = s07Var2;
        }
        Bundle bundle = s07Var.e;
        if (bundle != null && bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            if (u07Var.d) {
                veaVar = s07.f;
                fl8Var = s07.h;
            } else {
                veaVar = s07.g;
                fl8Var = s07.i;
            }
            return hic.h0(due.c(new s07(veaVar, fl8Var, null, null, null)), new rq6(this, u07Var, (byte) 1));
        }
        s(u07Var, s07Var);
        return due.c(s07Var);
    }

    public final yr5 m(u07 u07Var) {
        q(u07Var);
        this.e.getClass();
        return due.c(new tfa(-6));
    }

    public final void n(u07 u07Var) {
        q(u07Var);
        this.e.getClass();
    }

    public final tga o(u07 u07Var, te9 te9Var, final int i, final long j) {
        q(u07Var);
        this.e.getClass();
        return hic.h0(jqf.I(te9Var), new zx() {
            @Override
            public final wb6 apply(Object obj) {
                return due.c(new v07((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        amd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + hic.a + "] [" + ex6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            t17 t17Var = this.d;
            kl6 kl6Var = t17Var.a;
            if (kl6Var != null) {
                t17Var.removeCallbacks(kl6Var);
                t17Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                amd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                hic.X(this.l, new kl6(this, atomicBoolean, countDownLatch, (byte) 9));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        amd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final u07 q(u07 u07Var) {
        u07 e;
        if (this.x && j(u07Var) && (e = e()) != null) {
            return e;
        }
        return u07Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        q17 q17Var = this.n;
        handler.removeCallbacks(q17Var);
        if (this.q && j > 0) {
            if (this.t.g() || this.t.f()) {
                handler.postDelayed(q17Var, j);
            }
        }
    }

    public final void s(u07 u07Var, s07 s07Var) {
        if (h(u07Var)) {
            s07Var.getClass();
            boolean z = true;
            this.x = true;
            ks5 ks5Var = s07Var.d;
            w07 w07Var = this.k;
            if (ks5Var == null) {
                w17 w17Var = w07Var.a;
                w17Var.t();
                ks5Var = w17Var.z;
            }
            boolean isEmpty = ks5Var.isEmpty();
            o27 o27Var = this.h;
            if (isEmpty) {
                ks5 ks5Var2 = s07Var.c;
                if (ks5Var2 == null) {
                    w17 w17Var2 = w07Var.a;
                    w17Var2.t();
                    ks5Var2 = w17Var2.y;
                }
                o27Var.x = ks5Var2;
            } else {
                o27Var.y = ks5Var;
                o27Var.p0();
            }
            vea veaVar = s07Var.a;
            fl8 fl8Var = s07Var.b;
            if (o27Var.A.a(17) == fl8Var.a(17)) {
                z = false;
            }
            o27Var.z = veaVar;
            o27Var.A = fl8Var;
            if (!o27Var.y.isEmpty()) {
                o27Var.p0();
            }
            w17 w17Var3 = o27Var.j;
            if (z) {
                w17Var3.t();
                o27Var.m0(new i27(o27Var, w17Var3.t, (byte) 0));
                return;
            }
            w17Var3.t();
            o27Var.q0(w17Var3.t);
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        knb.g("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
