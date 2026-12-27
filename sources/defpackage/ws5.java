package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class ws5 {
    public final s26 a;
    public final mgf b;
    public final qf3 c;
    public final t06 d;
    public final t06 e;
    public final t06 f;
    public final t06 g;
    public final HashSet h;
    public final HashSet i;
    public final a1c j;
    public boolean k;
    public String l;
    public t06 m;

    public ws5(xv6 xv6Var, zg3 zg3Var, mgf mgfVar, qf3 qf3Var) {
        this.a = new s26(new t55(xv6Var, (byte) 15));
        this.b = mgfVar;
        this.c = qf3Var;
        t06 c = zg3Var.c(0);
        c.getClass();
        this.d = c;
        t06 c2 = zg3Var.c(1);
        c2.getClass();
        this.e = c2;
        t06 c3 = zg3Var.c(2);
        c3.getClass();
        this.f = c3;
        t06 c4 = zg3Var.c(3);
        c4.getClass();
        this.g = c4;
        i4h.q(!c.isEmpty());
        st5 st5Var = (st5) c.get(0);
        st5Var.getClass();
        this.h = new HashSet(st5Var.a());
        this.i = new HashSet();
        this.j = new a1c(new Handler(ghe.B(), null));
        this.l = ((st5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, qlb qlbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = qlbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(qlbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(plb plbVar, List list, r06 r06Var, r06 r06Var2) {
        Uri build;
        qlb qlbVar = plbVar.c;
        x06 x06Var = qlbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            st5 st5Var = (st5) it.next();
            Uri uri = (Uri) st5Var.b.get(plbVar.a);
            String str = st5Var.a.b;
            uri.getClass();
            if (x06Var.containsKey(str)) {
                build = (Uri) x06Var.get(str);
                build.getClass();
            } else {
                build = b(uri, qlbVar).build();
            }
            if (build != null) {
                r06Var.c(build);
                r06Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.g(new xe5(this, str, (byte) 13), j);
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
        zg3 zg3Var = (zg3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && zg3Var.M == null) {
            z = true;
        } else {
            z = false;
        }
        for (yg3 yg3Var : zg3Var.d.values()) {
            if (i != 0) {
                uri = yg3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                yg3Var.f(str, z);
            } else {
                yg3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        vv4 listIterator = this.m.listIterator(0);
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
        s26 s26Var = this.a;
        ta7 ta7Var = (ta7) s26Var.j;
        if (ta7Var != null) {
            ta7Var.i0(null);
            s26Var.j = null;
        }
        a1c a1cVar = (a1c) s26Var.i;
        if (a1cVar != null) {
            a1cVar.h();
            s26Var.i = null;
        }
        s26Var.f = null;
        s26Var.h = null;
        s26Var.g = null;
        s26Var.a = false;
        this.j.h();
        this.k = false;
    }
}
