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
public final class zg3 implements mn6 {
    public static final ef3 Q = new ef3((byte) 19);
    public t06 H;
    public t06 I;
    public t06 J;
    public t06 K;
    public Uri L;
    public ht5 M;
    public Uri N;
    public boolean O;
    public final xv6 a;
    public final pt5 b;
    public final yhg c;
    public jr f;
    public ta7 h;
    public Handler n;
    public it5 r;
    public qf3 s;
    public lt5 w;
    public we8 x;
    public ws5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public zg3(xv6 xv6Var, yhg yhgVar, pt5 pt5Var) {
        this.a = xv6Var;
        this.b = pt5Var;
        this.c = yhgVar;
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        lt5 lt5Var;
        ye8 ye8Var = (ye8) pn6Var;
        mt5 mt5Var = (mt5) ye8Var.f;
        boolean z = mt5Var instanceof ht5;
        if (z) {
            String str = mt5Var.a;
            lt5 lt5Var2 = lt5.o;
            Uri parse = Uri.parse(str);
            bx4 bx4Var = new bx4();
            bx4Var.a = "0";
            bx4Var.r = vt7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new kt5(parse, new cx4(bx4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            lt5Var = new lt5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            lt5Var = (lt5) mt5Var;
        }
        this.w = lt5Var;
        wn8 wn8Var = new wn8(lt5Var);
        try {
            wn8Var.d();
            this.H = (t06) wn8Var.f;
            this.I = wn8Var.c(1);
            this.J = wn8Var.c(2);
            this.K = wn8Var.c(3);
            ti4 ti4Var = this.w.n;
            if (ti4Var != null) {
                xv6 xv6Var = this.a;
                mgf mgfVar = new mgf(this, (byte) 29);
                qf3 qf3Var = this.s;
                qf3Var.getClass();
                ws5 ws5Var = new ws5(xv6Var, this, mgfVar, qf3Var);
                this.y = ws5Var;
                Uri uri = (Uri) ti4Var.b;
                String str2 = (String) ti4Var.c;
                jr jrVar = this.f;
                if (str2 != null) {
                    i4h.q(ws5Var.h.contains(str2));
                    ws5Var.l = str2;
                }
                ws5Var.k = true;
                ws5Var.c(-9223372036854775807L);
                s26 s26Var = ws5Var.a;
                zo4 zo4Var = new zo4(ws5Var, (byte) 8);
                s26Var.e = uri;
                s26Var.f = zo4Var;
                s26Var.g = jrVar;
                s26Var.i = new a1c(new Handler(ghe.B(), null));
                s26Var.j = new ta7("SteeringManifestTracker");
                s26Var.a = true;
                s26Var.b();
            }
            this.L = ((st5) this.H.get(0)).b();
            this.e.add(new wg3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
            jlb jlbVar = ye8Var.d;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
            kn6 kn6Var = new kn6(jn6Var);
            yg3 yg3Var = (yg3) this.d.get(this.L);
            yg3Var.getClass();
            if (z) {
                Uri uri2 = ye8Var.d.c;
                HashMap hashMap = yg3Var.b;
                i4h.q(hashMap.containsKey(uri2));
                xg3 xg3Var = (xg3) hashMap.get(uri2);
                xg3Var.getClass();
                xg3Var.d((ht5) mt5Var, kn6Var);
            } else {
                yg3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.q(kn6Var, 4);
        } catch (we8 e) {
            this.x = e;
        }
    }

    @Override
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        ye8 ye8Var = (ye8) pn6Var;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        byte b = ye8Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof we8) || (th instanceof FileNotFoundException) || (th instanceof mu5) || (th instanceof rn6) || ((th instanceof hc3) && ((hc3) th).a == 2008)) {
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
        this.f.t(kn6Var, b, iOException, z);
        if (z) {
            return ta7.H;
        }
        return new nn6(0, min);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            st5 st5Var = (st5) list.get(i);
            yg3 yg3Var = new yg3(this, st5Var, z);
            jee n = f16.q(st5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), yg3Var);
            }
        }
    }

    public final ht5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        yg3 yg3Var = (yg3) hashMap.get(uri);
        if (yg3Var == null) {
            return null;
        }
        ht5 b = yg3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            yg3 yg3Var2 = (yg3) hashMap.get(uri);
            yg3Var2.getClass();
            HashMap hashMap2 = yg3Var2.b;
            i4h.q(hashMap2.containsKey(uri));
            xg3 xg3Var = (xg3) hashMap2.get(uri);
            xg3Var.getClass();
            if (!xg3Var.x) {
                i4h.q(hashMap2.containsKey(uri));
                xg3 xg3Var2 = (xg3) hashMap2.get(uri);
                xg3Var2.getClass();
                xg3Var2.x = true;
                ht5 b2 = yg3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    yg3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final t06 c(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.K;
                }
                return this.J;
            }
            return this.I;
        }
        return this.H;
    }

    public final Uri d(Uri uri) {
        dt5 dt5Var;
        ht5 ht5Var = this.M;
        if (ht5Var != null && ht5Var.v.e && (dt5Var = (dt5) ht5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(dt5Var.b));
            int i = dt5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        yg3 yg3Var = (yg3) this.d.get(uri);
        if (yg3Var != null) {
            return yg3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(st5 st5Var, long j) {
        boolean z;
        yg3 yg3Var = (yg3) this.d.get(st5Var.b());
        if (yg3Var == null) {
            return false;
        }
        Iterator it = yg3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((xg3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    public final boolean g(Uri uri) {
        byte b;
        yg3 yg3Var = (yg3) this.d.get(uri);
        if (yg3Var != null) {
            HashMap hashMap = yg3Var.b;
            i4h.q(hashMap.containsKey(uri));
            xg3 xg3Var = (xg3) hashMap.get(uri);
            xg3Var.getClass();
            if (xg3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, ghe.n0(xg3Var.e.u));
                ht5 ht5Var = xg3Var.e;
                if (ht5Var.o || (b = ht5Var.d) == 2 || b == 1 || xg3Var.f + max > elapsedRealtime) {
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
        if (!uri.equals(this.L)) {
            HashMap hashMap = this.d;
            yg3 yg3Var = (yg3) hashMap.get(uri);
            boolean z3 = false;
            if (yg3Var != null) {
                z2 = yg3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                ht5 ht5Var = this.M;
                if (ht5Var == null || !ht5Var.o) {
                    yg3 yg3Var2 = (yg3) hashMap.get(uri);
                    yg3Var2.getClass();
                    ht5 b = yg3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        yg3Var2.d(uri, d(uri));
                        this.N = uri;
                        return;
                    }
                    this.L = uri;
                    if (z3) {
                        this.M = b;
                        this.r.v(b);
                        return;
                    }
                    yg3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        yg3 yg3Var = (yg3) this.d.get(uri);
        if (yg3Var != null) {
            HashMap hashMap = yg3Var.b;
            i4h.q(hashMap.containsKey(uri));
            xg3 xg3Var = (xg3) hashMap.get(uri);
            xg3Var.getClass();
            xg3Var.c.b();
            IOException iOException = xg3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        ye8 ye8Var = (ye8) pn6Var;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.c.getClass();
        this.f.p(kn6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        ye8 ye8Var = (ye8) pn6Var;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        if (i != 0) {
            jlb jlbVar = ye8Var.d;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        this.f.v(new kn6(jn6Var), ye8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
