package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class wo8 {
    public static final wo8 H;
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
    public final vz6 B;
    public final long C;
    public final long D;
    public final long E;
    public final ixe F;
    public final fxe G;
    public final n94 a;
    public final int b;
    public final jia c;
    public final oo8 d;
    public final oo8 e;
    public final int f;
    public final zn8 g;
    public final int h;
    public final boolean i;
    public final cne j;
    public final int k;
    public final edf l;
    public final vz6 m;
    public final float n;
    public final float o;
    public final int p;
    public final n10 q;
    public final k63 r;
    public final hi3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        jia jiaVar = jia.l;
        oo8 oo8Var = jia.k;
        zn8 zn8Var = zn8.d;
        edf edfVar = edf.d;
        yme ymeVar = cne.a;
        vz6 vz6Var = vz6.M;
        H = new wo8(null, 0, jiaVar, oo8Var, oo8Var, 0, zn8Var, 0, false, edfVar, ymeVar, 0, vz6Var, 1.0f, 1.0f, n10.i, 0, k63.d, hi3.c, 0, false, false, 1, 0, 1, false, false, vz6Var, 5000L, 15000L, 3000L, ixe.b, fxe.J);
        String str = t7f.a;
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

    public wo8(n94 n94Var, int i, jia jiaVar, oo8 oo8Var, oo8 oo8Var2, int i2, zn8 zn8Var, int i3, boolean z, edf edfVar, cne cneVar, int i4, vz6 vz6Var, float f, float f2, n10 n10Var, int i5, k63 k63Var, hi3 hi3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, vz6 vz6Var2, long j, long j2, long j3, ixe ixeVar, fxe fxeVar) {
        this.a = n94Var;
        this.b = i;
        this.c = jiaVar;
        this.d = oo8Var;
        this.e = oo8Var2;
        this.f = i2;
        this.g = zn8Var;
        this.h = i3;
        this.i = z;
        this.l = edfVar;
        this.j = cneVar;
        this.k = i4;
        this.m = vz6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = n10Var;
        this.r = k63Var;
        this.s = hi3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = vz6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = ixeVar;
        this.G = fxeVar;
    }

    public final wo8 a(ixe ixeVar) {
        boolean z;
        cne cneVar = this.j;
        boolean p = cneVar.p();
        jia jiaVar = this.c;
        if (!p && jiaVar.a.b >= cneVar.o()) {
            z = false;
        } else {
            z = true;
        }
        evh.q(z);
        return new wo8(this.a, this.b, jiaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cneVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, ixeVar, this.G);
    }

    public final wo8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        cne cneVar = this.j;
        boolean p = cneVar.p();
        jia jiaVar = this.c;
        if (p || jiaVar.a.b < cneVar.o()) {
            z3 = true;
        }
        evh.q(z3);
        return new wo8(this.a, this.b, jiaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cneVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final wo8 c(cne cneVar, jia jiaVar, int i) {
        boolean z;
        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
            z = false;
        } else {
            z = true;
        }
        evh.q(z);
        return new wo8(this.a, this.b, jiaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cneVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final wo8 d(fxe fxeVar) {
        boolean z;
        cne cneVar = this.j;
        boolean p = cneVar.p();
        jia jiaVar = this.c;
        if (!p && jiaVar.a.b >= cneVar.o()) {
            z = false;
        } else {
            z = true;
        }
        evh.q(z);
        return new wo8(this.a, this.b, jiaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, cneVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, fxeVar);
    }

    public final wo8 e(lo8 lo8Var, boolean z, boolean z2) {
        vz6 vz6Var;
        float f;
        float f2;
        n10 n10Var;
        k63 k63Var;
        int i;
        boolean z3;
        vz6 vz6Var2;
        ixe ixeVar;
        int i2;
        boolean a = lo8Var.a(16);
        boolean a2 = lo8Var.a(17);
        jia jiaVar = this.c;
        jia a3 = jiaVar.a(a, a2);
        oo8 b = this.d.b(a, a2);
        oo8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        cne cneVar = this.j;
        if (!a2 && a && !cneVar.p()) {
            int i3 = jiaVar.a.b;
            if (cneVar.o() != 1) {
                bne m = cneVar.m(i3, new bne(), 0L);
                bv5 p = dv5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    zme f3 = cneVar.f(i4, new zme(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                cneVar = new ane(dv5.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            cneVar = cne.a;
        }
        cne cneVar2 = cneVar;
        if (!lo8Var.a(18)) {
            vz6Var = vz6.M;
        } else {
            vz6Var = this.m;
        }
        vz6 vz6Var3 = vz6Var;
        if (!lo8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!lo8Var.a(21)) {
            n10Var = n10.i;
        } else {
            n10Var = this.q;
        }
        n10 n10Var2 = n10Var;
        if (!lo8Var.a(28)) {
            k63Var = k63.d;
        } else {
            k63Var = this.r;
        }
        k63 k63Var2 = k63Var;
        if (!lo8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!lo8Var.a(18)) {
            vz6Var2 = vz6.M;
        } else {
            vz6Var2 = this.B;
        }
        vz6 vz6Var4 = vz6Var2;
        if (!z2 && lo8Var.a(30)) {
            ixeVar = this.F;
        } else {
            ixeVar = ixe.b;
        }
        ixe ixeVar2 = ixeVar;
        if (!cneVar2.p() && a3.a.b >= cneVar2.o()) {
            z4 = false;
        }
        evh.q(z4);
        return new wo8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, cneVar2, this.k, vz6Var3, f, f2, n10Var2, this.p, k63Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, vz6Var4, this.C, this.D, this.E, ixeVar2, this.G);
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
        zme zmeVar;
        int i4;
        ea[] eaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        n94 n94Var = this.a;
        if (n94Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(n94.w, n94Var.a);
            bundle4.putLong(n94.x, n94Var.b);
            bundle4.putString(n94.y, n94Var.getMessage());
            bundle4.putBundle(n94.J, n94Var.c);
            Throwable cause = n94Var.getCause();
            if (cause != null) {
                bundle4.putString(n94.H, cause.getClass().getName());
                bundle4.putString(n94.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        jia jiaVar = this.c;
        if (i < 3 || !jiaVar.equals(jia.l)) {
            bundle3.putBundle(b0, jiaVar.b(i));
        }
        oo8 oo8Var = this.d;
        if (i < 3 || !jia.k.a(oo8Var)) {
            bundle3.putBundle(d0, oo8Var.c(i));
        }
        oo8 oo8Var2 = this.e;
        if (i < 3 || !jia.k.a(oo8Var2)) {
            bundle3.putBundle(e0, oo8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        zn8 zn8Var = zn8.d;
        zn8 zn8Var2 = this.g;
        if (!zn8Var2.equals(zn8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(zn8.e, zn8Var2.a);
            bundle5.putFloat(zn8.f, zn8Var2.b);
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
        yme ymeVar = cne.a;
        cne cneVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!cneVar.equals(ymeVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = cneVar.o();
            bne bneVar = new bne();
            int i8 = 0;
            while (i8 < o) {
                bne m = cneVar.m(i8, bneVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!nz6.g.equals(m.b)) {
                    bundle6.putBundle(bne.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(bne.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(bne.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(bne.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(bne.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(bne.w, z6);
                }
                hz6 hz6Var = m.i;
                if (hz6Var != null) {
                    bundle6.putBundle(bne.x, hz6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(bne.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(bne.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(bne.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(bne.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(bne.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(bne.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(bne.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = cneVar.h();
            zme zmeVar2 = new zme();
            int i11 = 0;
            while (i11 < h) {
                zme f = cneVar.f(i11, zmeVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(zme.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(zme.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(zme.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(zme.j, z8);
                }
                fa faVar = fa.c;
                if (!faVar.equals(faVar)) {
                    String str = zme.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    da[] daVarArr = faVar.b;
                    i3 = h;
                    int length = daVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        da daVar = daVarArr[i14];
                        daVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        zme zmeVar3 = zmeVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(da.h, j11);
                        bundle9.putInt(da.i, daVar.a);
                        bundle9.putInt(da.o, -1);
                        bundle9.putParcelableArrayList(da.j, new ArrayList<>(Arrays.asList(daVar.b)));
                        String str2 = da.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        nz6[] nz6VarArr = daVar.c;
                        int i16 = i11;
                        int length2 = nz6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            nz6 nz6Var = nz6VarArr[i17];
                            int i18 = i17;
                            if (nz6Var == null) {
                                b = null;
                            } else {
                                b = nz6Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(da.k, daVar.d);
                        bundle9.putLongArray(da.l, daVar.e);
                        bundle9.putLong(da.m, 0L);
                        bundle9.putBoolean(da.n, false);
                        bundle9.putStringArrayList(da.q, new ArrayList<>(Arrays.asList(daVar.f)));
                        String str3 = da.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (ea eaVar : daVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(da.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        zmeVar2 = zmeVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    zmeVar = zmeVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(fa.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    zmeVar = zmeVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(zme.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(zme.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                zmeVar2 = zmeVar;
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
                iArr[0] = cneVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = cneVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(cne.b, new w41(arrayList8));
            bundle12.putBinder(cne.c, new w41(arrayList3));
            bundle12.putIntArray(cne.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        edf edfVar = edf.d;
        edf edfVar2 = this.l;
        if (!edfVar2.equals(edfVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = edfVar2.a;
            if (i21 != 0) {
                bundle13.putInt(edf.e, i21);
            }
            int i22 = edfVar2.b;
            if (i22 != 0) {
                bundle13.putInt(edf.f, i22);
            }
            float f2 = edfVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(edf.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        vz6 vz6Var = vz6.M;
        vz6 vz6Var2 = this.m;
        if (!vz6Var2.equals(vz6Var)) {
            bundle.putBundle(N, vz6Var2.c(i));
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
        n10 n10Var = n10.i;
        n10 n10Var2 = this.q;
        if (!n10Var2.equals(n10Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = n10Var2.a;
            if (i24 != 0) {
                bundle14.putInt(n10.j, i24);
            }
            int i25 = n10Var2.b;
            if (i25 != 0) {
                bundle14.putInt(n10.k, i25);
            }
            int i26 = n10Var2.c;
            if (i26 != 1) {
                bundle14.putInt(n10.l, i26);
            }
            int i27 = n10Var2.d;
            if (i27 != 1) {
                bundle14.putInt(n10.m, i27);
            }
            int i28 = n10Var2.e;
            if (i28 != 0) {
                bundle14.putInt(n10.n, i28);
            }
            boolean z9 = n10Var2.f;
            if (z9) {
                bundle14.putBoolean(n10.o, z9);
            }
            boolean z10 = n10Var2.g;
            if (!z10) {
                bundle14.putBoolean(n10.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        k63 k63Var = k63.d;
        k63 k63Var2 = this.r;
        if (!k63Var2.equals(k63Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = k63.e;
            oh9 oh9Var = k63Var2.a;
            bv5 p = dv5.p();
            for (int i29 = 0; i29 < oh9Var.d; i29++) {
                if (((j63) oh9Var.get(i29)).d == null) {
                    p.c((j63) oh9Var.get(i29));
                }
            }
            oh9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            xr4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                j63 j63Var = (j63) listIterator.next();
                Bundle a = j63Var.a();
                Bitmap bitmap = j63Var.d;
                if (bitmap != null) {
                    a.putParcelable(j63.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(k63.f, k63Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        hi3 hi3Var = hi3.c;
        hi3 hi3Var2 = this.s;
        if (!hi3Var2.equals(hi3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = hi3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(hi3.d, i30);
            }
            int i31 = hi3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(hi3.e, i31);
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
        vz6 vz6Var3 = vz6.M;
        vz6 vz6Var4 = this.B;
        if (!vz6Var4.equals(vz6Var3)) {
            bundle.putBundle(h0, vz6Var4.c(i));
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
        ixe ixeVar = ixe.b;
        ixe ixeVar2 = this.F;
        if (!ixeVar2.equals(ixeVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(ixe.c, v41.e(ixeVar2.a, new g51((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        fxe fxeVar = fxe.J;
        fxe fxeVar2 = this.G;
        if (!fxeVar2.equals(fxeVar)) {
            bundle.putBundle(l0, fxeVar2.c());
        }
        return bundle;
    }
}
