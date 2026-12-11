package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
public final class wc3 {
    public final lg6 a;
    public final mga b;
    public final int[] c;
    public final int d;
    public final o93 e;
    public final long f;
    public final wn8 g;
    public final uc3[] h;
    public m94 i;
    public g83 j;
    public int k;
    public ti0 l;
    public boolean m;

    public wc3(w41 w41Var, lg6 lg6Var, g83 g83Var, mga mgaVar, int i, int[] iArr, m94 m94Var, int i2, o93 o93Var, long j, boolean z, dh9 dh9Var, wn8 wn8Var) {
        int i3;
        rj9 rj9Var;
        uc3[] uc3VarArr;
        la4 pu4Var;
        sr4 sr4Var;
        int i4;
        x41 x41Var;
        this.a = lg6Var;
        this.j = g83Var;
        this.b = mgaVar;
        this.c = iArr;
        this.i = m94Var;
        this.d = i2;
        this.e = o93Var;
        this.k = i;
        this.f = j;
        wn8 wn8Var2 = wn8Var;
        this.g = wn8Var2;
        long d = g83Var.d(i);
        ArrayList a = a();
        this.h = new uc3[m94Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h.length) {
            rj9 rj9Var2 = (rj9) a.get(m94Var.j(i6));
            gi0 a0 = mgaVar.a0(rj9Var2.b);
            uc3[] uc3VarArr2 = this.h;
            gi0 gi0Var = a0 == null ? (gi0) rj9Var2.b.get(i5) : a0;
            sr4 sr4Var2 = rj9Var2.a;
            String str = sr4Var2.s;
            if (tl7.l(str)) {
                if (!w41Var.b) {
                    x41Var = null;
                    rj9Var = rj9Var2;
                    uc3VarArr = uc3VarArr2;
                    x41 x41Var2 = x41Var;
                    long j2 = d;
                    int i7 = i6;
                    uc3VarArr[i7] = new uc3(j2, rj9Var, gi0Var, x41Var2, 0L, rj9Var.b());
                    i6 = i7 + 1;
                    wn8Var2 = wn8Var;
                    d = j2;
                    i5 = 0;
                } else {
                    pu4Var = new wmb(((rrf) w41Var.c).v(sr4Var2), sr4Var2);
                }
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    if (Objects.equals(str, "image/jpeg")) {
                        pu4Var = new jl5(1, (byte) 1);
                    } else if (Objects.equals(str, "image/png")) {
                        pu4Var = new in0((byte) 1);
                    } else {
                        if (z) {
                            i3 = 4;
                        } else {
                            i3 = 0;
                        }
                        rj9Var = rj9Var2;
                        uc3VarArr = uc3VarArr2;
                        pu4Var = new pu4((rrf) w41Var.c, (w41Var.b ? i3 : i3 | 32) | pu4.g(3), null, dh9Var, wn8Var2);
                        sr4Var = sr4Var2;
                    }
                } else {
                    rj9Var = rj9Var2;
                    sr4Var = sr4Var2;
                    uc3VarArr = uc3VarArr2;
                    if (!w41Var.b) {
                        i4 = 3;
                    } else {
                        i4 = 1;
                    }
                    pu4Var = new rr6((rrf) w41Var.c, i4);
                }
                x41Var = new x41(pu4Var, i2, sr4Var);
                x41 x41Var22 = x41Var;
                long j22 = d;
                int i72 = i6;
                uc3VarArr[i72] = new uc3(j22, rj9Var, gi0Var, x41Var22, 0L, rj9Var.b());
                i6 = i72 + 1;
                wn8Var2 = wn8Var;
                d = j22;
                i5 = 0;
            }
            rj9Var = rj9Var2;
            sr4Var = sr4Var2;
            uc3VarArr = uc3VarArr2;
            x41Var = new x41(pu4Var, i2, sr4Var);
            x41 x41Var222 = x41Var;
            long j222 = d;
            int i722 = i6;
            uc3VarArr[i722] = new uc3(j222, rj9Var, gi0Var, x41Var222, 0L, rj9Var.b());
            i6 = i722 + 1;
            wn8Var2 = wn8Var;
            d = j222;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ha) list.get(i)).c);
        }
        return arrayList;
    }

    public final uc3 b(int i) {
        uc3[] uc3VarArr = this.h;
        uc3 uc3Var = uc3VarArr[i];
        gi0 a0 = this.b.a0(uc3Var.b.b);
        if (a0 != null && !a0.equals(uc3Var.c)) {
            uc3 uc3Var2 = new uc3(uc3Var.e, uc3Var.b, a0, uc3Var.a, uc3Var.f, uc3Var.d);
            uc3VarArr[i] = uc3Var2;
            return uc3Var2;
        }
        return uc3Var;
    }
}
