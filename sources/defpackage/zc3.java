package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class zc3 {
    public final qh6 a;
    public final zia b;
    public final int[] c;
    public final int d;
    public final i93 e;
    public final long f;
    public final jq8 g;
    public final xc3[] h;
    public sa4 i;
    public a83 j;
    public int k;
    public jj0 l;
    public boolean m;

    public zc3(f51 f51Var, qh6 qh6Var, a83 a83Var, zia ziaVar, int i, int[] iArr, sa4 sa4Var, int i2, i93 i93Var, long j, boolean z, gj9 gj9Var, jq8 jq8Var) {
        int i3;
        tl9 tl9Var;
        xc3[] xc3VarArr;
        xb4 iw4Var;
        et4 et4Var;
        int i4;
        g51 g51Var;
        this.a = qh6Var;
        this.j = a83Var;
        this.b = ziaVar;
        this.c = iArr;
        this.i = sa4Var;
        this.d = i2;
        this.e = i93Var;
        this.k = i;
        this.f = j;
        jq8 jq8Var2 = jq8Var;
        this.g = jq8Var2;
        long d = a83Var.d(i);
        ArrayList a = a();
        this.h = new xc3[sa4Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            tl9 tl9Var2 = (tl9) a.get(sa4Var.j(i6));
            wi0 N = ziaVar.N(tl9Var2.b);
            xc3[] xc3VarArr2 = this.h;
            wi0 wi0Var = N == null ? (wi0) tl9Var2.b.get(i5) : N;
            et4 et4Var2 = tl9Var2.a;
            String str = et4Var2.s;
            if (xn7.l(str)) {
                if (!f51Var.b) {
                    g51Var = null;
                    tl9Var = tl9Var2;
                    xc3VarArr = xc3VarArr2;
                    g51 g51Var2 = g51Var;
                    long j2 = d;
                    int i7 = i6;
                    xc3VarArr[i7] = new xc3(j2, tl9Var, wi0Var, g51Var2, 0L, tl9Var.c());
                    i6 = i7 + 1;
                    jq8Var2 = jq8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    iw4Var = new apb(((yji) f51Var.c).m(et4Var2), et4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        iw4Var = new mm5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        iw4Var = new zn0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        tl9Var = tl9Var2;
                        xc3VarArr = xc3VarArr2;
                        iw4Var = new iw4((yji) f51Var.c, (f51Var.b ? i3 : i3 | 32) | iw4.g(3), null, gj9Var, jq8Var2);
                        et4Var = et4Var2;
                    }
                } else {
                    tl9Var = tl9Var2;
                    et4Var = et4Var2;
                    xc3VarArr = xc3VarArr2;
                    if (!f51Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    iw4Var = new xt6((yji) f51Var.c, i4);
                }
                g51Var = new g51(iw4Var, i2, et4Var);
                g51 g51Var22 = g51Var;
                long j22 = d;
                int i72 = i6;
                xc3VarArr[i72] = new xc3(j22, tl9Var, wi0Var, g51Var22, 0L, tl9Var.c());
                i6 = i72 + 1;
                jq8Var2 = jq8Var;
                d = j22;
                i5 = 0;
            }
            tl9Var = tl9Var2;
            et4Var = et4Var2;
            xc3VarArr = xc3VarArr2;
            g51Var = new g51(iw4Var, i2, et4Var);
            g51 g51Var222 = g51Var;
            long j222 = d;
            int i722 = i6;
            xc3VarArr[i722] = new xc3(j222, tl9Var, wi0Var, g51Var222, 0L, tl9Var.c());
            i6 = i722 + 1;
            jq8Var2 = jq8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ga) list.get(i)).c);
        }
        return arrayList;
    }

    public final xc3 b(int i) {
        xc3[] xc3VarArr = this.h;
        xc3 xc3Var = xc3VarArr[i];
        wi0 N = this.b.N(xc3Var.b.b);
        if (N != null && !N.equals(xc3Var.c)) {
            xc3 xc3Var2 = new xc3(xc3Var.e, xc3Var.b, N, xc3Var.a, xc3Var.f, xc3Var.d);
            xc3VarArr[i] = xc3Var2;
            return xc3Var2;
        }
        return xc3Var;
    }
}
