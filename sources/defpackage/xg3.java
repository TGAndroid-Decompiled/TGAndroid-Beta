package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class xg3 implements mn6 {
    public final Uri a;
    public final HashSet b;
    public final ta7 c;
    public final ec3 d;
    public ht5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final zg3 y;

    public xg3(zg3 zg3Var, Uri uri, String str) {
        this.y = zg3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new ta7("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((cc3) zg3Var.a.a).createDataSource();
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        ye8 ye8Var = (ye8) pn6Var;
        mt5 mt5Var = (mt5) ye8Var.f;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        if (mt5Var instanceof ht5) {
            d((ht5) mt5Var, kn6Var);
            this.y.f.q(kn6Var, 4);
        } else {
            we8 b = we8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(kn6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        nn6 nn6Var;
        ye8 ye8Var = (ye8) pn6Var;
        nn6 nn6Var2 = ta7.y;
        long j3 = ye8Var.a;
        byte b = ye8Var.c;
        jn6 jn6Var = new jn6(j3, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        if (jlbVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof nt5;
        Uri uri = this.a;
        zg3 zg3Var = this.y;
        if (z || z2) {
            if (iOException instanceof pu5) {
                i2 = ((pu5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jr jrVar = zg3Var.f;
                String str = ghe.a;
                jrVar.t(kn6Var, b, iOException, true);
                return nn6Var2;
            }
        }
        re reVar = new re(iOException, i, (byte) 6);
        Iterator it = zg3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((qt5) it.next()).b(uri, reVar, false);
        }
        yhg yhgVar = zg3Var.c;
        if (z3) {
            yhgVar.getClass();
            long f = yhg.f(reVar);
            if (f != -9223372036854775807L) {
                nn6Var = new nn6(0, f);
            } else {
                nn6Var = ta7.H;
            }
            nn6Var2 = nn6Var;
        }
        boolean a = nn6Var2.a();
        zg3Var.f.t(kn6Var, b, iOException, !a);
        if (!a) {
            yhgVar.getClass();
        }
        return nn6Var2;
    }

    public final Uri a() {
        String str;
        ht5 ht5Var = this.e;
        Uri uri = this.a;
        if (ht5Var != null) {
            gt5 gt5Var = ht5Var.v;
            if (gt5Var.a != -9223372036854775807L || gt5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ht5 ht5Var2 = this.e;
                if (ht5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ht5Var2.k + ht5Var2.r.size()));
                    ht5 ht5Var3 = this.e;
                    if (ht5Var3.n != -9223372036854775807L) {
                        t06 t06Var = ht5Var3.s;
                        int size = t06Var.size();
                        if (!t06Var.isEmpty() && ((ct5) hyg.c(t06Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                gt5 gt5Var2 = this.e.v;
                if (gt5Var2.a != -9223372036854775807L) {
                    if (gt5Var2.b) {
                        str = "v2";
                    } else {
                        str = "YES";
                    }
                    buildUpon.appendQueryParameter("_HLS_skip", str);
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        zg3 zg3Var = this.y;
        xe8 d = zg3Var.b.d(zg3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        i4h.l(uri, "The uri must be set.");
        ira iraVar = new ira(this.d, new kc3(uri, 1, null, map, 0L, -1L, null, 1), d);
        ws5 ws5Var = zg3Var.y;
        String str = null;
        if (ws5Var != null && ws5Var.k) {
            yg3 yg3Var = (yg3) zg3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (yg3Var != null) {
                String str2 = yg3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) hyg.b(hashSet, null);
        }
        iraVar.b = str;
        ye8 ye8Var = new ye8(iraVar);
        this.c.B0(ye8Var, this, zg3Var.c.e(ye8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            ta7 ta7Var = this.c;
            if (!ta7Var.b0() && !ta7Var.X()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new sz2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    public final void d(defpackage.ht5 r74, defpackage.kn6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg3.d(ht5, kn6):void");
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
        zg3 zg3Var = this.y;
        zg3Var.c.getClass();
        zg3Var.f.p(kn6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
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
        this.y.f.v(new kn6(jn6Var), ye8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
