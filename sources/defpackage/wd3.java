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
public final class wd3 implements gg6 {
    public static final mc3 N = new mc3((byte) 14);
    public cu5 E;
    public cu5 F;
    public cu5 G;
    public cu5 H;
    public Uri I;
    public sm5 J;
    public Uri K;
    public boolean L;
    public final xu9 a;
    public final an5 b;
    public final egf c;
    public jq f;
    public j37 h;
    public Handler n;
    public tm5 r;
    public uc3 s;
    public wm5 w;
    public c68 x;
    public hm5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public wd3(xu9 xu9Var, egf egfVar, an5 an5Var) {
        this.a = xu9Var;
        this.b = an5Var;
        this.c = egfVar;
    }

    @Override
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        e68 e68Var = (e68) jg6Var;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        if (i != 0) {
            mab mabVar = e68Var.d;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.f.v(new eg6(dg6Var), e68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            dn5 dn5Var = (dn5) list.get(i);
            vd3 vd3Var = new vd3(this, dn5Var, z);
            lic n = ou5.q(dn5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), vd3Var);
            }
        }
    }

    public final sm5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        vd3 vd3Var = (vd3) hashMap.get(uri);
        if (vd3Var == null) {
            return null;
        }
        sm5 b = vd3Var.b(uri);
        if (b != null && z) {
            i(uri, false);
            vd3 vd3Var2 = (vd3) hashMap.get(uri);
            vd3Var2.getClass();
            HashMap hashMap2 = vd3Var2.b;
            p5f.p(hashMap2.containsKey(uri));
            ud3 ud3Var = (ud3) hashMap2.get(uri);
            ud3Var.getClass();
            if (!ud3Var.x) {
                p5f.p(hashMap2.containsKey(uri));
                ud3 ud3Var2 = (ud3) hashMap2.get(uri);
                ud3Var2.getClass();
                ud3Var2.x = true;
                sm5 b2 = vd3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    vd3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final cu5 c(int i) {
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

    public final Uri d(Uri uri) {
        om5 om5Var;
        sm5 sm5Var = this.J;
        if (sm5Var != null && sm5Var.v.e && (om5Var = (om5) sm5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(om5Var.b));
            int i = om5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    @Override
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        e68 e68Var = (e68) jg6Var;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        byte b = e68Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof c68) || (th instanceof FileNotFoundException) || (th instanceof xn5) || (th instanceof lg6) || ((th instanceof t93) && ((t93) th).a == 2008)) {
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
        this.f.t(eg6Var, b, iOException, z);
        if (z) {
            return j37.E;
        }
        return new hg6(0, min);
    }

    public final boolean e(long j, Uri uri) {
        vd3 vd3Var = (vd3) this.d.get(uri);
        if (vd3Var != null) {
            return vd3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(dn5 dn5Var, long j) {
        boolean z;
        vd3 vd3Var = (vd3) this.d.get(dn5Var.b());
        if (vd3Var == null) {
            return false;
        }
        Iterator it = vd3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((ud3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    @Override
    public final void f0(jg6 jg6Var, long j, long j2) {
        wm5 wm5Var;
        e68 e68Var = (e68) jg6Var;
        xm5 xm5Var = (xm5) e68Var.f;
        boolean z = xm5Var instanceof sm5;
        if (z) {
            String str = xm5Var.a;
            wm5 wm5Var2 = wm5.o;
            Uri parse = Uri.parse(str);
            tr4 tr4Var = new tr4();
            tr4Var.a = "0";
            tr4Var.r = gm7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new vm5(parse, new ur4(tr4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            wm5Var = new wm5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            wm5Var = (wm5) xm5Var;
        }
        this.w = wm5Var;
        ze8 ze8Var = new ze8(wm5Var);
        try {
            ze8Var.d();
            this.E = (cu5) ze8Var.f;
            this.F = ze8Var.c(1);
            this.G = ze8Var.c(2);
            this.H = ze8Var.c(3);
            dq4 dq4Var = this.w.n;
            if (dq4Var != null) {
                xu9 xu9Var = this.a;
                a55 a55Var = new a55(this, (byte) 23);
                uc3 uc3Var = this.s;
                uc3Var.getClass();
                hm5 hm5Var = new hm5(xu9Var, this, a55Var, uc3Var);
                this.y = hm5Var;
                Uri uri = (Uri) dq4Var.b;
                String str2 = (String) dq4Var.c;
                jq jqVar = this.f;
                if (str2 != null) {
                    p5f.p(hm5Var.h.contains(str2));
                    hm5Var.l = str2;
                }
                hm5Var.k = true;
                hm5Var.c(-9223372036854775807L);
                vab vabVar = hm5Var.a;
                tm4 tm4Var = new tm4(hm5Var, (byte) 8);
                vabVar.d = uri;
                vabVar.e = tm4Var;
                vabVar.f = jqVar;
                vabVar.h = new kpb(new Handler(wkc.z(), null));
                vabVar.i = new j37("SteeringManifestTracker");
                vabVar.j = true;
                vabVar.b();
            }
            this.I = ((dn5) this.E.get(0)).b();
            this.e.add(new td3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
            mab mabVar = e68Var.d;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
            eg6 eg6Var = new eg6(dg6Var);
            vd3 vd3Var = (vd3) this.d.get(this.I);
            vd3Var.getClass();
            if (z) {
                Uri uri2 = e68Var.d.c;
                HashMap hashMap = vd3Var.b;
                p5f.p(hashMap.containsKey(uri2));
                ud3 ud3Var = (ud3) hashMap.get(uri2);
                ud3Var.getClass();
                ud3Var.d((sm5) xm5Var, eg6Var);
            } else {
                vd3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(eg6Var, 4);
        } catch (c68 e) {
            this.x = e;
        }
    }

    public final boolean g(Uri uri) {
        byte b;
        vd3 vd3Var = (vd3) this.d.get(uri);
        if (vd3Var != null) {
            HashMap hashMap = vd3Var.b;
            p5f.p(hashMap.containsKey(uri));
            ud3 ud3Var = (ud3) hashMap.get(uri);
            ud3Var.getClass();
            if (ud3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, wkc.i0(ud3Var.e.u));
                sm5 sm5Var = ud3Var.e;
                if (sm5Var.o || (b = sm5Var.d) == 2 || b == 1 || ud3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        e68 e68Var = (e68) jg6Var;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.c.getClass();
        this.f.o(eg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void i(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            vd3 vd3Var = (vd3) hashMap.get(uri);
            boolean z3 = false;
            if (vd3Var != null) {
                z2 = vd3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                sm5 sm5Var = this.J;
                if (sm5Var == null || !sm5Var.o) {
                    vd3 vd3Var2 = (vd3) hashMap.get(uri);
                    vd3Var2.getClass();
                    sm5 b = vd3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        vd3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    vd3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void j(Uri uri) {
        vd3 vd3Var = (vd3) this.d.get(uri);
        if (vd3Var != null) {
            HashMap hashMap = vd3Var.b;
            p5f.p(hashMap.containsKey(uri));
            ud3 ud3Var = (ud3) hashMap.get(uri);
            ud3Var.getClass();
            ud3Var.c.f();
            IOException iOException = ud3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }
}
