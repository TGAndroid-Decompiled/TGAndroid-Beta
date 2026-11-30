package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class xb3 {
    public final tj5 a;
    public final HashMap b;
    public final boolean c;
    public final yb3 d;

    public xb3(yb3 yb3Var, tj5 tj5Var, boolean z) {
        this.d = yb3Var;
        this.a = tj5Var;
        HashMap hashMap = new HashMap();
        tdc n = tj5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) tj5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new wb3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        u0f.p(hashMap.containsKey(uri));
        wb3 wb3Var = (wb3) hashMap.get(uri);
        wb3Var.getClass();
        wb3Var.r = SystemClock.elapsedRealtime() + j;
        yb3 yb3Var = this.d;
        xi5 xi5Var = yb3Var.y;
        if (((xi5Var == null || !xi5Var.k || str != null) && f(str, false)) || ((uri2 = yb3Var.I) != null && !uri.equals(uri2))) {
            return true;
        }
        sq5 sq5Var = yb3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < sq5Var.size(); i++) {
            Uri b = ((tj5) sq5Var.get(i)).b();
            xb3 xb3Var = (xb3) yb3Var.d.get(b);
            xb3Var.getClass();
            if (!xb3Var.c(elapsedRealtime, b)) {
                yb3Var.I = b;
                xb3Var.d(b, yb3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final ij5 b(Uri uri) {
        HashMap hashMap = this.b;
        u0f.p(hashMap.containsKey(uri));
        wb3 wb3Var = (wb3) hashMap.get(uri);
        wb3Var.getClass();
        return wb3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        u0f.p(hashMap.containsKey(uri));
        wb3 wb3Var = (wb3) hashMap.get(uri);
        wb3Var.getClass();
        if (j <= wb3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        u0f.p(hashMap.containsKey(uri));
        wb3 wb3Var = (wb3) hashMap.get(uri);
        wb3Var.getClass();
        wb3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        u0f.p(hashMap.containsKey(uri));
        wb3 wb3Var = (wb3) hashMap.get(uri);
        wb3Var.getClass();
        if (z) {
            uri2 = wb3Var.a();
        } else {
            uri2 = wb3Var.a;
        }
        wb3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        tj5 tj5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (wb3 wb3Var : hashMap.values()) {
                if (wb3Var.b.contains(str)) {
                    wb3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    wb3 wb3Var2 = (wb3) it.next();
                    if (!wb3Var2.b.contains(tj5Var.d) && elapsedRealtime > wb3Var2.r) {
                        str = (String) wb3Var2.b.iterator().next();
                        break;
                    }
                } else {
                    str = null;
                    break;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = tj5Var.b();
        u0f.p(tj5Var.b.containsKey(str));
        tj5Var.d = str;
        Uri b2 = tj5Var.b();
        yb3 yb3Var = this.d;
        if (b.equals(yb3Var.I)) {
            yb3Var.h(b2, z);
        }
        wb3 wb3Var3 = (wb3) hashMap.get(b);
        wb3Var3.getClass();
        wb3 wb3Var4 = (wb3) hashMap.get(b2);
        wb3Var4.getClass();
        wb3Var4.x = wb3Var3.x;
        wb3Var3.x = false;
        return true;
    }
}
