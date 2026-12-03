package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
public final class wc3 implements rt3 {
    public final Set E;
    public int F;
    public f84 G;
    public tc3 H;
    public tc3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public ol8 M;
    public volatile d1 N;
    public final UUID a;
    public final el4 b;
    public final qk4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final bj2 n;
    public final qdf r;
    public final ls9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public wc3(UUID uuid, qk4 qk4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, qdf qdfVar) {
        uuid.getClass();
        v2f.e("Use C.CLEARKEY_UUID instead", !n61.c.equals(uuid));
        this.a = uuid;
        this.b = ju4.d;
        this.c = qk4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = qdfVar;
        this.n = new bj2((byte) 21);
        this.s = new ls9(this, (byte) 27);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(tc3 tc3Var) {
        tc3Var.p();
        if (tc3Var.p == 1) {
            kt3 g = tc3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || hqe.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(jt3 jt3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(jt3Var.d);
        for (int i = 0; i < jt3Var.d; i++) {
            it3 it3Var = jt3Var.a[i];
            if ((it3Var.a(uuid) || (n61.d.equals(uuid) && it3Var.a(n61.c))) && (it3Var.e != null || z)) {
                arrayList.add(it3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        f84 jqfVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        jqfVar = new ju4(uuid);
                    } catch (ggc unused) {
                        amd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        jqfVar = new jqf((byte) 18);
                    }
                    this.G = jqfVar;
                    jqfVar.l(new rfd(this));
                } catch (UnsupportedSchemeException e) {
                    throw new Exception(e);
                } catch (Exception e2) {
                    throw new Exception(e2);
                }
            } else if (this.w != -9223372036854775807L) {
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.x;
                    if (i2 < arrayList.size()) {
                        ((tc3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final defpackage.lt3 b(android.os.Looper r7, defpackage.ot3 r8, defpackage.er4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc3.b(android.os.Looper, ot3, er4, boolean):lt3");
    }

    @Override
    public final lt3 c(ot3 ot3Var, er4 er4Var) {
        boolean z = false;
        j(false);
        if (this.F > 0) {
            z = true;
        }
        v2f.p(z);
        this.J.getClass();
        return b(this.J, ot3Var, er4Var, true);
    }

    public final tc3 e(List list, boolean z, ot3 ot3Var) {
        this.G.getClass();
        f84 f84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        ol8 ol8Var = this.M;
        ol8Var.getClass();
        tc3 tc3Var = new tc3(this.a, f84Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, ol8Var);
        tc3Var.d(ot3Var);
        if (this.w != -9223372036854775807L) {
            tc3Var.d(null);
        }
        return tc3Var;
    }

    @Override
    public final qt3 f(ot3 ot3Var, er4 er4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        this.J.getClass();
        vc3 vc3Var = new vc3(this, ot3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new zw2(vc3Var, er4Var, (byte) 25));
        return vc3Var;
    }

    public final tc3 g(List list, boolean z, ot3 ot3Var, boolean z2) {
        tc3 e = e(list, z, ot3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            vfc n = ws5.q(set).n();
            while (n.hasNext()) {
                ((lt3) n.next()).c(null);
            }
            e.c(ot3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, ot3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                vfc n2 = ws5.q(set2).n();
                while (n2.hasNext()) {
                    ((vc3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    vfc n3 = ws5.q(set).n();
                    while (n3.hasNext()) {
                        ((lt3) n3.next()).c(null);
                    }
                }
                e.c(ot3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, ot3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            f84 f84Var = this.G;
            f84Var.getClass();
            f84Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            amd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            amd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void release() {
        j(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((tc3) arrayList.get(i2)).c(null);
            }
        }
        vfc n = ws5.q(this.y).n();
        while (n.hasNext()) {
            ((vc3) n.next()).release();
        }
        i();
    }

    @Override
    public final void s(Looper looper, ol8 ol8Var) {
        boolean z;
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                if (looper2 == looper) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.p(z);
                this.K.getClass();
            }
        }
        this.M = ol8Var;
    }

    @Override
    public final int x(er4 er4Var) {
        j(false);
        f84 f84Var = this.G;
        f84Var.getClass();
        int u = f84Var.u();
        jt3 jt3Var = er4Var.x;
        if (jt3Var == null) {
            int h = jk7.h(er4Var.t);
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i < iArr.length) {
                    if (iArr[i] == h) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.L == null) {
            UUID uuid = this.a;
            if (h(jt3Var, uuid, true).isEmpty()) {
                if (jt3Var.d == 1 && jt3Var.a[0].a(n61.c)) {
                    amd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = jt3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return u;
    }
}
