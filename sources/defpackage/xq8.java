package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class xq8 {
    public static final xq8 H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public final int A;
    public final x07 B;
    public final long C;
    public final long D;
    public final long E;
    public final dfc F;
    public final bfc G;
    public final a94 a;
    public final int b;
    public final hla c;
    public final pq8 d;
    public final pq8 e;
    public final int f;
    public final bq8 g;
    public final int h;
    public final boolean i;
    public final y4c j;
    public final int k;
    public final buc l;
    public final x07 m;
    public final float n;
    public final float o;
    public final int p;
    public final z00 q;
    public final d73 r;
    public final ph3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        hla hlaVar = hla.l;
        pq8 pq8Var = hla.k;
        bq8 bq8Var = bq8.d;
        buc bucVar = buc.d;
        u4c u4cVar = y4c.a;
        x07 x07Var = x07.M;
        H = new xq8(null, 0, hlaVar, pq8Var, pq8Var, 0, bq8Var, 0, false, bucVar, u4cVar, 0, x07Var, 1.0f, 1.0f, z00.i, 0, d73.d, ph3.c, 0, false, false, 1, 0, 1, false, false, x07Var, 5000L, 15000L, 3000L, dfc.b, bfc.J);
        String str = spc.a;
        I = "1";
        J = "2";
        K = "3";
        L = "4";
        M = "5";
        N = "6";
        O = "7";
        P = "x";
        Q = "8";
        R = "9";
        S = "a";
        T = "b";
        U = "c";
        V = "d";
        W = "e";
        X = "f";
        Y = "g";
        Z = "h";
        a0 = "i";
        b0 = "j";
        c0 = "k";
        d0 = "l";
        e0 = "m";
        f0 = "n";
        g0 = "o";
        h0 = "p";
        i0 = "q";
        j0 = "r";
        k0 = "s";
        l0 = "t";
        m0 = "u";
        n0 = "v";
        o0 = "y";
    }

    public xq8(a94 a94Var, int i, hla hlaVar, pq8 pq8Var, pq8 pq8Var2, int i2, bq8 bq8Var, int i3, boolean z, buc bucVar, y4c y4cVar, int i4, x07 x07Var, float f, float f2, z00 z00Var, int i5, d73 d73Var, ph3 ph3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, x07 x07Var2, long j, long j2, long j3, dfc dfcVar, bfc bfcVar) {
        this.a = a94Var;
        this.b = i;
        this.c = hlaVar;
        this.d = pq8Var;
        this.e = pq8Var2;
        this.f = i2;
        this.g = bq8Var;
        this.h = i3;
        this.i = z;
        this.l = bucVar;
        this.j = y4cVar;
        this.k = i4;
        this.m = x07Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = z00Var;
        this.r = d73Var;
        this.s = ph3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = x07Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = dfcVar;
        this.G = bfcVar;
    }

    public final xq8 a(dfc dfcVar) {
        boolean z;
        y4c y4cVar = this.j;
        boolean p = y4cVar.p();
        hla hlaVar = this.c;
        if (!p && hlaVar.a.b >= y4cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        uaf.p(z);
        return new xq8(this.a, this.b, hlaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, y4cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, dfcVar, this.G);
    }

    public final xq8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        y4c y4cVar = this.j;
        boolean p = y4cVar.p();
        hla hlaVar = this.c;
        if (p || hlaVar.a.b < y4cVar.o()) {
            z3 = true;
        }
        uaf.p(z3);
        return new xq8(this.a, this.b, hlaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, y4cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final xq8 c(y4c y4cVar, hla hlaVar, int i) {
        boolean z;
        if (!y4cVar.p() && hlaVar.a.b >= y4cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        uaf.p(z);
        return new xq8(this.a, this.b, hlaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, y4cVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final xq8 d(bfc bfcVar) {
        boolean z;
        y4c y4cVar = this.j;
        boolean p = y4cVar.p();
        hla hlaVar = this.c;
        if (!p && hlaVar.a.b >= y4cVar.o()) {
            z = false;
        } else {
            z = true;
        }
        uaf.p(z);
        return new xq8(this.a, this.b, hlaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, y4cVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, bfcVar);
    }

    public final xq8 e(mq8 mq8Var, boolean z, boolean z2) {
        x07 x07Var;
        float f;
        float f2;
        z00 z00Var;
        d73 d73Var;
        int i;
        boolean z3;
        x07 x07Var2;
        dfc dfcVar;
        int i2;
        boolean a = mq8Var.a(16);
        boolean a2 = mq8Var.a(17);
        hla hlaVar = this.c;
        hla a3 = hlaVar.a(a, a2);
        pq8 b = this.d.b(a, a2);
        pq8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        y4c y4cVar = this.j;
        if (!a2 && a && !y4cVar.p()) {
            int i3 = hlaVar.a.b;
            if (y4cVar.o() != 1) {
                x4c m = y4cVar.m(i3, new x4c(), 0L);
                iv5 p = lv5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    v4c f3 = y4cVar.f(i4, new v4c(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                y4cVar = new w4c(lv5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            y4cVar = y4c.a;
        }
        y4c y4cVar2 = y4cVar;
        if (!mq8Var.a(18)) {
            x07Var = x07.M;
        } else {
            x07Var = this.m;
        }
        x07 x07Var3 = x07Var;
        if (!mq8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!mq8Var.a(21)) {
            z00Var = z00.i;
        } else {
            z00Var = this.q;
        }
        z00 z00Var2 = z00Var;
        if (!mq8Var.a(28)) {
            d73Var = d73.d;
        } else {
            d73Var = this.r;
        }
        d73 d73Var2 = d73Var;
        if (!mq8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!mq8Var.a(18)) {
            x07Var2 = x07.M;
        } else {
            x07Var2 = this.B;
        }
        x07 x07Var4 = x07Var2;
        if (!z2 && mq8Var.a(30)) {
            dfcVar = this.F;
        } else {
            dfcVar = dfc.b;
        }
        dfc dfcVar2 = dfcVar;
        if (!y4cVar2.p() && a3.a.b >= y4cVar2.o()) {
            z4 = false;
        }
        uaf.p(z4);
        return new xq8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, y4cVar2, this.k, x07Var3, f, f2, z00Var2, this.p, d73Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, x07Var4, this.C, this.D, this.E, dfcVar2, this.G);
    }

    public final Bundle f(int i) {
        Bundle bundle;
        long j;
        long j2;
        long j3;
        int i2;
        boolean z;
        Bundle bundle2;
        ArrayList arrayList;
        int i3;
        v4c v4cVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        a94 a94Var = this.a;
        if (a94Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(a94.w, a94Var.a);
            bundle4.putLong(a94.x, a94Var.b);
            bundle4.putString(a94.y, a94Var.getMessage());
            bundle4.putBundle(a94.G, a94Var.c);
            Throwable cause = a94Var.getCause();
            if (cause != null) {
                bundle4.putString(a94.E, cause.getClass().getName());
                bundle4.putString(a94.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        hla hlaVar = this.c;
        if (i < 3 || !hlaVar.equals(hla.l)) {
            bundle3.putBundle(b0, hlaVar.b(i));
        }
        pq8 pq8Var = this.d;
        if (i < 3 || !hla.k.a(pq8Var)) {
            bundle3.putBundle(d0, pq8Var.c(i));
        }
        pq8 pq8Var2 = this.e;
        if (i < 3 || !hla.k.a(pq8Var2)) {
            bundle3.putBundle(e0, pq8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        bq8 bq8Var = bq8.d;
        bq8 bq8Var2 = this.g;
        if (!bq8Var2.equals(bq8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(bq8.e, bq8Var2.a);
            bundle5.putFloat(bq8.f, bq8Var2.b);
            bundle3.putBundle(I, bundle5);
        }
        int i7 = this.h;
        if (i7 != 0) {
            bundle3.putInt(J, i7);
        }
        boolean z2 = this.i;
        if (z2) {
            bundle3.putBoolean(K, z2);
        }
        u4c u4cVar = y4c.a;
        y4c y4cVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!y4cVar.equals(u4cVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = y4cVar.o();
            x4c x4cVar = new x4c();
            int i8 = 0;
            while (i8 < o) {
                x4c m = y4cVar.m(i8, x4cVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!p07.g.equals(m.b)) {
                    bundle6.putBundle(x4c.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(x4c.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(x4c.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(x4c.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(x4c.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(x4c.w, z6);
                }
                j07 j07Var = m.i;
                if (j07Var != null) {
                    bundle6.putBundle(x4c.x, j07Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(x4c.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(x4c.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(x4c.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(x4c.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(x4c.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(x4c.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(x4c.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = y4cVar.h();
            v4c v4cVar2 = new v4c();
            int i11 = 0;
            while (i11 < h) {
                v4c f = y4cVar.f(i11, v4cVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(v4c.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(v4c.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(v4c.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(v4c.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = v4c.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    fa[] faVarArr = haVar.b;
                    i3 = h;
                    int length = faVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        fa faVar = faVarArr[i14];
                        faVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        v4c v4cVar3 = v4cVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        p07[] p07VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = p07VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            p07 p07Var = p07VarArr[i17];
                            int i18 = i17;
                            if (p07Var == null) {
                                b = null;
                            } else {
                                b = p07Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(fa.k, faVar.d);
                        bundle9.putLongArray(fa.l, faVar.e);
                        bundle9.putLong(fa.m, 0L);
                        bundle9.putBoolean(fa.n, false);
                        bundle9.putStringArrayList(fa.q, new ArrayList<>(Arrays.asList(faVar.f)));
                        String str3 = fa.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (ga gaVar : faVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(fa.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        v4cVar2 = v4cVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    v4cVar = v4cVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    v4cVar = v4cVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(v4c.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(v4c.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                v4cVar2 = v4cVar;
                bundle3 = bundle2;
                arrayList2 = arrayList;
                j4 = 0;
                z4 = true;
            }
            Bundle bundle11 = bundle3;
            ArrayList arrayList8 = arrayList2;
            int[] iArr = new int[o];
            if (o > 0) {
                z = true;
                i2 = 0;
                iArr[0] = y4cVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = y4cVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(y4c.b, new l41(arrayList8));
            bundle12.putBinder(y4c.c, new l41(arrayList3));
            bundle12.putIntArray(y4c.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        buc bucVar = buc.d;
        buc bucVar2 = this.l;
        if (!bucVar2.equals(bucVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = bucVar2.a;
            if (i21 != 0) {
                bundle13.putInt(buc.e, i21);
            }
            int i22 = bucVar2.b;
            if (i22 != 0) {
                bundle13.putInt(buc.f, i22);
            }
            float f2 = bucVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(buc.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        x07 x07Var = x07.M;
        x07 x07Var2 = this.m;
        if (!x07Var2.equals(x07Var)) {
            bundle.putBundle(N, x07Var2.c(i));
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            bundle.putFloat(O, f3);
        }
        float f4 = this.o;
        if (f4 != 1.0f) {
            bundle.putFloat(P, f4);
        }
        int i23 = this.p;
        if (i23 != 0) {
            bundle.putInt(o0, i23);
        }
        z00 z00Var = z00.i;
        z00 z00Var2 = this.q;
        if (!z00Var2.equals(z00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = z00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(z00.j, i24);
            }
            int i25 = z00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(z00.k, i25);
            }
            int i26 = z00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(z00.l, i26);
            }
            int i27 = z00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(z00.m, i27);
            }
            int i28 = z00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(z00.n, i28);
            }
            boolean z9 = z00Var2.f;
            if (z9) {
                bundle14.putBoolean(z00.o, z9);
            }
            boolean z10 = z00Var2.g;
            if (!z10) {
                bundle14.putBoolean(z00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        d73 d73Var = d73.d;
        d73 d73Var2 = this.r;
        if (!d73Var2.equals(d73Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = d73.e;
            gk9 gk9Var = d73Var2.a;
            iv5 p = lv5.p();
            for (int i29 = 0; i29 < gk9Var.d; i29++) {
                if (((c73) gk9Var.get(i29)).d == null) {
                    p.c((c73) gk9Var.get(i29));
                }
            }
            gk9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            jv5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                c73 c73Var = (c73) listIterator.next();
                Bundle a = c73Var.a();
                Bitmap bitmap = c73Var.d;
                if (bitmap != null) {
                    a.putParcelable(c73.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(d73.f, d73Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        ph3 ph3Var = ph3.c;
        ph3 ph3Var2 = this.s;
        if (!ph3Var2.equals(ph3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = ph3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(ph3.d, i30);
            }
            int i31 = ph3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(ph3.e, i31);
            }
            bundle.putBundle(R, bundle16);
        }
        int i32 = this.t;
        if (i32 != 0) {
            bundle.putInt(S, i32);
        }
        boolean z11 = this.u;
        if (z11) {
            bundle.putBoolean(T, z11);
        }
        boolean z12 = this.v;
        if (z12) {
            bundle.putBoolean(U, z12);
        }
        int i33 = this.w;
        if (i33 != 1) {
            bundle.putInt(V, i33);
        }
        int i34 = this.z;
        if (i34 != 0) {
            bundle.putInt(W, i34);
        }
        int i35 = this.A;
        if (i35 != 1) {
            bundle.putInt(X, i35);
        }
        boolean z13 = this.x;
        if (z13) {
            bundle.putBoolean(Y, z13);
        }
        boolean z14 = this.y;
        if (z14) {
            bundle.putBoolean(Z, z14);
        }
        x07 x07Var3 = x07.M;
        x07 x07Var4 = this.B;
        if (!x07Var4.equals(x07Var3)) {
            bundle.putBundle(h0, x07Var4.c(i));
        }
        if (i < 6) {
            j = 0;
        } else {
            j = 5000;
        }
        long j14 = this.C;
        if (j14 != j) {
            bundle.putLong(i0, j14);
        }
        if (i < 6) {
            j2 = 0;
        } else {
            j2 = 15000;
        }
        long j15 = this.D;
        if (j15 != j2) {
            bundle.putLong(j0, j15);
        }
        if (i < 6) {
            j3 = 0;
        } else {
            j3 = 3000;
        }
        long j16 = this.E;
        if (j16 != j3) {
            bundle.putLong(k0, j16);
        }
        dfc dfcVar = dfc.b;
        dfc dfcVar2 = this.F;
        if (!dfcVar2.equals(dfcVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(dfc.c, k41.c(dfcVar2.a, new v41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        bfc bfcVar = bfc.J;
        bfc bfcVar2 = this.G;
        if (!bfcVar2.equals(bfcVar)) {
            bundle.putBundle(l0, bfcVar2.c());
        }
        return bundle;
    }
}
