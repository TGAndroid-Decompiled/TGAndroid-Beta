package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
public final class yb3 implements tc6 {
    public static final pa3 N = new pa3((byte) 14);
    public sq5 E;
    public sq5 F;
    public sq5 G;
    public sq5 H;
    public Uri I;
    public ij5 J;
    public Uri K;
    public boolean L;
    public final pdd a;
    public final qj5 b;
    public final obf c;
    public kp f;
    public wz6 h;
    public Handler n;
    public jj5 r;
    public xa3 s;
    public mj5 w;
    public l18 x;
    public xi5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public yb3(pdd pddVar, obf obfVar, qj5 qj5Var) {
        this.a = pddVar;
        this.b = qj5Var;
        this.c = obfVar;
    }

    @Override
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        n18 n18Var = (n18) wc6Var;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        if (i != 0) {
            v5b v5bVar = n18Var.d;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        this.f.v(new rc6(qc6Var), n18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            tj5 tj5Var = (tj5) list.get(i);
            xb3 xb3Var = new xb3(this, tj5Var, z);
            tdc n = er5.q(tj5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), xb3Var);
            }
        }
    }

    public final ij5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        xb3 xb3Var = (xb3) hashMap.get(uri);
        if (xb3Var == null) {
            return null;
        }
        ij5 b = xb3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            xb3 xb3Var2 = (xb3) hashMap.get(uri);
            xb3Var2.getClass();
            HashMap hashMap2 = xb3Var2.b;
            u0f.p(hashMap2.containsKey(uri));
            wb3 wb3Var = (wb3) hashMap2.get(uri);
            wb3Var.getClass();
            if (!wb3Var.x) {
                u0f.p(hashMap2.containsKey(uri));
                wb3 wb3Var2 = (wb3) hashMap2.get(uri);
                wb3Var2.getClass();
                wb3Var2.x = true;
                ij5 b2 = xb3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    xb3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final sq5 c(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.H;
                }
                return this.G;
            }
            return this.F;
        }
        return this.E;
    }

    @Override
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        n18 n18Var = (n18) wc6Var;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        byte b = n18Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof l18) || (th instanceof FileNotFoundException) || (th instanceof nk5) || (th instanceof yc6) || ((th instanceof w73) && ((w73) th).a == 2008)) {
                    break;
                }
                th = th.getCause();
            } else {
                min = Math.min((i - 1) * 1000, 5000);
                break;
            }
        }
        min = -9223372036854775807L;
        if (min != -9223372036854775807L) {
            z = false;
        }
        this.f.s(rc6Var, b, iOException, z);
        if (z) {
            return wz6.E;
        }
        return new uc6(0, min);
    }

    public final Uri d(Uri uri) {
        ej5 ej5Var;
        ij5 ij5Var = this.J;
        if (ij5Var != null && ij5Var.v.e && (ej5Var = (ej5) ij5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ej5Var.b));
            int i = ej5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        xb3 xb3Var = (xb3) this.d.get(uri);
        if (xb3Var != null) {
            return xb3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(tj5 tj5Var, long j) {
        boolean z;
        xb3 xb3Var = (xb3) this.d.get(tj5Var.b());
        if (xb3Var == null) {
            return false;
        }
        Iterator it = xb3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((wb3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        mj5 mj5Var;
        n18 n18Var = (n18) wc6Var;
        nj5 nj5Var = (nj5) n18Var.f;
        boolean z = nj5Var instanceof ij5;
        if (z) {
            String str = nj5Var.a;
            mj5 mj5Var2 = mj5.o;
            Uri parse = Uri.parse(str);
            mp4 mp4Var = new mp4();
            mp4Var.a = "0";
            mp4Var.r = oi7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new lj5(parse, new np4(mp4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            mj5Var = new mj5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            mj5Var = (mj5) nj5Var;
        }
        this.w = mj5Var;
        ka8 ka8Var = new ka8(mj5Var);
        try {
            ka8Var.d();
            this.E = (sq5) ka8Var.f;
            this.F = ka8Var.c(1);
            this.G = ka8Var.c(2);
            this.H = ka8Var.c(3);
            ao4 ao4Var = this.w.n;
            if (ao4Var != null) {
                pdd pddVar = this.a;
                rq9 rq9Var = new rq9(this, (byte) 26);
                xa3 xa3Var = this.s;
                xa3Var.getClass();
                xi5 xi5Var = new xi5(pddVar, this, rq9Var, xa3Var);
                this.y = xi5Var;
                Uri uri = (Uri) ao4Var.b;
                String str2 = (String) ao4Var.c;
                kp kpVar = this.f;
                if (str2 != null) {
                    u0f.p(xi5Var.h.contains(str2));
                    xi5Var.l = str2;
                }
                xi5Var.k = true;
                xi5Var.c(-9223372036854775807L);
                f6b f6bVar = xi5Var.a;
                zh4 zh4Var = new zh4(xi5Var, (byte) 8);
                f6bVar.d = uri;
                f6bVar.e = zh4Var;
                f6bVar.f = kpVar;
                f6bVar.h = new ukb(new Handler(egc.z(), null));
                f6bVar.i = new wz6("SteeringManifestTracker");
                f6bVar.j = true;
                f6bVar.b();
            }
            this.I = ((tj5) this.E.get(0)).b();
            this.e.add(new vb3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
            v5b v5bVar = n18Var.d;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
            rc6 rc6Var = new rc6(qc6Var);
            xb3 xb3Var = (xb3) this.d.get(this.I);
            xb3Var.getClass();
            if (z) {
                Uri uri2 = n18Var.d.c;
                HashMap hashMap = xb3Var.b;
                u0f.p(hashMap.containsKey(uri2));
                wb3 wb3Var = (wb3) hashMap.get(uri2);
                wb3Var.getClass();
                wb3Var.d((ij5) nj5Var, rc6Var);
            } else {
                xb3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(rc6Var, 4);
        } catch (l18 e) {
            this.x = e;
        }
    }

    public final boolean g(Uri uri) {
        byte b;
        xb3 xb3Var = (xb3) this.d.get(uri);
        if (xb3Var != null) {
            HashMap hashMap = xb3Var.b;
            u0f.p(hashMap.containsKey(uri));
            wb3 wb3Var = (wb3) hashMap.get(uri);
            wb3Var.getClass();
            if (wb3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, egc.i0(wb3Var.e.u));
                ij5 ij5Var = wb3Var.e;
                if (ij5Var.o || (b = ij5Var.d) == 2 || b == 1 || wb3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void h(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            xb3 xb3Var = (xb3) hashMap.get(uri);
            boolean z3 = false;
            if (xb3Var != null) {
                z2 = xb3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                ij5 ij5Var = this.J;
                if (ij5Var == null || !ij5Var.o) {
                    xb3 xb3Var2 = (xb3) hashMap.get(uri);
                    xb3Var2.getClass();
                    ij5 b = xb3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        xb3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    xb3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        xb3 xb3Var = (xb3) this.d.get(uri);
        if (xb3Var != null) {
            HashMap hashMap = xb3Var.b;
            u0f.p(hashMap.containsKey(uri));
            wb3 wb3Var = (wb3) hashMap.get(uri);
            wb3Var.getClass();
            wb3Var.c.g();
            IOException iOException = wb3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        n18 n18Var = (n18) wc6Var;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.c.getClass();
        this.f.o(rc6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
