package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class xk5 {
    public final r9b a;
    public final ng9 b;
    public final kc3 c;
    public final rs5 d;
    public final rs5 e;
    public final rs5 f;
    public final rs5 g;
    public final HashSet h;
    public final HashSet i;
    public final gob j;
    public boolean k;
    public String l;
    public rs5 m;

    public xk5(p35 p35Var, ld3 ld3Var, ng9 ng9Var, kc3 kc3Var) {
        this.a = new r9b(new x35(p35Var, (byte) 11));
        this.b = ng9Var;
        this.c = kc3Var;
        rs5 c = ld3Var.c(0);
        c.getClass();
        this.d = c;
        rs5 c2 = ld3Var.c(1);
        c2.getClass();
        this.e = c2;
        rs5 c3 = ld3Var.c(2);
        c3.getClass();
        this.f = c3;
        rs5 c4 = ld3Var.c(3);
        c4.getClass();
        this.g = c4;
        q4f.p(!c.isEmpty());
        tl5 tl5Var = (tl5) c.get(0);
        tl5Var.getClass();
        this.h = new HashSet(tl5Var.a());
        this.i = new HashSet();
        this.j = new gob(new Handler(wjc.z(), null));
        this.l = ((tl5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, o9b o9bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = o9bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(o9bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(n9b n9bVar, List list, os5 os5Var, os5 os5Var2) {
        Uri build;
        o9b o9bVar = n9bVar.c;
        vs5 vs5Var = o9bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tl5 tl5Var = (tl5) it.next();
            Uri uri = (Uri) tl5Var.b.get(n9bVar.a);
            String str = tl5Var.a.b;
            uri.getClass();
            if (vs5Var.containsKey(str)) {
                build = (Uri) vs5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, o9bVar).build();
            }
            if (build != null) {
                os5Var.c(build);
                os5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new oh5(this, str, (byte) 2), j);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(long j) {
        boolean z;
        Uri uri;
        String str = this.l;
        ld3 ld3Var = (ld3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && ld3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (kd3 kd3Var : ld3Var.d.values()) {
            if (i != 0) {
                uri = kd3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                kd3Var.f(str, z);
            } else {
                kd3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        ps5 listIterator = this.m.listIterator(0);
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            String str2 = (String) listIterator.next();
            if (j == -9223372036854775807L || !str2.equals(str)) {
                if (this.h.contains(str2) && !this.i.contains(str2)) {
                    this.l = str2;
                    break;
                }
            }
        }
        if (!this.l.equals(str)) {
            c(j);
        }
    }

    public final void f() {
        r9b r9bVar = this.a;
        z17 z17Var = r9bVar.i;
        if (z17Var != null) {
            z17Var.h0(null);
            r9bVar.i = null;
        }
        gob gobVar = r9bVar.h;
        if (gobVar != null) {
            gobVar.f();
            r9bVar.h = null;
        }
        r9bVar.e = null;
        r9bVar.g = null;
        r9bVar.f = null;
        r9bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
