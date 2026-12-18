package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class yr5 {
    public final t16 a;
    public final uu6 b;
    public final ve3 c;
    public final uz5 d;
    public final uz5 e;
    public final uz5 f;
    public final uz5 g;
    public final HashSet h;
    public final HashSet i;
    public final fzb j;
    public boolean k;
    public String l;
    public uz5 m;

    public yr5(ha5 ha5Var, dg3 dg3Var, uu6 uu6Var, ve3 ve3Var) {
        this.a = new t16(new qa5(ha5Var, (byte) 11));
        this.b = uu6Var;
        this.c = ve3Var;
        uz5 c = dg3Var.c(0);
        c.getClass();
        this.d = c;
        uz5 c2 = dg3Var.c(1);
        c2.getClass();
        this.e = c2;
        uz5 c3 = dg3Var.c(2);
        c3.getClass();
        this.f = c3;
        uz5 c4 = dg3Var.c(3);
        c4.getClass();
        this.g = c4;
        nif.q(!c.isEmpty());
        us5 us5Var = (us5) c.get(0);
        us5Var.getClass();
        this.h = new HashSet(us5Var.a());
        this.i = new HashSet();
        this.j = new fzb(new Handler(ovc.B(), null));
        this.l = ((us5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, zjb zjbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = zjbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(zjbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(yjb yjbVar, List list, sz5 sz5Var, sz5 sz5Var2) {
        Uri build;
        zjb zjbVar = yjbVar.c;
        yz5 yz5Var = zjbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            us5 us5Var = (us5) it.next();
            Uri uri = (Uri) us5Var.b.get(yjbVar.a);
            String str = us5Var.a.b;
            uri.getClass();
            if (yz5Var.containsKey(str)) {
                build = (Uri) yz5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, zjbVar).build();
            }
            if (build != null) {
                sz5Var.c(build);
                sz5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.g(new dg5(this, str, (byte) 11), j);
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
        dg3 dg3Var = (dg3) this.b.a;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && dg3Var.M == null) {
            z = true;
        } else {
            z = false;
        }
        for (cg3 cg3Var : dg3Var.d.values()) {
            if (i != 0) {
                uri = cg3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                cg3Var.f(str, z);
            } else {
                cg3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        xu4 listIterator = this.m.listIterator(0);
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
        t16 t16Var = this.a;
        p97 p97Var = (p97) t16Var.j;
        if (p97Var != null) {
            p97Var.i0(null);
            t16Var.j = null;
        }
        fzb fzbVar = (fzb) t16Var.i;
        if (fzbVar != null) {
            fzbVar.h();
            t16Var.i = null;
        }
        t16Var.f = null;
        t16Var.h = null;
        t16Var.g = null;
        t16Var.a = false;
        this.j.h();
        this.k = false;
    }
}
