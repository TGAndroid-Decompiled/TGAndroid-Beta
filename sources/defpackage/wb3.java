package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class wb3 implements tc6 {
    public final Uri a;
    public final HashSet b;
    public final wz6 c;
    public final t73 d;
    public ij5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final yb3 y;

    public wb3(yb3 yb3Var, Uri uri, String str) {
        this.y = yb3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new wz6("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((r73) yb3Var.a.b).createDataSource();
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
        this.y.f.v(new rc6(qc6Var), n18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        String str;
        ij5 ij5Var = this.e;
        Uri uri = this.a;
        if (ij5Var != null) {
            hj5 hj5Var = ij5Var.v;
            if (hj5Var.a != -9223372036854775807L || hj5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ij5 ij5Var2 = this.e;
                if (ij5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ij5Var2.k + ij5Var2.r.size()));
                    ij5 ij5Var3 = this.e;
                    if (ij5Var3.n != -9223372036854775807L) {
                        sq5 sq5Var = ij5Var3.s;
                        int size = sq5Var.size();
                        if (!sq5Var.isEmpty() && ((dj5) wue.b(sq5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                hj5 hj5Var2 = this.e.v;
                if (hj5Var2.a != -9223372036854775807L) {
                    if (hj5Var2.b) {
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
        yb3 yb3Var = this.y;
        m18 a = yb3Var.b.a(yb3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        u0f.l(uri, "The uri must be set.");
        a3d a3dVar = new a3d(this.d, new z73(uri, 1, null, map, 0L, -1L, null, 1), a);
        xi5 xi5Var = yb3Var.y;
        String str = null;
        if (xi5Var != null && xi5Var.k) {
            xb3 xb3Var = (xb3) yb3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (xb3Var != null) {
                String str2 = xb3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) wue.a(hashSet, null);
        }
        a3dVar.e = str;
        n18 n18Var = new n18(a3dVar);
        this.c.t0(n18Var, this, yb3Var.c.v3(n18Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (!this.s) {
            wz6 wz6Var = this.c;
            if (!wz6Var.X() && !wz6Var.T()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.n;
                if (elapsedRealtime < j) {
                    this.s = true;
                    this.y.n.postDelayed(new mv2(this, uri, (byte) 27), j - elapsedRealtime);
                    return;
                }
                b(uri);
            }
        }
    }

    @Override
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        int i2;
        uc6 uc6Var;
        n18 n18Var = (n18) wc6Var;
        uc6 uc6Var2 = wz6.y;
        long j3 = n18Var.a;
        byte b = n18Var.c;
        qc6 qc6Var = new qc6(j3, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        if (v5bVar.c.getQueryParameter("_HLS_msn") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = iOException instanceof oj5;
        Uri uri = this.a;
        yb3 yb3Var = this.y;
        if (z || z2) {
            if (iOException instanceof qk5) {
                i2 = ((qk5) iOException).c;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kp kpVar = yb3Var.f;
                String str = egc.a;
                kpVar.s(rc6Var, b, iOException, true);
                return uc6Var2;
            }
        }
        ed edVar = new ed(iOException, i, (byte) 8);
        Iterator it = yb3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((rj5) it.next()).b(uri, edVar, false);
        }
        obf obfVar = yb3Var.c;
        if (z3) {
            obfVar.getClass();
            long w3 = obf.w3(edVar);
            if (w3 != -9223372036854775807L) {
                uc6Var = new uc6(0, w3);
            } else {
                uc6Var = wz6.E;
            }
            uc6Var2 = uc6Var;
        }
        boolean a = uc6Var2.a();
        yb3Var.f.s(rc6Var, b, iOException, !a);
        if (!a) {
            obfVar.getClass();
        }
        return uc6Var2;
    }

    public final void d(defpackage.ij5 r74, defpackage.rc6 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb3.d(ij5, rc6):void");
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        n18 n18Var = (n18) wc6Var;
        nj5 nj5Var = (nj5) n18Var.f;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        if (nj5Var instanceof ij5) {
            d((ij5) nj5Var, rc6Var);
            this.y.f.p(rc6Var, 4);
        } else {
            l18 b = l18.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(rc6Var, 4, b, true);
        }
        this.y.c.getClass();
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
        yb3 yb3Var = this.y;
        yb3Var.c.getClass();
        yb3Var.f.o(rc6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
