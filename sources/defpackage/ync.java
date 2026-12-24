package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ync {
    public static final short u;
    public final Context a;
    public final unc b;
    public final zq9 c;
    public final boolean d;
    public final short e;
    public final kl6 f;
    public final cyf g;
    public final yj3 h;
    public final tg3 i;
    public final ei3 j;
    public final Looper k;
    public final h1c l;
    public final r39 m = new r39(this, (byte) 22);
    public final zl0 n;
    public wg3 o;
    public dw2 p;
    public dw2 q;
    public String r;
    public u14 s;
    public kf9 t;

    static {
        long j;
        t67.a("media3.transformer");
        if (ayc.S()) {
            j = 25000;
        } else {
            j = 10000;
        }
        u = (int) j;
    }

    public ync(Context context, unc uncVar, zq9 zq9Var, boolean z, long j, kl6 kl6Var, cyf cyfVar, yj3 yj3Var, tg3 tg3Var, ei3 ei3Var, Looper looper, zl0 zl0Var) {
        this.a = context;
        this.b = uncVar;
        this.c = zq9Var;
        this.d = z;
        this.e = (int) j;
        this.f = kl6Var;
        this.g = cyfVar;
        this.h = yj3Var;
        this.i = tg3Var;
        this.j = ei3Var;
        this.k = looper;
        this.n = zl0Var;
        this.l = new h1c(new Handler(looper, null));
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 35 && this.d) {
            return true;
        }
        return false;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 == looper) {
            wg3 wg3Var = this.o;
            if (wg3Var == null) {
                c();
                return;
            }
            int i = 0;
            int i2 = -1;
            try {
                wg3Var.a();
                if (myLooper == looper) {
                    return;
                }
            } finally {
                ?? obj = new Object();
                if (Looper.myLooper() == looper) {
                    wg3 wg3Var2 = this.o;
                    if (wg3Var2 != 0) {
                        i = wg3Var2.b(obj);
                    }
                    if (a()) {
                        if (i == 2) {
                            i2 = obj.a;
                        }
                        if (this.s == null) {
                            d();
                        }
                        u14 u14Var = this.s;
                        u14Var.getClass();
                        u14Var.e(i2);
                    }
                    this.o = null;
                    c();
                }
                w5c.h("Transformer is accessed on the wrong thread.");
                return;
            }
            w5c.h("Transformer is accessed on the wrong thread.");
            return;
        }
        w5c.h("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        kf9 kf9Var = this.t;
        if (kf9Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) kf9Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) kf9Var.b).shutdownNow();
            this.t = null;
        }
    }

    public final android.media.metrics.LogSessionId d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ync.d():android.media.metrics.LogSessionId");
    }

    public final void e(q14 q14Var, String str) {
        boolean z;
        r14 r14Var;
        h1c h1cVar = this.l;
        n16 n16Var = r14.e;
        bm2 bm2Var = new bm2((byte) 25);
        ((z06) bm2Var.b).c(q14Var);
        r14 r14Var2 = new r14(bm2Var);
        ?? u06Var = new u06(4);
        u06Var.c(r14Var2);
        u06Var.f(new r14[0]);
        zq9 g = u06Var.g();
        dw2 dw2Var = new dw2();
        alf.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        dw2Var.b = b16.q(g);
        dw2Var.c = wuf.e;
        dw2Var.d = x14.c;
        dw2 a = dw2Var.a();
        if (Looper.myLooper() == this.k) {
            if (this.o == null) {
                z = true;
            } else {
                z = false;
            }
            alf.p("There is already an export in progress.", z);
            long j = this.e;
            if (j != -9223372036854775807L) {
                jzb jzbVar = new jzb(this, (byte) 10);
                kf9 kf9Var = new kf9(j, jzbVar);
                this.t = kf9Var;
                kf9Var.d = ((ScheduledExecutorService) kf9Var.b).schedule(new g8d(jzbVar, (byte) 22), kf9Var.a, TimeUnit.MILLISECONDS);
            }
            this.q = a;
            ArrayList arrayList = new ArrayList();
            bw4 listIterator = a.b.listIterator(0);
            while (listIterator.hasNext()) {
                r14 r14Var3 = (r14) listIterator.next();
                ArrayList arrayList2 = new ArrayList();
                bw4 listIterator2 = r14Var3.a.listIterator(0);
                while (listIterator2.hasNext()) {
                    q14 q14Var2 = (q14) listIterator2.next();
                    alf.q(q14Var2.h.isEmpty());
                    p14 a2 = q14Var2.a();
                    a2.h = b16.q(b16.u(new bec((byte) 1)));
                    arrayList2.add(new q14(a2));
                }
                alf.f(!arrayList2.isEmpty());
                n16 n16Var2 = r14Var3.b;
                if (n16Var2.contains(-2)) {
                    bm2 bm2Var2 = new bm2(arrayList2);
                    boolean z2 = r14Var3.c;
                    alf.q(((n16) bm2Var2.c).contains(-2));
                    if (z2) {
                        ?? u06Var2 = new u06(4);
                        u06Var2.g((n16) bm2Var2.c);
                        u06Var2.c(1);
                        bm2Var2.c = u06Var2.h();
                    } else {
                        n16 n16Var3 = (n16) bm2Var2.c;
                        int i = n16.c;
                        a6b a6bVar = new a6b(1);
                        alf.l(n16Var3, "set1");
                        bm2Var2.c = n16.q(new zta(n16Var3, a6bVar, (byte) 1));
                    }
                    boolean z3 = r14Var3.d;
                    alf.q(((n16) bm2Var2.c).contains(-2));
                    if (z3) {
                        ?? u06Var3 = new u06(4);
                        u06Var3.g((n16) bm2Var2.c);
                        u06Var3.c(2);
                        bm2Var2.c = u06Var3.h();
                    } else {
                        n16 n16Var4 = (n16) bm2Var2.c;
                        int i2 = n16.c;
                        a6b a6bVar2 = new a6b(2);
                        alf.l(n16Var4, "set1");
                        bm2Var2.c = n16.q(new zta(n16Var4, a6bVar2, (byte) 1));
                    }
                    r14Var = new r14(bm2Var2);
                } else {
                    bm2 bm2Var3 = new bm2(n16Var2);
                    ((z06) bm2Var3.b).d(arrayList2);
                    r14Var = new r14(bm2Var3);
                }
                arrayList.add(r14Var);
            }
            dw2 dw2Var2 = new dw2();
            dw2Var2.b = a.b;
            dw2Var2.c = a.c;
            dw2Var2.d = a.d;
            dw2Var2.e = a.e;
            dw2Var2.f = a.f;
            alf.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
            dw2Var2.b = b16.q(arrayList);
            this.p = dw2Var2.a();
            this.r = str;
            unc uncVar = this.b;
            LogSessionId d = d();
            dw2 dw2Var3 = this.q;
            dw2Var3.getClass();
            rq2 rq2Var = new rq2(dw2Var3, this.f, h1cVar, uncVar);
            re3.d();
            Context context = this.a;
            dw2 dw2Var4 = this.p;
            dw2Var4.getClass();
            cyf cyfVar = this.g;
            yj3 yj3Var = this.h;
            tg3 tg3Var = this.i;
            zq9 zq9Var = this.c;
            r39 r39Var = this.m;
            ei3 ei3Var = this.j;
            String str2 = this.r;
            str2.getClass();
            wg3 wg3Var = new wg3(context, dw2Var4, uncVar, cyfVar, yj3Var, tg3Var, zq9Var, r39Var, rq2Var, h1cVar, d, false, ei3Var, str2);
            this.o = wg3Var;
            String str3 = wg3Var.n;
            ei3 ei3Var2 = wg3Var.m;
            n4a n4aVar = wg3Var.p;
            coc cocVar = new coc(wg3Var.a, wg3Var.b, wg3Var.c, wg3Var.d, wg3Var.e, wg3Var.f, wg3Var.g, new by7(str3, ei3Var2, n4aVar, 0, null), n4aVar, wg3Var.i, wg3Var.j, 0L, wg3Var.k, wg3Var.l);
            wg3Var.q = cocVar;
            cocVar.e();
            cocVar.i.j(1);
            synchronized (cocVar.q) {
                cocVar.z = 1;
                cocVar.A = 0;
            }
            String str4 = ayc.a;
            re3.b();
            return;
        }
        w5c.h("Transformer is accessed on the wrong thread.");
    }
}
