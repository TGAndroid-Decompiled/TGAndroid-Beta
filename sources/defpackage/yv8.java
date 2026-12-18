package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class yv8 {
    public static final yv8 H;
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
    public final o57 B;
    public final long C;
    public final long D;
    public final long E;
    public final ykc F;
    public final wkc G;
    public final dc4 a;
    public final int b;
    public final ira c;
    public final qv8 d;
    public final qv8 e;
    public final int f;
    public final bv8 g;
    public final int h;
    public final boolean i;
    public final uac j;
    public final int k;
    public final b1d l;
    public final o57 m;
    public final float n;
    public final float o;
    public final int p;
    public final e10 q;
    public final l83 r;
    public final gk3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        ira iraVar = ira.l;
        qv8 qv8Var = ira.k;
        bv8 bv8Var = bv8.d;
        b1d b1dVar = b1d.d;
        qac qacVar = uac.a;
        o57 o57Var = o57.M;
        H = new yv8(null, 0, iraVar, qv8Var, qv8Var, 0, bv8Var, 0, false, b1dVar, qacVar, 0, o57Var, 1.0f, 1.0f, e10.i, 0, l83.d, gk3.c, 0, false, false, 1, 0, 1, false, false, o57Var, 5000L, 15000L, 3000L, ykc.b, wkc.J);
        String str = ovc.a;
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

    public yv8(dc4 dc4Var, int i, ira iraVar, qv8 qv8Var, qv8 qv8Var2, int i2, bv8 bv8Var, int i3, boolean z, b1d b1dVar, uac uacVar, int i4, o57 o57Var, float f, float f2, e10 e10Var, int i5, l83 l83Var, gk3 gk3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, o57 o57Var2, long j, long j2, long j3, ykc ykcVar, wkc wkcVar) {
        this.a = dc4Var;
        this.b = i;
        this.c = iraVar;
        this.d = qv8Var;
        this.e = qv8Var2;
        this.f = i2;
        this.g = bv8Var;
        this.h = i3;
        this.i = z;
        this.l = b1dVar;
        this.j = uacVar;
        this.k = i4;
        this.m = o57Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = e10Var;
        this.r = l83Var;
        this.s = gk3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = o57Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = ykcVar;
        this.G = wkcVar;
    }

    public final yv8 a(ykc ykcVar) {
        boolean z;
        uac uacVar = this.j;
        boolean p = uacVar.p();
        ira iraVar = this.c;
        if (!p && iraVar.a.b >= uacVar.o()) {
            z = false;
        } else {
            z = true;
        }
        nif.q(z);
        return new yv8(this.a, this.b, iraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uacVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, ykcVar, this.G);
    }

    public final yv8 b(int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = false;
        int i3 = this.A;
        if (i3 == 3 && z && i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        uac uacVar = this.j;
        boolean p = uacVar.p();
        ira iraVar = this.c;
        if (p || iraVar.a.b < uacVar.o()) {
            z3 = true;
        }
        nif.q(z3);
        return new yv8(this.a, this.b, iraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uacVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final yv8 c(uac uacVar, ira iraVar, int i) {
        boolean z;
        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
            z = false;
        } else {
            z = true;
        }
        nif.q(z);
        return new yv8(this.a, this.b, iraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uacVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final yv8 d(wkc wkcVar) {
        boolean z;
        uac uacVar = this.j;
        boolean p = uacVar.p();
        ira iraVar = this.c;
        if (!p && iraVar.a.b >= uacVar.o()) {
            z = false;
        } else {
            z = true;
        }
        nif.q(z);
        return new yv8(this.a, this.b, iraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, uacVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, wkcVar);
    }

    public final yv8 e(nv8 nv8Var, boolean z, boolean z2) {
        o57 o57Var;
        float f;
        float f2;
        e10 e10Var;
        l83 l83Var;
        int i;
        boolean z3;
        o57 o57Var2;
        ykc ykcVar;
        int i2;
        boolean a = nv8Var.a(16);
        boolean a2 = nv8Var.a(17);
        ira iraVar = this.c;
        ira a3 = iraVar.a(a, a2);
        qv8 b = this.d.b(a, a2);
        qv8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        uac uacVar = this.j;
        if (!a2 && a && !uacVar.p()) {
            int i3 = iraVar.a.b;
            if (uacVar.o() != 1) {
                tac m = uacVar.m(i3, new tac(), 0L);
                sz5 p = uz5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    rac f3 = uacVar.f(i4, new rac(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                uacVar = new sac(uz5.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            uacVar = uac.a;
        }
        uac uacVar2 = uacVar;
        if (!nv8Var.a(18)) {
            o57Var = o57.M;
        } else {
            o57Var = this.m;
        }
        o57 o57Var3 = o57Var;
        if (!nv8Var.a(22)) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            f = this.n;
            f2 = this.o;
        }
        if (!nv8Var.a(21)) {
            e10Var = e10.i;
        } else {
            e10Var = this.q;
        }
        e10 e10Var2 = e10Var;
        if (!nv8Var.a(28)) {
            l83Var = l83.d;
        } else {
            l83Var = this.r;
        }
        l83 l83Var2 = l83Var;
        if (!nv8Var.a(23)) {
            i = 0;
            z3 = false;
        } else {
            i = this.t;
            z3 = this.u;
        }
        if (!nv8Var.a(18)) {
            o57Var2 = o57.M;
        } else {
            o57Var2 = this.B;
        }
        o57 o57Var4 = o57Var2;
        if (!z2 && nv8Var.a(30)) {
            ykcVar = this.F;
        } else {
            ykcVar = ykc.b;
        }
        ykc ykcVar2 = ykcVar;
        if (!uacVar2.p() && a3.a.b >= uacVar2.o()) {
            z4 = false;
        }
        nif.q(z4);
        return new yv8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, uacVar2, this.k, o57Var3, f, f2, e10Var2, this.p, l83Var2, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, o57Var4, this.C, this.D, this.E, ykcVar2, this.G);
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
        rac racVar;
        int i4;
        ga[] gaVarArr;
        Bundle b;
        Bundle bundle3 = new Bundle();
        dc4 dc4Var = this.a;
        if (dc4Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(dc4.w, dc4Var.a);
            bundle4.putLong(dc4.x, dc4Var.b);
            bundle4.putString(dc4.y, dc4Var.getMessage());
            bundle4.putBundle(dc4.J, dc4Var.c);
            Throwable cause = dc4Var.getCause();
            if (cause != null) {
                bundle4.putString(dc4.H, cause.getClass().getName());
                bundle4.putString(dc4.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        ira iraVar = this.c;
        if (i < 3 || !iraVar.equals(ira.l)) {
            bundle3.putBundle(b0, iraVar.b(i));
        }
        qv8 qv8Var = this.d;
        if (i < 3 || !ira.k.a(qv8Var)) {
            bundle3.putBundle(d0, qv8Var.c(i));
        }
        qv8 qv8Var2 = this.e;
        if (i < 3 || !ira.k.a(qv8Var2)) {
            bundle3.putBundle(e0, qv8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        bv8 bv8Var = bv8.d;
        bv8 bv8Var2 = this.g;
        if (!bv8Var2.equals(bv8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(bv8.e, bv8Var2.a);
            bundle5.putFloat(bv8.f, bv8Var2.b);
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
        qac qacVar = uac.a;
        uac uacVar = this.j;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = true;
        if (!uacVar.equals(qacVar)) {
            ArrayList arrayList2 = new ArrayList();
            int o = uacVar.o();
            tac tacVar = new tac();
            int i8 = 0;
            while (i8 < o) {
                tac m = uacVar.m(i8, tacVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!g57.g.equals(m.b)) {
                    bundle6.putBundle(tac.r, m.b.b(i, z3));
                }
                long j5 = m.d;
                if (j5 != -9223372036854775807L) {
                    bundle6.putLong(tac.s, j5);
                }
                long j6 = m.e;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(tac.t, j6);
                }
                long j7 = m.f;
                if (j7 != -9223372036854775807L) {
                    bundle6.putLong(tac.u, j7);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(tac.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(tac.w, z6);
                }
                a57 a57Var = m.i;
                if (a57Var != null) {
                    bundle6.putBundle(tac.x, a57Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(tac.y, z7);
                }
                long j8 = m.k;
                if (j8 != 0) {
                    bundle6.putLong(tac.z, j8);
                }
                long j9 = m.l;
                if (j9 != -9223372036854775807L) {
                    bundle6.putLong(tac.A, j9);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(tac.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(tac.C, i10);
                }
                long j10 = m.o;
                if (j10 != 0) {
                    bundle6.putLong(tac.D, j10);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(tac.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = uacVar.h();
            rac racVar2 = new rac();
            int i11 = 0;
            while (i11 < h) {
                rac f = uacVar.f(i11, racVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(rac.g, i12);
                }
                long j11 = j4;
                long j12 = f.d;
                if (j12 != -9223372036854775807L) {
                    bundle7.putLong(rac.h, j12);
                }
                long j13 = f.e;
                if (j13 != j11) {
                    bundle7.putLong(rac.i, j13);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(rac.j, z8);
                }
                ha haVar = ha.c;
                if (!haVar.equals(haVar)) {
                    String str = rac.k;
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
                        rac racVar3 = racVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j11);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        g57[] g57VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = g57VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            g57 g57Var = g57VarArr[i17];
                            int i18 = i17;
                            if (g57Var == null) {
                                b = null;
                            } else {
                                b = g57Var.b(i, true);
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
                        racVar2 = racVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j11 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    racVar = racVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                } else {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    racVar = racVar2;
                    i4 = i11;
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(rac.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(rac.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                racVar2 = racVar;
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
                iArr[0] = uacVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = uacVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(uac.b, new f51(arrayList8));
            bundle12.putBinder(uac.c, new f51(arrayList3));
            bundle12.putIntArray(uac.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        } else {
            bundle = bundle3;
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        b1d b1dVar = b1d.d;
        b1d b1dVar2 = this.l;
        if (!b1dVar2.equals(b1dVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = b1dVar2.a;
            if (i21 != 0) {
                bundle13.putInt(b1d.e, i21);
            }
            int i22 = b1dVar2.b;
            if (i22 != 0) {
                bundle13.putInt(b1d.f, i22);
            }
            float f2 = b1dVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(b1d.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        o57 o57Var = o57.M;
        o57 o57Var2 = this.m;
        if (!o57Var2.equals(o57Var)) {
            bundle.putBundle(N, o57Var2.c(i));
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
        e10 e10Var = e10.i;
        e10 e10Var2 = this.q;
        if (!e10Var2.equals(e10Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = e10Var2.a;
            if (i24 != 0) {
                bundle14.putInt(e10.j, i24);
            }
            int i25 = e10Var2.b;
            if (i25 != 0) {
                bundle14.putInt(e10.k, i25);
            }
            int i26 = e10Var2.c;
            if (i26 != 1) {
                bundle14.putInt(e10.l, i26);
            }
            int i27 = e10Var2.d;
            if (i27 != 1) {
                bundle14.putInt(e10.m, i27);
            }
            int i28 = e10Var2.e;
            if (i28 != 0) {
                bundle14.putInt(e10.n, i28);
            }
            boolean z9 = e10Var2.f;
            if (z9) {
                bundle14.putBoolean(e10.o, z9);
            }
            boolean z10 = e10Var2.g;
            if (!z10) {
                bundle14.putBoolean(e10.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        l83 l83Var = l83.d;
        l83 l83Var2 = this.r;
        if (!l83Var2.equals(l83Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = l83.e;
            hp9 hp9Var = l83Var2.a;
            sz5 p = uz5.p();
            for (int i29 = 0; i29 < hp9Var.d; i29++) {
                if (((k83) hp9Var.get(i29)).d == null) {
                    p.c((k83) hp9Var.get(i29));
                }
            }
            hp9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            xu4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                k83 k83Var = (k83) listIterator.next();
                Bundle a = k83Var.a();
                Bitmap bitmap = k83Var.d;
                if (bitmap != null) {
                    a.putParcelable(k83.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(l83.f, l83Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        gk3 gk3Var = gk3.c;
        gk3 gk3Var2 = this.s;
        if (!gk3Var2.equals(gk3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = gk3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(gk3.d, i30);
            }
            int i31 = gk3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(gk3.e, i31);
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
        o57 o57Var3 = o57.M;
        o57 o57Var4 = this.B;
        if (!o57Var4.equals(o57Var3)) {
            bundle.putBundle(h0, o57Var4.c(i));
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
        ykc ykcVar = ykc.b;
        ykc ykcVar2 = this.F;
        if (!ykcVar2.equals(ykcVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(ykc.c, e51.c(ykcVar2.a, new p51((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        wkc wkcVar = wkc.J;
        wkc wkcVar2 = this.G;
        if (!wkcVar2.equals(wkcVar)) {
            bundle.putBundle(l0, wkcVar2.c());
        }
        return bundle;
    }
}
