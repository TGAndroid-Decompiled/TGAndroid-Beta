package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
public final class y83 extends bi0 {
    public final HashMap A;
    public lv5 B;
    public ej6 C;
    public final Uri D;
    public x93 E;
    public b57 F;
    public ufc G;
    public IOException H;
    public Handler I;
    public p83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public p07 R;
    public j07 S;
    public final boolean i;
    public final v93 j;
    public final a57 k;
    public final mo7 l;
    public final qu3 m;
    public final klf n;
    public final yja o;
    public final short p;
    public final int q;
    public final kq r;
    public final q88 s;
    public final cq6 t;
    public final Object u;
    public final SparseArray v;
    public final u83 w;
    public final u83 x;
    public final d65 y;
    public final yh6 z;

    static {
        q07.a("media3.exoplayer.dash");
    }

    public y83(p07 p07Var, v93 v93Var, q88 q88Var, a57 a57Var, mo7 mo7Var, qu3 qu3Var, klf klfVar, long j, long j2) {
        this.R = p07Var;
        this.S = p07Var.c;
        Uri uri = p07Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = v93Var;
        this.s = q88Var;
        this.k = a57Var;
        this.m = qu3Var;
        this.n = klfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = mo7Var;
        this.o = new yja((byte) 3);
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = lv5.u(new ej6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new d65(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new cq6(this, (byte) 21);
        this.z = new mnd(this, (byte) 24);
        this.w = new Runnable(this) {
            public final y83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                y83 y83Var = this.b;
                switch (b) {
                    case 0:
                        y83Var.D();
                        return;
                    default:
                        try {
                            y83Var.z(false);
                            return;
                        } catch (Exception e) {
                            y83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
        this.x = new Runnable(this) {
            public final y83 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                y83 y83Var = this.b;
                switch (b) {
                    case 0:
                        y83Var.D();
                        return;
                    default:
                        try {
                            y83Var.z(false);
                            return;
                        } catch (Exception e) {
                            y83Var.H = new IOException(e);
                            return;
                        }
                }
            }
        };
    }

    public static boolean v(ch8 ch8Var) {
        List list = ch8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(oh3 oh3Var, q88 q88Var) {
        x93 x93Var = this.E;
        Uri parse = Uri.parse(oh3Var.c);
        Map map = Collections.EMPTY_MAP;
        uaf.l(parse, "The uri must be set.");
        this.F.x0(new r88(x93Var, new da3(parse, 1, null, map, 0L, -1L, null, 1), 5, q88Var), new v83(this), 1);
    }

    public final ej6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ej6 ej6Var = this.C;
        if (ej6Var != null && !hashMap.containsKey(ej6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ej6 ej6Var2 = (ej6) this.B.get(i);
                if (ej6Var2.b.equals(this.C.b)) {
                    this.C = ej6Var2;
                    return ej6Var2;
                }
            }
        }
        ej6 ej6Var3 = (ej6) this.B.get(0);
        ej6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ej6 ej6Var4 = (ej6) this.B.get(i2);
            Long l = (Long) hashMap.get(ej6Var4.b);
            if (l == null) {
                this.C = ej6Var4;
                return ej6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ej6Var3 = ej6Var4;
            }
        }
        this.C = ej6Var3;
        return ej6Var3;
    }

    public final synchronized void C(j07 j07Var) {
        this.S = j07Var;
    }

    public final void D() {
        ej6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.W()) {
            return;
        }
        if (this.F.a0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        uaf.l(uri, "The uri must be set.");
        r88 r88Var = new r88(this.E, new da3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        cq6 cq6Var = this.t;
        this.n.getClass();
        this.F.x0(r88Var, cq6Var, 3);
    }

    @Override
    public final boolean a(p07 p07Var) {
        k07 k07Var = i().b;
        k07Var.getClass();
        k07 k07Var2 = p07Var.b;
        if (k07Var2 != null && k07Var2.a.equals(k07Var.a) && k07Var2.e.equals(k07Var.e) && Objects.equals(k07Var2.c, k07Var.c)) {
            return true;
        }
        return false;
    }

    @Override
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        int intValue = ((Integer) f77Var.a).intValue() - this.Q;
        kq b = b(f77Var);
        nu3 nu3Var = new nu3(this.d.c, 0, f77Var);
        int i = this.Q + intValue;
        p83 p83Var = this.J;
        ufc ufcVar = this.G;
        long j2 = this.N;
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        t83 t83Var = new t83(i, p83Var, this.o, intValue, this.k, ufcVar, this.m, nu3Var, this.n, b, j2, this.z, ue3Var, this.l, this.y, vq8Var);
        this.v.put(i, t83Var);
        return t83Var;
    }

    @Override
    public final synchronized p07 i() {
        return this.R;
    }

    @Override
    public final void k() {
        this.z.f();
    }

    @Override
    public final void m(ufc ufcVar) {
        this.G = ufcVar;
        Looper myLooper = Looper.myLooper();
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        qu3 qu3Var = this.m;
        qu3Var.q(myLooper, vq8Var);
        qu3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new b57("DashMediaSource");
        this.I = spc.q(null);
        D();
    }

    @Override
    public final void o(h17 h17Var) {
        t83 t83Var = (t83) h17Var;
        tq8 tq8Var = t83Var.y;
        tq8Var.r = true;
        tq8Var.d.removeCallbacksAndMessages(null);
        for (gk2 gk2Var : t83Var.I) {
            gk2Var.E(t83Var);
        }
        t83Var.H = null;
        this.v.remove(t83Var.a);
    }

    @Override
    public final void q() {
        this.K = false;
        this.E = null;
        b57 b57Var = this.F;
        if (b57Var != null) {
            b57Var.g0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = lv5.u(new ej6(this.D));
            this.A.clear();
            this.C = null;
        }
        this.H = null;
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.I = null;
        }
        this.N = -9223372036854775807L;
        this.O = 0;
        this.P = -9223372036854775807L;
        this.v.clear();
        yja yjaVar = this.o;
        ((HashMap) yjaVar.b).clear();
        ((HashMap) yjaVar.c).clear();
        ((HashMap) yjaVar.d).clear();
        this.m.release();
    }

    @Override
    public final synchronized void t(p07 p07Var) {
        this.R = p07Var;
        this.S = p07Var.c;
    }

    public final synchronized j07 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        b57 b57Var = this.F;
        v83 v83Var = new v83(this);
        synchronized (gwd.b) {
            z = gwd.c;
        }
        if (z) {
            v83Var.a();
            return;
        }
        if (b57Var == null) {
            b57Var = new b57("SntpClient");
        }
        b57Var.x0(new nm5((byte) 26), new k59(v83Var, (byte) 13), 1);
    }

    public final void x(r88 r88Var, long j, long j2) {
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.n.getClass();
        this.r.p(qh6Var, r88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        rtd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    public final void z(boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.z(boolean):void");
    }
}
