package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class xm8 {
    public static final xm8 H;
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
    public final vx6 B;
    public final long C;
    public final long D;
    public final long E;
    public final r9c F;
    public final o9c G;
    public final f84 a;
    public final int b;
    public final xga c;
    public final pm8 d;
    public final pm8 e;
    public final int f;
    public final bm8 g;
    public final int h;
    public final boolean i;
    public final nzb j;
    public final int k;
    public final ync l;
    public final vx6 m;
    public final float n;
    public final float o;
    public final int p;
    public final o00 q;
    public final m63 r;
    public final vg3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        xga xgaVar = xga.l;
        pm8 pm8Var = xga.k;
        bm8 bm8Var = bm8.d;
        ync yncVar = ync.d;
        jzb jzbVar = nzb.a;
        vx6 vx6Var = vx6.M;
        H = new xm8(null, 0, xgaVar, pm8Var, pm8Var, 0, bm8Var, 0, false, yncVar, jzbVar, 0, vx6Var, 1.0f, 1.0f, o00.i, 0, m63.d, vg3.c, 0, false, false, 1, 0, 1, false, false, vx6Var, 5000L, 15000L, 3000L, r9c.b, o9c.J);
        String str = wjc.a;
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

    public xm8(f84 f84Var, int i, xga xgaVar, pm8 pm8Var, pm8 pm8Var2, int i2, bm8 bm8Var, int i3, boolean z, ync yncVar, nzb nzbVar, int i4, vx6 vx6Var, float f, float f2, o00 o00Var, int i5, m63 m63Var, vg3 vg3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, vx6 vx6Var2, long j, long j2, long j3, r9c r9cVar, o9c o9cVar) {
        this.a = f84Var;
        this.b = i;
        this.c = xgaVar;
        this.d = pm8Var;
        this.e = pm8Var2;
        this.f = i2;
        this.g = bm8Var;
        this.h = i3;
        this.i = z;
        this.l = yncVar;
        this.j = nzbVar;
        this.k = i4;
        this.m = vx6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = o00Var;
        this.r = m63Var;
        this.s = vg3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = vx6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = r9cVar;
        this.G = o9cVar;
    }

    public final xm8 a(r9c r9cVar) {
        boolean z;
        nzb nzbVar = this.j;
        boolean p = nzbVar.p();
        xga xgaVar = this.c;
        if (!p && xgaVar.a.b >= nzbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        q4f.p(z);
        return new xm8(this.a, this.b, xgaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nzbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, r9cVar, this.G);
    }

    public final xm8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nzb nzbVar = this.j;
        boolean p = nzbVar.p();
        xga xgaVar = this.c;
        if (p || xgaVar.a.b < nzbVar.o()) {
            z3 = true;
        }
        q4f.p(z3);
        return new xm8(this.a, this.b, xgaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nzbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final xm8 c(nzb nzbVar, xga xgaVar, int i) {
        boolean z;
        if (!nzbVar.p() && xgaVar.a.b >= nzbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        q4f.p(z);
        return new xm8(this.a, this.b, xgaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nzbVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final xm8 d(o9c o9cVar) {
        boolean z;
        nzb nzbVar = this.j;
        boolean p = nzbVar.p();
        xga xgaVar = this.c;
        if (!p && xgaVar.a.b >= nzbVar.o()) {
            z = false;
        } else {
            z = true;
        }
        q4f.p(z);
        return new xm8(this.a, this.b, xgaVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nzbVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, o9cVar);
    }

    public final xm8 e(mm8 mm8Var, boolean z, boolean z2) {
        vx6 vx6Var;
        float f;
        float f2;
        o00 o00Var;
        m63 m63Var;
        int i;
        boolean z3;
        vx6 vx6Var2;
        r9c r9cVar;
        int i2;
        boolean a = mm8Var.a(16);
        boolean a2 = mm8Var.a(17);
        xga xgaVar = this.c;
        xga a3 = xgaVar.a(a, a2);
        pm8 b = this.d.b(a, a2);
        pm8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        nzb nzbVar = this.j;
        if (!a2 && a && !nzbVar.p()) {
            int i3 = xgaVar.a.b;
            if (nzbVar.o() != 1) {
                mzb m = nzbVar.m(i3, new mzb(), 0L);
                os5 p = rs5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    kzb f3 = nzbVar.f(i4, new kzb(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                nzbVar = new lzb(rs5.u(m), p.f(), new int[]{0});
            }
        } else if (z || !a2) {
            nzbVar = nzb.a;
        }
        nzb nzbVar2 = nzbVar;
        if (!mm8Var.a(18)) {
            vx6Var = vx6.M;
        } else {
            vx6Var = this.m;
        }
        vx6 vx6Var3 = vx6Var;
        if (!mm8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!mm8Var.a(21)) {
            o00Var = o00.i;
        } else {
            o00Var = this.q;
        }
        o00 o00Var2 = o00Var;
        if (!mm8Var.a(28)) {
            m63Var = m63.d;
        } else {
            m63Var = this.r;
        }
        m63 m63Var2 = m63Var;
        if (!mm8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!mm8Var.a(18)) {
            vx6Var2 = vx6.M;
        } else {
            vx6Var2 = this.B;
        }
        vx6 vx6Var4 = vx6Var2;
        if (!z2 && mm8Var.a(30)) {
            r9cVar = this.F;
        } else {
            r9cVar = r9c.b;
        }
        r9c r9cVar2 = r9cVar;
        if (!nzbVar2.p() && a3.a.b >= nzbVar2.o()) {
            z4 = false;
        }
        q4f.p(z4);
        return new xm8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, nzbVar2, this.k, vx6Var3, f, f2, o00Var2, this.p, m63Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, vx6Var4, this.C, this.D, this.E, r9cVar2, this.G);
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
        kzb kzbVar;
        int i4;
        da[] daVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        f84 f84Var = this.a;
        if (f84Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(f84.w, f84Var.a);
            bundle4.putLong(f84.x, f84Var.b);
            bundle4.putString(f84.y, f84Var.getMessage());
            bundle4.putBundle(f84.G, f84Var.c);
            Throwable cause = f84Var.getCause();
            if (cause != null) {
                bundle4.putString(f84.E, cause.getClass().getName());
                bundle4.putString(f84.F, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        xga xgaVar = this.c;
        if (i < 3 || !xgaVar.equals(xga.l)) {
            bundle3.putBundle(b0, xgaVar.b(i));
        }
        pm8 pm8Var = this.d;
        if (i < 3 || !xga.k.a(pm8Var)) {
            bundle3.putBundle(d0, pm8Var.c(i));
        }
        pm8 pm8Var2 = this.e;
        if (i < 3 || !xga.k.a(pm8Var2)) {
            bundle3.putBundle(e0, pm8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        bm8 bm8Var = bm8.d;
        bm8 bm8Var2 = this.g;
        if (!bm8Var2.equals(bm8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(bm8.e, bm8Var2.a);
            bundle5.putFloat(bm8.f, bm8Var2.b);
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
        jzb jzbVar = nzb.a;
        nzb nzbVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!nzbVar.equals(jzbVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = nzbVar.o();
            mzb mzbVar = new mzb();
            int i8 = 0;
            while (i8 < o) {
                mzb m = nzbVar.m(i8, mzbVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!nx6.g.equals(m.b)) {
                    bundle6.putBundle(mzb.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(mzb.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(mzb.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(mzb.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(mzb.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(mzb.w, z6);
                }
                hx6 hx6Var = m.i;
                if (hx6Var != null) {
                    bundle6.putBundle(mzb.x, hx6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(mzb.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(mzb.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(mzb.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(mzb.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(mzb.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(mzb.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(mzb.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = nzbVar.h();
            kzb kzbVar2 = new kzb();
            int i11 = 0;
            while (i11 < h) {
                kzb f = nzbVar.f(i11, kzbVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(kzb.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(kzb.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(kzb.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(kzb.j, z8);
                }
                ea eaVar = ea.c;
                if (!eaVar.equals(eaVar)) {
                    String str = kzb.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    ca[] caVarArr = eaVar.b;
                    i3 = h;
                    int length = caVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        ca caVar = caVarArr[i14];
                        caVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        kzb kzbVar3 = kzbVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(ca.h, j11);
                        bundle9.putInt(ca.i, caVar.a);
                        bundle9.putInt(ca.o, -1);
                        bundle9.putParcelableArrayList(ca.j, new ArrayList<>(Arrays.asList(caVar.b)));
                        String str2 = ca.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        nx6[] nx6VarArr = caVar.c;
                        int i16 = i11;
                        int length2 = nx6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            nx6 nx6Var = nx6VarArr[i17];
                            int i18 = i17;
                            if (nx6Var == null) {
                                b = null;
                            } else {
                                b = nx6Var.b(i, true);
                            }
                            arrayList6.add(b);
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(ca.k, caVar.d);
                        bundle9.putLongArray(ca.l, caVar.e);
                        bundle9.putLong(ca.m, 0L);
                        bundle9.putBoolean(ca.n, false);
                        bundle9.putStringArrayList(ca.q, new ArrayList<>(Arrays.asList(caVar.f)));
                        String str3 = ca.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (da daVar : caVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(ca.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        kzbVar2 = kzbVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    kzbVar = kzbVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ea.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    kzbVar = kzbVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(kzb.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(kzb.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                kzbVar2 = kzbVar;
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
                iArr[0] = nzbVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = nzbVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(nzb.b, new e41(arrayList8));
            bundle12.putBinder(nzb.c, new e41(arrayList3));
            bundle12.putIntArray(nzb.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        ync yncVar = ync.d;
        ync yncVar2 = this.l;
        if (!yncVar2.equals(yncVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = yncVar2.a;
            if (i21 != 0) {
                bundle13.putInt(ync.e, i21);
            }
            int i22 = yncVar2.b;
            if (i22 != 0) {
                bundle13.putInt(ync.f, i22);
            }
            float f2 = yncVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(ync.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        vx6 vx6Var = vx6.M;
        vx6 vx6Var2 = this.m;
        if (!vx6Var2.equals(vx6Var)) {
            bundle.putBundle(N, vx6Var2.c(i));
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
        o00 o00Var = o00.i;
        o00 o00Var2 = this.q;
        if (!o00Var2.equals(o00Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = o00Var2.a;
            if (i24 != 0) {
                bundle14.putInt(o00.j, i24);
            }
            int i25 = o00Var2.b;
            if (i25 != 0) {
                bundle14.putInt(o00.k, i25);
            }
            int i26 = o00Var2.c;
            if (i26 != 1) {
                bundle14.putInt(o00.l, i26);
            }
            int i27 = o00Var2.d;
            if (i27 != 1) {
                bundle14.putInt(o00.m, i27);
            }
            int i28 = o00Var2.e;
            if (i28 != 0) {
                bundle14.putInt(o00.n, i28);
            }
            boolean z9 = o00Var2.f;
            if (z9) {
                bundle14.putBoolean(o00.o, z9);
            }
            boolean z10 = o00Var2.g;
            if (!z10) {
                bundle14.putBoolean(o00.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        m63 m63Var = m63.d;
        m63 m63Var2 = this.r;
        if (!m63Var2.equals(m63Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = m63.e;
            yf9 yf9Var = m63Var2.a;
            os5 p = rs5.p();
            for (int i29 = 0; i29 < yf9Var.d; i29++) {
                if (((l63) yf9Var.get(i29)).d == null) {
                    p.c((l63) yf9Var.get(i29));
                }
            }
            yf9 f5 = p.f();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(f5.d);
            ps5 listIterator = f5.listIterator(0);
            while (listIterator.hasNext()) {
                l63 l63Var = (l63) listIterator.next();
                Bundle a = l63Var.a();
                Bitmap bitmap = l63Var.d;
                if (bitmap != null) {
                    a.putParcelable(l63.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(m63.f, m63Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        vg3 vg3Var = vg3.c;
        vg3 vg3Var2 = this.s;
        if (!vg3Var2.equals(vg3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = vg3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(vg3.d, i30);
            }
            int i31 = vg3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(vg3.e, i31);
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
        vx6 vx6Var3 = vx6.M;
        vx6 vx6Var4 = this.B;
        if (!vx6Var4.equals(vx6Var3)) {
            bundle.putBundle(h0, vx6Var4.c(i));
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
        r9c r9cVar = r9c.b;
        r9c r9cVar2 = this.F;
        if (!r9cVar2.equals(r9cVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(r9c.c, d41.c(r9cVar2.a, new o41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        o9c o9cVar = o9c.J;
        o9c o9cVar2 = this.G;
        if (!o9cVar2.equals(o9cVar)) {
            bundle.putBundle(l0, o9cVar2.c());
        }
        return bundle;
    }
}
