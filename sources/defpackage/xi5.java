package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class xi5 {
    public final f6b a;
    public final rq9 b;
    public final xa3 c;
    public final sq5 d;
    public final sq5 e;
    public final sq5 f;
    public final sq5 g;
    public final HashSet h;
    public final HashSet i;
    public final ukb j;
    public boolean k;
    public String l;
    public sq5 m;

    public xi5(pdd pddVar, yb3 yb3Var, rq9 rq9Var, xa3 xa3Var) {
        this.a = new f6b(new n25(pddVar, (byte) 10));
        this.b = rq9Var;
        this.c = xa3Var;
        sq5 c = yb3Var.c(0);
        c.getClass();
        this.d = c;
        sq5 c2 = yb3Var.c(1);
        c2.getClass();
        this.e = c2;
        sq5 c3 = yb3Var.c(2);
        c3.getClass();
        this.f = c3;
        sq5 c4 = yb3Var.c(3);
        c4.getClass();
        this.g = c4;
        u0f.p(!c.isEmpty());
        tj5 tj5Var = (tj5) c.get(0);
        tj5Var.getClass();
        this.h = new HashSet(tj5Var.a());
        this.i = new HashSet();
        this.j = new ukb(new Handler(egc.z(), null));
        this.l = ((tj5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, c6b c6bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = c6bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(c6bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(b6b b6bVar, List list, pq5 pq5Var, pq5 pq5Var2) {
        Uri build;
        c6b c6bVar = b6bVar.c;
        wq5 wq5Var = c6bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tj5 tj5Var = (tj5) it.next();
            Uri uri = (Uri) tj5Var.b.get(b6bVar.a);
            String str = tj5Var.a.b;
            uri.getClass();
            if (wq5Var.containsKey(str)) {
                build = (Uri) wq5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, c6bVar).build();
            }
            if (build != null) {
                pq5Var.c(build);
                pq5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new qi5(this, str, (byte) 1), j);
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
        yb3 yb3Var = (yb3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && yb3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (xb3 xb3Var : yb3Var.d.values()) {
            if (i != 0) {
                uri = xb3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                xb3Var.f(str, z);
            } else {
                xb3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        qq5 listIterator = this.m.listIterator(0);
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
        f6b f6bVar = this.a;
        wz6 wz6Var = f6bVar.i;
        if (wz6Var != null) {
            wz6Var.c0(null);
            f6bVar.i = null;
        }
        ukb ukbVar = f6bVar.h;
        if (ukbVar != null) {
            ukbVar.f();
            f6bVar.h = null;
        }
        f6bVar.e = null;
        f6bVar.g = null;
        f6bVar.f = null;
        f6bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
