package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class ya3 {
    public final vb6 a;
    public final hba b;
    public final int[] c;
    public final int d;
    public final q73 e;
    public final long f;
    public final hi8 g;
    public final wa3[] h;
    public n74 i;
    public i63 j;
    public int k;
    public kh0 l;
    public boolean m;

    public ya3(o31 o31Var, vb6 vb6Var, i63 i63Var, hba hbaVar, int i, int[] iArr, n74 n74Var, int i2, q73 q73Var, long j, boolean z, rb9 rb9Var, hi8 hi8Var) {
        int i3;
        ee9 ee9Var;
        wa3[] wa3VarArr;
        n84 es4Var;
        ip4 ip4Var;
        int i4;
        p31 p31Var;
        this.a = vb6Var;
        this.j = i63Var;
        this.b = hbaVar;
        this.c = iArr;
        this.i = n74Var;
        this.d = i2;
        this.e = q73Var;
        this.k = i;
        this.f = j;
        hi8 hi8Var2 = hi8Var;
        this.g = hi8Var2;
        long d = i63Var.d(i);
        ArrayList a = a();
        this.h = new wa3[n74Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            ee9 ee9Var2 = (ee9) a.get(n74Var.j(i6));
            xg0 G = hbaVar.G(ee9Var2.b);
            wa3[] wa3VarArr2 = this.h;
            xg0 xg0Var = G == null ? (xg0) ee9Var2.b.get(i5) : G;
            ip4 ip4Var2 = ee9Var2.a;
            String str = ip4Var2.s;
            if (lh7.l(str)) {
                if (!o31Var.b) {
                    p31Var = null;
                    ee9Var = ee9Var2;
                    wa3VarArr = wa3VarArr2;
                    p31 p31Var2 = p31Var;
                    long j2 = d;
                    int i7 = i6;
                    wa3VarArr[i7] = new wa3(j2, ee9Var, xg0Var, p31Var2, 0L, ee9Var.b());
                    i6 = i7 + 1;
                    hi8Var2 = hi8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    es4Var = new dhb(((rlf) o31Var.c).s(ip4Var2), ip4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        es4Var = new vg5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        es4Var = new zl0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        ee9Var = ee9Var2;
                        wa3VarArr = wa3VarArr2;
                        es4Var = new es4((rlf) o31Var.c, (o31Var.b ? i3 : i3 | 32) | es4.g(3), null, rb9Var, hi8Var2);
                        ip4Var = ip4Var2;
                    }
                } else {
                    ee9Var = ee9Var2;
                    ip4Var = ip4Var2;
                    wa3VarArr = wa3VarArr2;
                    if (!o31Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    es4Var = new an6((rlf) o31Var.c, i4);
                }
                p31Var = new p31(es4Var, i2, ip4Var);
                p31 p31Var22 = p31Var;
                long j22 = d;
                int i72 = i6;
                wa3VarArr[i72] = new wa3(j22, ee9Var, xg0Var, p31Var22, 0L, ee9Var.b());
                i6 = i72 + 1;
                hi8Var2 = hi8Var;
                d = j22;
                i5 = 0;
            }
            ee9Var = ee9Var2;
            ip4Var = ip4Var2;
            wa3VarArr = wa3VarArr2;
            p31Var = new p31(es4Var, i2, ip4Var);
            p31 p31Var222 = p31Var;
            long j222 = d;
            int i722 = i6;
            wa3VarArr[i722] = new wa3(j222, ee9Var, xg0Var, p31Var222, 0L, ee9Var.b());
            i6 = i722 + 1;
            hi8Var2 = hi8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ea) list.get(i)).c);
        }
        return arrayList;
    }

    public final wa3 b(int i) {
        wa3[] wa3VarArr = this.h;
        wa3 wa3Var = wa3VarArr[i];
        xg0 G = this.b.G(wa3Var.b.b);
        if (G != null && !G.equals(wa3Var.c)) {
            wa3 wa3Var2 = new wa3(wa3Var.e, wa3Var.b, G, wa3Var.a, wa3Var.f, wa3Var.d);
            wa3VarArr[i] = wa3Var2;
            return wa3Var2;
        }
        return wa3Var;
    }
}
