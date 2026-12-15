package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
public final class y94 implements Handler.Callback, yz6, uoc {
    public static final long x0 = gmc.i0(10000);
    public final ArrayList E;
    public final pqb F;
    public final f94 G;
    public final c07 H;
    public final j67 I;
    public final ye3 J;
    public final short K;
    public final zo8 L;
    public final boolean M;
    public final zc3 N;
    public final rqb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public v7a S;
    public z3a T;
    public boolean U;
    public boolean V;
    public x94 W;
    public int X;
    public eo8 Y;
    public v94 Z;
    public final nj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final ccc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final rqb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public x94 m0;
    public final ovf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public a94 r0;
    public final z1c s;
    public long s0;
    public c94 t0;
    public long u0;
    public boolean v0;
    public final x1c w;
    public float w0;
    public final long x;
    public final bf3 y;

    public y94(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, ccc cccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, v7a v7aVar, ye3 ye3Var, long j, boolean z2, Looper looper, pqb pqbVar, f94 f94Var, zo8 zo8Var, final uoc uocVar, boolean z3) {
        c94 c94Var = c94.a;
        this.u0 = -9223372036854775807L;
        this.G = f94Var;
        this.d = hg3Var;
        this.e = cccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = v7aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = pqbVar;
        this.L = zo8Var;
        this.t0 = c94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = z3a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        w1c w1cVar = a2c.a;
        eo8 k = eo8.k(cccVar);
        this.Y = k;
        this.Z = new v94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new nj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = zo8Var;
            ei0Var.h = pqbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = zo8Var;
                ei0Var3.h = pqbVar;
                z4 = true;
            }
            this.a[i2] = new nj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, pqbVar);
        this.E = new ArrayList();
        this.s = new z1c();
        this.w = new x1c();
        a7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        rqb a = pqbVar.a(looper, null);
        this.O = a;
        this.H = new c07(zc3Var, a, new ex3(this, (byte) 15), ei0VarArr.length);
        this.I = new j67(this, zc3Var, a, zo8Var, gd3Var);
        ovf ovfVar = new ovf((byte) 2);
        this.n = ovfVar;
        Looper p = ovfVar.p();
        this.r = p;
        rqb a2 = pqbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new uoc() {
            @Override
            public final void b(long j2, long j3, fs4 fs4Var, MediaFormat mediaFormat) {
                uocVar.b(j2, j3, fs4Var, mediaFormat);
                y94.this.b(j2, j3, fs4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new r94(this)).b();
    }

    public static Pair S(a2c a2cVar, x94 x94Var, boolean z, int i, boolean z2, z1c z1cVar, x1c x1cVar) {
        a2c a2cVar2;
        int T;
        a2c a2cVar3 = x94Var.a;
        if (!a2cVar.p()) {
            if (a2cVar3.p()) {
                a2cVar2 = a2cVar;
            } else {
                a2cVar2 = a2cVar3;
            }
            try {
                Pair i2 = a2cVar2.i(z1cVar, x1cVar, x94Var.b, x94Var.c);
                if (!a2cVar.equals(a2cVar2)) {
                    if (a2cVar.b(i2.first) != -1) {
                        if (a2cVar2.g(i2.first, x1cVar).f && a2cVar2.m(x1cVar.c, z1cVar, 0L).m == a2cVar2.b(i2.first)) {
                            return a2cVar.i(z1cVar, x1cVar, a2cVar.g(i2.first, x1cVar).c, x94Var.c);
                        }
                    } else if (z && (T = T(z1cVar, x1cVar, i, z2, i2.first, a2cVar2, a2cVar)) != -1) {
                        return a2cVar.i(z1cVar, x1cVar, T, -9223372036854775807L);
                    } else {
                        return null;
                    }
                }
                return i2;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return null;
    }

    public static int T(z1c z1cVar, x1c x1cVar, int i, boolean z, Object obj, a2c a2cVar, a2c a2cVar2) {
        z1c z1cVar2 = z1cVar;
        a2c a2cVar3 = a2cVar;
        Object obj2 = a2cVar3.m(a2cVar3.g(obj, x1cVar).c, z1cVar, 0L).a;
        for (int i2 = 0; i2 < a2cVar2.o(); i2++) {
            if (a2cVar2.m(i2, z1cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = a2cVar3.b(obj);
        int h = a2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            a2c a2cVar4 = a2cVar3;
            int d = a2cVar4.d(b, x1cVar, z1cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = a2cVar2.b(a2cVar4.l(d));
            i4++;
            a2cVar3 = a2cVar4;
            b = d;
            z1cVar2 = z1cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return a2cVar2.f(i3, x1cVar, false).c;
    }

    public static boolean y(a07 a07Var) {
        u1a[] u1aVarArr;
        long g;
        if (a07Var != null) {
            try {
                zr6 zr6Var = a07Var.a;
                if (!a07Var.e) {
                    zr6Var.k();
                } else {
                    for (u1a u1aVar : a07Var.c) {
                        if (u1aVar != null) {
                            u1aVar.b();
                        }
                    }
                }
                if (!a07Var.e) {
                    g = 0;
                } else {
                    g = zr6Var.g();
                }
                if (g != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, w57 w57Var) {
        c07 c07Var = this.H;
        a07 a07Var = c07Var.k[i];
        if (a07Var != null && a07Var.g.a.equals(w57Var)) {
            return this.a[i].h(c07Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        aa4[] aa4VarArr;
        if (z && i != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.U;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            if (z3) {
                i2 = 4;
            } else {
                i2 = 0;
            }
        }
        eo8 eo8Var = this.Y;
        if (eo8Var.l != z2 || eo8Var.n != i2 || eo8Var.m != i3) {
            this.Y = eo8Var.e(i3, i2, z2);
            D0(false, false);
            c07 c07Var = this.H;
            for (a07 a07Var = c07Var.i; a07Var != null; a07Var = a07Var.m) {
                for (aa4 aa4Var : (aa4[]) a07Var.o.d) {
                    if (aa4Var != null) {
                        aa4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                eo8 eo8Var2 = this.Y;
                if (eo8Var2.p) {
                    this.Y = eo8Var2.i(false);
                }
                c07Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            rqb rqbVar = this.h;
            if (i4 == 3) {
                bf3 bf3Var = this.y;
                bf3Var.b = true;
                ((gh2) bf3Var.c).c();
                u0();
                rqbVar.h(2);
            } else if (i4 == 2) {
                rqbVar.h(2);
            }
        }
    }

    public final boolean B() {
        a07 a07Var = this.H.i;
        long j = a07Var.g.e;
        if (a07Var.e) {
            if (j == -9223372036854775807L || this.Y.s < j || !s0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B0() {
        long j;
        long j2;
        long max;
        long j3;
        float f;
        long j4;
        a07 a07Var = this.H.i;
        if (a07Var != null) {
            if (a07Var.e) {
                j = a07Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!a07Var.g()) {
                    this.H.s(a07Var);
                    g();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    eo8 eo8Var = this.Y;
                    this.Y = x(eo8Var.b, j, eo8Var.c, j, true, 5);
                }
            } else {
                bf3 bf3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) bf3Var.c;
                ei0 ei0Var = (ei0) bf3Var.e;
                if (ei0Var != null && !ei0Var.n() && ((!z || ((ei0) bf3Var.e).n == 2) && (((ei0) bf3Var.e).o() || (!z && !((ei0) bf3Var.e).m())))) {
                    xs6 xs6Var = (xs6) bf3Var.f;
                    xs6Var.getClass();
                    long f2 = xs6Var.f();
                    if (bf3Var.a) {
                        if (f2 < gh2Var.f()) {
                            if (gh2Var.c) {
                                gh2Var.a(gh2Var.f());
                                gh2Var.c = false;
                            }
                        } else {
                            bf3Var.a = false;
                            if (bf3Var.b) {
                                gh2Var.c();
                            }
                        }
                    }
                    gh2Var.a(f2);
                    fo8 e = xs6Var.e();
                    if (!e.equals((fo8) gh2Var.e)) {
                        gh2Var.b(e);
                        ((y94) bf3Var.d).h.c(16, e).b();
                    }
                } else {
                    bf3Var.a = true;
                    if (bf3Var.b) {
                        gh2Var.c();
                    }
                }
                long f3 = bf3Var.f();
                this.n0 = f3;
                long j5 = f3 - a07Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    eo8 eo8Var2 = this.Y;
                    eo8Var2.a.b(eo8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        gfc.e();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        gfc.e();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    eo8 eo8Var3 = this.Y;
                    this.Y = x(eo8Var3.b, j5, eo8Var3.c, j5, z2, 6);
                } else {
                    eo8 eo8Var4 = this.Y;
                    eo8Var4.s = j5;
                    eo8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            eo8 eo8Var5 = this.Y;
            eo8Var5.r = o(eo8Var5.q);
            eo8 eo8Var6 = this.Y;
            if (eo8Var6.l && eo8Var6.e == 3 && t0(eo8Var6.a, eo8Var6.b)) {
                eo8 eo8Var7 = this.Y;
                float f4 = 1.0f;
                if (eo8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(eo8Var7.a, eo8Var7.b.a, eo8Var7.s);
                    long j7 = this.Y.r;
                    if (ye3Var.c != -9223372036854775807L) {
                        long j8 = l - j7;
                        if (ye3Var.m == -9223372036854775807L) {
                            ye3Var.m = j8;
                            ye3Var.n = 0L;
                        } else {
                            ye3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            ye3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) ye3Var.n) * 0.999f);
                        }
                        if (ye3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - ye3Var.l < 1000) {
                                f4 = ye3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        ye3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (ye3Var.n * 3) + ye3Var.m;
                        if (ye3Var.h > j9) {
                            float T = (float) gmc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, ye3Var.e, ye3Var.h - (((ye3Var.k - 1.0f) * T) + ((ye3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j4) {
                                    j4 = j10;
                                }
                            }
                            ye3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = gmc.j(l - (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f), ye3Var.h, j9);
                            ye3Var.h = j4;
                            long j11 = ye3Var.g;
                            if (j11 != -9223372036854775807L && j4 > j11) {
                                ye3Var.h = j11;
                                j4 = j11;
                            }
                        }
                        long j12 = l - j4;
                        if (Math.abs(j12) < ye3Var.a) {
                            ye3Var.k = 1.0f;
                        } else {
                            f4 = gmc.h((f * ((float) j12)) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        fo8 fo8Var = new fo8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(fo8Var);
                        w(this.Y.o, this.y.e().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long g;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            a07 a07Var = this.H.l;
            if (!a07Var.e) {
                g = 0;
            } else {
                g = a07Var.a.g();
            }
            long o = o(g);
            a07 a07Var2 = this.H.i;
            if (t0(this.Y.a, a07Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            zo8 zo8Var = this.L;
            a2c a2cVar = this.Y.a;
            w57 w57Var = a07Var.g.a;
            float f = this.y.e().a;
            boolean z4 = this.Y.l;
            vg6 vg6Var = new vg6(zo8Var, a2cVar, w57Var, o, f, this.d0, j);
            c = this.f.c(vg6Var);
            a07 a07Var3 = this.H.i;
            if (!c && a07Var3.e && o < 500000 && this.x > 0) {
                a07Var3.a.n(this.Y.s);
                c = this.f.c(vg6Var);
            }
        }
        this.f0 = c;
        if (c) {
            a07 a07Var4 = this.H.l;
            a07Var4.getClass();
            mh6 mh6Var = new mh6();
            mh6Var.a = this.n0 - a07Var4.p;
            float f2 = this.y.e().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            a7f.f(z);
            mh6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            a7f.f(z2);
            mh6Var.c = j2;
            nh6 nh6Var = new nh6(mh6Var);
            if (a07Var4.m == null) {
                z3 = true;
            }
            a7f.p(z3);
            a07Var4.a.u(nh6Var);
        }
        x0();
    }

    public final void C0(a2c a2cVar, w57 w57Var, a2c a2cVar2, w57 w57Var2, long j, boolean z) {
        Object obj;
        fo8 fo8Var;
        boolean t0 = t0(a2cVar, w57Var);
        Object obj2 = w57Var.a;
        if (!t0) {
            if (w57Var.c()) {
                fo8Var = fo8.d;
            } else {
                fo8Var = this.Y.o;
            }
            bf3 bf3Var = this.y;
            if (!bf3Var.e().equals(fo8Var)) {
                this.h.g(16);
                bf3Var.b(fo8Var);
                w(this.Y.o, fo8Var.a, false, false);
                return;
            }
            return;
        }
        x1c x1cVar = this.w;
        int i = a2cVar.g(obj2, x1cVar).c;
        z1c z1cVar = this.s;
        a2cVar.n(i, z1cVar);
        bz6 bz6Var = z1cVar.i;
        String str = gmc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = gmc.T(bz6Var.a);
        ye3Var.f = gmc.T(bz6Var.b);
        ye3Var.g = gmc.T(bz6Var.c);
        float f = bz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = bz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(a2cVar, obj2, j);
            ye3Var.a();
            return;
        }
        Object obj3 = z1cVar.a;
        if (!a2cVar2.p()) {
            obj = a2cVar2.m(a2cVar2.g(w57Var2.a, x1cVar).c, z1cVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        ye3Var.d = -9223372036854775807L;
        ye3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        c07 c07Var = this.H;
        c07Var.p();
        a07 a07Var = c07Var.m;
        if (a07Var != null) {
            zr6 zr6Var = a07Var.a;
            if ((!a07Var.d || a07Var.e) && !zr6Var.d()) {
                a2c a2cVar = this.Y.a;
                if (a07Var.e) {
                    zr6Var.v();
                }
                for (ze3 ze3Var : this.f.o.values()) {
                    if (ze3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!a07Var.d) {
                    long j = a07Var.g.b;
                    a07Var.d = true;
                    zr6Var.q(this, j);
                    return;
                }
                mh6 mh6Var = new mh6();
                mh6Var.a = this.n0 - a07Var.p;
                float f = this.y.e().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                a7f.f(z);
                mh6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                a7f.f(z2);
                mh6Var.c = j2;
                nh6 nh6Var = new nh6(mh6Var);
                if (a07Var.m != null) {
                    z3 = false;
                }
                a7f.p(z3);
                zr6Var.u(nh6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.d0 = z;
        if (z && !z2) {
            this.F.getClass();
            j = SystemClock.elapsedRealtime();
        } else {
            j = -9223372036854775807L;
        }
        this.e0 = j;
    }

    public final void E(int i) {
        boolean z;
        boolean z2;
        v94 v94Var = this.Z;
        eo8 eo8Var = this.Y;
        boolean z3 = v94Var.a;
        if (v94Var.b != eo8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        v94Var.a = z4;
        v94Var.b = eo8Var;
        if (z4) {
            if (!eo8Var.a.p()) {
                eo8 eo8Var2 = this.Y;
                if (eo8Var2.a.b(eo8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                eo8 eo8Var3 = this.Y;
                a7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", eo8Var3.b.a, eo8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            v94 v94Var2 = this.Z;
            o94 o94Var = this.G.b;
            o94Var.j.e(new x24(o94Var, v94Var2, (byte) 7));
            this.Z = new v94(this.Y);
        }
    }

    public final void F(int i) {
        nj9 nj9Var = this.a[i];
        try {
            a07 a07Var = this.H.i;
            a07Var.getClass();
            ei0 d = nj9Var.d(a07Var);
            d.getClass();
            u1a u1aVar = d.r;
            u1aVar.getClass();
            u1aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = nj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            ccc cccVar = this.H.i.o;
            zpd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(fs4.c(((aa4[]) cccVar.d)[i].n())), e);
            ccc cccVar2 = new ccc((mj9[]) ((mj9[]) cccVar.c).clone(), (aa4[]) ((aa4[]) cccVar.d).clone(), (ecc) cccVar.e, (oy4) cccVar.f);
            ((mj9[]) cccVar2.c)[i] = null;
            ((aa4[]) cccVar2.d)[i] = null;
            h(i);
            a07 a07Var2 = this.H.i;
            a07Var2.a(cccVar2, this.Y.s, false, new boolean[a07Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new p94(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(u94 u94Var) {
        boolean z;
        a2c b;
        this.Z.a(1);
        int i = u94Var.a;
        int i2 = u94Var.b;
        int i3 = u94Var.c;
        wta wtaVar = u94Var.d;
        j67 j67Var = this.I;
        ArrayList arrayList = j67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        j67Var.k = wtaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((i67) arrayList.get(min)).d;
            gmc.S(i, i2, i3, arrayList);
            while (min <= max) {
                i67 i67Var = (i67) arrayList.get(min);
                i67Var.d = i4;
                i4 += i67Var.a.o.e.o();
                min++;
            }
            b = j67Var.b();
        } else {
            b = j67Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        long id = Thread.currentThread().getId();
        long j = af3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        a7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        af3Var.p = id;
        zo8 zo8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(zo8Var);
        if (ze3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(zo8Var, obj);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var2 = (ze3) concurrentHashMap.get(zo8Var);
        ze3Var2.getClass();
        Integer num = (Integer) af3Var.n.get(zo8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        ze3Var2.c = i;
        ze3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        eo8 eo8Var = this.Y;
        boolean z2 = eo8Var.l;
        A0(this.Q.c(eo8Var.e, z2), eo8Var.n, eo8Var.m, z2);
        j67 j67Var = this.I;
        ArrayList arrayList = j67Var.c;
        a7f.p(!j67Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i67 i67Var = (i67) arrayList.get(i3);
            j67Var.e(i67Var);
            j67Var.h.add(i67Var);
        }
        j67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        zxa zxaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            zo8 zo8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(zo8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(zo8Var);
                    af3Var.d();
                }
            }
            if (af3Var.o.isEmpty()) {
                af3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            hg3 hg3Var = this.d;
            if (hg3Var.h != null) {
                a7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (zxaVar = hg3Var.i) != null) {
                zxaVar.e();
                hg3Var.i = null;
            }
            hg3Var.a = null;
            hg3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            eu2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            nj9 nj9Var = this.a[i];
            ei0 ei0Var2 = nj9Var.a;
            boolean z2 = true;
            if (ei0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            a7f.p(z);
            ei0Var2.t();
            nj9Var.e = false;
            ei0 ei0Var3 = nj9Var.c;
            if (ei0Var3 != null) {
                if (ei0Var3.n != 0) {
                    z2 = false;
                }
                a7f.p(z2);
                ei0Var3.t();
                nj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, wta wtaVar) {
        boolean z = true;
        this.Z.a(1);
        j67 j67Var = this.I;
        j67Var.getClass();
        if (i < 0 || i > i2 || i2 > j67Var.c.size()) {
            z = false;
        }
        a7f.f(z);
        j67Var.k = wtaVar;
        j67Var.f(i, i2);
        u(j67Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        a07 a07Var = this.H.i;
        if (a07Var != null && a07Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        c07 c07Var;
        long j2;
        nj9[] nj9VarArr;
        aa4[] aa4VarArr;
        a07 a07Var = this.H.i;
        if (a07Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = a07Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((gh2) this.y.c).a(j3);
        for (nj9 nj9Var : this.a) {
            long j4 = this.n0;
            ei0 d = nj9Var.d(a07Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (a07 a07Var2 = c07Var.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            for (aa4 aa4Var : (aa4[]) a07Var2.o.d) {
                if (aa4Var != null) {
                    aa4Var.s();
                }
            }
        }
    }

    public final void R(a2c a2cVar, a2c a2cVar2) {
        if (a2cVar.p() && a2cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zu2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        nj9[] nj9VarArr;
        a07 a07Var;
        long j2;
        boolean z = this.M;
        long j3 = 1000;
        long j4 = x0;
        if (!z) {
            if (this.U) {
                this.T.getClass();
            } else {
                if (this.Y.e != 3 || s0()) {
                    j3 = j4;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + j3);
            }
        }
        if (this.Y.e != 3) {
            j3 = j4;
        }
        for (nj9 nj9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            ei0 ei0Var = nj9Var.c;
            ei0 ei0Var2 = nj9Var.a;
            if (nj9.k(ei0Var2)) {
                j2 = ei0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ei0Var != null && ei0Var.n != 0) {
                j2 = Math.min(j2, ei0Var.j(j5, j6));
            }
            j3 = Math.min(j3, gmc.i0(j2));
        }
        if (this.Y.m()) {
            a07 a07Var2 = this.H.i;
            if (a07Var2 != null) {
                a07Var = a07Var2.m;
            } else {
                a07Var = null;
            }
            if (a07Var != null) {
                if ((((float) gmc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) a07Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        w57 w57Var = this.H.i.g.a;
        long X = X(w57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            eo8 eo8Var = this.Y;
            this.Y = x(w57Var, X, eo8Var.c, eo8Var.d, z, 5);
        }
    }

    public final void W(defpackage.x94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.W(x94):void");
    }

    public final long X(w57 w57Var, long j, boolean z, boolean z2) {
        c07 c07Var;
        nj9[] nj9VarArr;
        boolean z3;
        nj9[] nj9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        a07 a07Var = this.H.i;
        a07 a07Var2 = a07Var;
        while (a07Var2 != null && !w57Var.equals(a07Var2.g.a)) {
            a07Var2 = a07Var2.m;
        }
        if (z || a07Var != a07Var2 || (a07Var2 != null && a07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (a07Var2 != null) {
                while (true) {
                    c07Var = this.H;
                    if (c07Var.i == a07Var2) {
                        break;
                    }
                    c07Var.a();
                }
                c07Var.s(a07Var2);
                a07Var2.p = 1000000000000L;
                a7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(a07Var2);
            }
        }
        g();
        if (this.U) {
            for (nj9 nj9Var : this.a) {
                if (nj9Var.j() && ((b = nj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        c07 c07Var2 = this.H;
        if (a07Var2 != null) {
            c07Var2.s(a07Var2);
            if (!a07Var2.e) {
                a07Var2.g = a07Var2.g.b(j, -9223372036854775807L);
            } else if (a07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && a07Var2.g.a.equals(this.Y.b)) {
                        long j2 = a07Var2.p + j;
                        boolean z5 = true;
                        for (nj9 nj9Var2 : this.a) {
                            if (nj9Var2.j()) {
                                ei0 d = nj9Var2.d(a07Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            zr6 zr6Var = a07Var2.a;
                            long j3 = this.Y.s;
                            v7a v7aVar = v7a.e;
                            if (zr6Var.h(j3, v7aVar) == a07Var2.a.h(j, v7aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = a07Var2.a.m(j);
                a07Var2.a.n(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            c07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(dp8 dp8Var) {
        dp8Var.getClass();
        rqb rqbVar = this.h;
        if (dp8Var.e == this.r) {
            synchronized (dp8Var) {
            }
            try {
                dp8Var.a.d(dp8Var.c, dp8Var.d);
                dp8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                rqbVar.h(2);
                return;
            } catch (Throwable th) {
                dp8Var.a(true);
                throw th;
            }
        }
        rqbVar.c(15, dp8Var).b();
    }

    public final void Z(dp8 dp8Var) {
        Looper looper = dp8Var.e;
        if (!looper.getThread().isAlive()) {
            zpd.f("TAG", "Trying to send message on a dead thread.");
            dp8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new ty3(this, dp8Var));
    }

    @Override
    public final void a(zz6 zz6Var) {
        this.h.c(8, zz6Var).b();
    }

    public final void a0(a07 a07Var) {
        for (int i = 0; i < this.a.length; i++) {
            a07Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, fs4 fs4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.y00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.b0(y00, boolean):void");
    }

    @Override
    public final void c(fha fhaVar) {
        this.h.c(9, (zz6) fhaVar).b();
    }

    public final void c0(int i) {
        nj9[] nj9VarArr;
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(t94 t94Var, int i) {
        this.Z.a(1);
        j67 j67Var = this.I;
        if (i == -1) {
            i = j67Var.c.size();
        }
        u(j67Var.a(i, t94Var.a, t94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (nj9 nj9Var : this.a) {
                    nj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        nj9[] nj9VarArr;
        z3a z3aVar;
        for (nj9 nj9Var : this.a) {
            if (this.U) {
                z3aVar = this.T;
            } else {
                z3aVar = null;
            }
            nj9Var.a.d(18, z3aVar);
            ei0 ei0Var = nj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, z3aVar);
            }
        }
    }

    public final void e0(r94 r94Var) {
        nj9[] nj9VarArr;
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, r94Var);
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, r94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (nj9 nj9Var : this.a) {
                if (nj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(t94 t94Var) {
        this.Z.a(1);
        int i = t94Var.c;
        wta wtaVar = t94Var.b;
        ArrayList arrayList = t94Var.a;
        if (i != -1) {
            this.m0 = new x94(new ip8(arrayList, wtaVar), t94Var.c, t94Var.d);
        }
        j67 j67Var = this.I;
        ArrayList arrayList2 = j67Var.c;
        j67Var.f(0, arrayList2.size());
        u(j67Var.a(arrayList2.size(), arrayList, wtaVar), false);
    }

    public final void g() {
        nj9[] nj9VarArr;
        boolean z;
        ei0 ei0Var;
        if (this.P && f()) {
            for (nj9 nj9Var : this.a) {
                int c = nj9Var.c();
                bf3 bf3Var = this.y;
                if (nj9Var.g()) {
                    byte b = nj9Var.d;
                    byte b2 = 1;
                    if (b != 5 && b != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = nj9Var.a;
                        } catch (RuntimeException e) {
                            zpd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = nj9Var.c;
                        ei0Var.getClass();
                    }
                    nj9Var.a(ei0Var, bf3Var);
                    try {
                        nj9Var.l(z);
                    } catch (RuntimeException e2) {
                        zpd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    nj9Var.d = b2;
                }
                this.l0 -= c - nj9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h(int i) {
        nj9[] nj9VarArr = this.a;
        int c = nj9VarArr[i].c();
        nj9 nj9Var = nj9VarArr[i];
        ei0 ei0Var = nj9Var.a;
        bf3 bf3Var = this.y;
        nj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = nj9Var.c;
        if (ei0Var2 != null) {
            byte b = nj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            nj9Var.a(ei0Var2, bf3Var);
            nj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = nj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        nj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(fo8 fo8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(fo8Var);
        fo8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        rqb rqbVar;
        int i2;
        a07 a07Var;
        w57 w57Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    if (message.arg1 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = message.arg2;
                    this.Z.a(1);
                    A0(this.Q.c(this.Y.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    W((x94) message.obj);
                    break;
                case 4:
                    h0((fo8) message.obj);
                    break;
                case 5:
                    this.S = (v7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((zz6) message.obj);
                    break;
                case 9:
                    r((zz6) message.obj);
                    break;
                case 10:
                    this.d.i((bcc) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    if (message.arg1 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m0(z2);
                    break;
                case 13:
                    if (message.arg1 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    d0(z3, (eu2) message.obj);
                    break;
                case 14:
                    Y((dp8) message.obj);
                    break;
                case 15:
                    Z((dp8) message.obj);
                    break;
                case 16:
                    fo8 fo8Var = (fo8) message.obj;
                    w(fo8Var, fo8Var.a, true, false);
                    break;
                case 17:
                    f0((t94) message.obj);
                    break;
                case 18:
                    d((t94) message.obj, message.arg1);
                    break;
                case 19:
                    I((u94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (wta) message.obj);
                    break;
                case 21:
                    n0((wta) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    if (message.arg1 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    g0(z4);
                    break;
                case 24:
                    if (message.arg1 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.R = z5;
                    break;
                case 25:
                    N();
                    V(true);
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((c94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (eu2) pair.second);
                    break;
                case 31:
                    y00 y00Var = (y00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(y00Var, z6);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    p(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((uoc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    x94 x94Var = this.W;
                    if (x94Var != null) {
                        W(x94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((z3a) message.obj);
                    break;
                case 39:
                    e0((r94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (a94 e) {
            e = e;
            byte b = e.d;
            c07 c07Var = this.H;
            if (b == 1 && e.r == null) {
                nj9 nj9Var = this.a[e.f];
                a07 a07Var2 = c07Var.i;
                while (true) {
                    if (a07Var2 != null) {
                        if (nj9Var.i(a07Var2)) {
                            break;
                        }
                        a07Var2 = a07Var2.m;
                    } else {
                        a07Var2 = c07Var.d();
                        break;
                    }
                }
                if (a07Var2 != null) {
                    e = e.a(a07Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            rqb rqbVar2 = this.h;
            if (b2 == 1 && (w57Var = e.r) != null && A(i5, w57Var)) {
                this.v0 = true;
                g();
                a07 k = c07Var.k(i5);
                a07 a07Var3 = c07Var.i;
                if (a07Var3 != k) {
                    while (a07Var3 != null) {
                        a07 a07Var4 = a07Var3.m;
                        if (a07Var4 == k) {
                            break;
                        }
                        a07Var3 = a07Var4;
                    }
                }
                c07Var.s(a07Var3);
                if (this.Y.e != 4) {
                    C();
                    rqbVar2.h(2);
                }
            } else {
                a94 a94Var = this.r0;
                if (a94Var != null) {
                    a94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && c07Var.i != c07Var.f()) {
                    a07 a07Var5 = c07Var.i;
                    while (true) {
                        if (a07Var5 != null) {
                            if (a07Var5.g.a.equals(e.r)) {
                                break;
                            }
                            a07Var5 = a07Var5.m;
                        } else {
                            a07Var5 = c07Var.d();
                            break;
                        }
                    }
                    while (true) {
                        a07Var = c07Var.i;
                        if (a07Var == a07Var5) {
                            break;
                        }
                        c07Var.a();
                    }
                    a7f.k(a07Var);
                    E(message.what);
                    b07 b07Var = a07Var.g;
                    w57 w57Var2 = b07Var.a;
                    long j = b07Var.b;
                    rqbVar = rqbVar2;
                    this.Y = x(w57Var2, j, b07Var.d, j, true, 0);
                } else {
                    rqbVar = rqbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    zpd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    qqb c = rqbVar.c(25, e);
                    Handler handler = rqbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    zpd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (fa3 e2) {
            s(e2, e2.a);
        } catch (fu3 e3) {
            s(e3, e3.a);
        } catch (RuntimeException e4) {
            a94 a94Var2 = new a94(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1004);
            zpd.d("ExoPlayerImplInternal", "Playback error", a94Var2);
            v0(true, false);
            this.Y = this.Y.f(a94Var2);
        } catch (s68 e5) {
            boolean z7 = e5.a;
            byte b3 = e5.b;
            if (b3 == 1) {
                if (z7) {
                    i = 3001;
                } else {
                    i = 3003;
                }
            } else {
                if (b3 == 4) {
                    if (z7) {
                        i = 3002;
                    } else {
                        i = 3004;
                    }
                }
                s(e5, i3);
            }
            i3 = i;
            s(e5, i3);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.i():void");
    }

    public final void i0(c94 c94Var) {
        this.t0 = c94Var;
        a2c a2cVar = this.Y.a;
        c07 c07Var = this.H;
        c07Var.getClass();
        c94Var.getClass();
        if (!c07Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < c07Var.q.size(); i++) {
                ((a07) c07Var.q.get(i)).i();
            }
            c07Var.q = arrayList;
            c07Var.m = null;
            c07Var.p();
        }
    }

    public final void j(a07 a07Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        nj9 nj9Var = this.a[i];
        boolean j2 = nj9Var.j();
        ei0 ei0Var = nj9Var.a;
        if (!j2) {
            if (a07Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            ccc cccVar = a07Var.o;
            mj9 mj9Var = ((mj9[]) cccVar.c)[i];
            aa4 aa4Var = ((aa4[]) cccVar.d)[i];
            if (s0() && this.Y.e == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.l0++;
            u1a u1aVar = a07Var.c[i];
            long j3 = a07Var.p;
            w57 w57Var = a07Var.g.a;
            ei0 ei0Var2 = nj9Var.c;
            if (aa4Var != null) {
                i2 = aa4Var.length();
            } else {
                i2 = 0;
            }
            fs4[] fs4VarArr = new fs4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                aa4Var.getClass();
                fs4VarArr[i3] = aa4Var.i(i3);
            }
            byte b = nj9Var.d;
            bf3 bf3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                nj9Var.f = true;
                ei0Var2.getClass();
                if (ei0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a7f.p(z6);
                ei0Var2.d = mj9Var;
                ei0Var2.H = w57Var;
                ei0Var2.n = (byte) 1;
                ei0Var2.r(z4, z2);
                ei0Var2.C(fs4VarArr, u1aVar, j, j3, w57Var);
                ei0Var2.D(j, z4, true);
                bf3Var.i(ei0Var2);
            } else {
                nj9Var.e = true;
                if (ei0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                a7f.p(z5);
                ei0Var.d = mj9Var;
                ei0Var.H = w57Var;
                ei0Var.n = (byte) 1;
                ei0Var.r(z4, z2);
                ei0Var.C(fs4VarArr, u1aVar, j, j3, w57Var);
                ei0Var.D(j, z4, true);
                bf3Var.i(ei0Var);
            }
            s94 s94Var = new s94(this);
            ei0 d = nj9Var.d(a07Var);
            d.getClass();
            d.d(11, s94Var);
            if (z3 && z2) {
                nj9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        a2c a2cVar = this.Y.a;
        c07 c07Var = this.H;
        c07Var.g = i;
        int w = c07Var.w(a2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        nj9[] nj9VarArr;
        y94 y94Var;
        long j2;
        a7f.p(!z());
        a07 d = this.H.d();
        ccc cccVar = d.o;
        int i = 0;
        while (true) {
            nj9VarArr = this.a;
            if (i >= nj9VarArr.length) {
                break;
            }
            if (!cccVar.q(i)) {
                nj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < nj9VarArr.length) {
            if (cccVar.q(i2) && !nj9VarArr[i2].i(d)) {
                y94Var = this;
                j2 = j;
                y94Var.j(d, i2, zArr[i2], j2);
            } else {
                y94Var = this;
                j2 = j;
            }
            i2++;
            this = y94Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            x94 x94Var = this.W;
            rqb rqbVar = this.h;
            if (x94Var != null && this.V && !rqbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33(this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            rqbVar.g(37);
            x94 x94Var2 = this.W;
            if (x94Var2 != null) {
                W(x94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        e();
    }

    public final long l(a2c a2cVar, Object obj, long j) {
        x1c x1cVar = this.w;
        int i = a2cVar.g(obj, x1cVar).c;
        z1c z1cVar = this.s;
        a2cVar.n(i, z1cVar);
        if (z1cVar.e == -9223372036854775807L || !z1cVar.a() || !z1cVar.h) {
            return -9223372036854775807L;
        }
        return gmc.T(gmc.E(z1cVar.f) - z1cVar.e) - (j + x1cVar.e);
    }

    public final void l0(z3a z3aVar) {
        this.T = z3aVar;
        e();
    }

    public final Pair m(a2c a2cVar) {
        long j = 0;
        if (a2cVar.p()) {
            return Pair.create(eo8.u, 0L);
        }
        int a = a2cVar.a(this.h0);
        Pair i = a2cVar.i(this.s, this.w, a, -9223372036854775807L);
        w57 u = this.H.u(this.Y, a2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            x1c x1cVar = this.w;
            a2cVar.g(obj, x1cVar);
            if (u.c == x1cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        a2c a2cVar = this.Y.a;
        c07 c07Var = this.H;
        c07Var.h = z;
        int w = c07Var.w(a2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(a07 a07Var, int i) {
        if (a07Var == null) {
            return 0L;
        }
        if (a07Var.e) {
            nj9[] nj9VarArr = this.a;
            if (nj9VarArr[i].i(a07Var)) {
                ei0 d = nj9VarArr[i].d(a07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return a07Var.p;
    }

    public final void n0(wta wtaVar) {
        this.Z.a(1);
        j67 j67Var = this.I;
        int size = j67Var.c.size();
        if (wtaVar.c() != size) {
            wtaVar = wtaVar.a().b(0, size);
        }
        j67Var.k = wtaVar;
        u(j67Var.b(), false);
    }

    public final long o(long j) {
        a07 a07Var = this.H.l;
        if (a07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - a07Var.p));
    }

    public final void o0(int i) {
        eo8 eo8Var = this.Y;
        if (eo8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && eo8Var.p) {
                eo8Var = eo8Var.i(false);
                this.Y = eo8Var;
            }
            this.Y = eo8Var.h(i);
        }
    }

    public final void p(int i) {
        eo8 eo8Var = this.Y;
        A0(i, eo8Var.n, eo8Var.m, eo8Var.l);
    }

    public final void p0(uoc uocVar) {
        nj9[] nj9VarArr;
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, uocVar);
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, uocVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        nj9[] nj9VarArr;
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            if (ei0Var.b == 2) {
                byte b = nj9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ei0Var.d(1, obj);
                } else {
                    ei0 ei0Var2 = nj9Var.c;
                    ei0Var2.getClass();
                    ei0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void r(zz6 zz6Var) {
        c07 c07Var = this.H;
        a07 a07Var = c07Var.l;
        if (a07Var != null && a07Var.a == zz6Var) {
            c07Var.r(this.n0);
            C();
            return;
        }
        a07 a07Var2 = c07Var.m;
        if (a07Var2 != null && a07Var2.a == zz6Var) {
            D();
        }
    }

    public final void r0(float f) {
        nj9[] nj9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        a94 a94Var = new a94(0, iOException, i);
        a07 a07Var = this.H.i;
        if (a07Var != null) {
            a94Var = a94Var.a(a07Var.g.a);
        }
        zpd.d("ExoPlayerImplInternal", "Playback error", a94Var);
        v0(false, false);
        this.Y = this.Y.f(a94Var);
    }

    public final boolean s0() {
        eo8 eo8Var = this.Y;
        if (eo8Var.l && eo8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        w57 w57Var;
        long d;
        a07 a07Var = this.H.l;
        if (a07Var == null) {
            w57Var = this.Y.b;
        } else {
            w57Var = a07Var.g.a;
        }
        boolean equals = this.Y.k.equals(w57Var);
        if (!equals) {
            this.Y = this.Y.c(w57Var);
        }
        eo8 eo8Var = this.Y;
        if (a07Var == null) {
            d = eo8Var.s;
        } else {
            d = a07Var.d();
        }
        eo8Var.q = d;
        eo8 eo8Var2 = this.Y;
        eo8Var2.r = o(eo8Var2.q);
        if ((!equals || z) && a07Var != null && a07Var.e) {
            y0(a07Var.g.a, a07Var.o);
        }
    }

    public final boolean t0(a2c a2cVar, w57 w57Var) {
        if (!w57Var.c() && !a2cVar.p()) {
            int i = a2cVar.g(w57Var.a, this.w).c;
            z1c z1cVar = this.s;
            a2cVar.n(i, z1cVar);
            if (z1cVar.a() && z1cVar.h && z1cVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.a2c r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.u(a2c, boolean):void");
    }

    public final void u0() {
        a07 a07Var = this.H.i;
        if (a07Var != null) {
            ccc cccVar = a07Var.o;
            int i = 0;
            while (true) {
                nj9[] nj9VarArr = this.a;
                if (i < nj9VarArr.length) {
                    if (cccVar.q(i)) {
                        nj9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(zz6 zz6Var) {
        a07 a07Var;
        y94 y94Var;
        c07 c07Var = this.H;
        a07 a07Var2 = c07Var.l;
        bf3 bf3Var = this.y;
        if (a07Var2 != null && a07Var2.a == zz6Var) {
            a07Var2.getClass();
            if (!a07Var2.e) {
                float f = bf3Var.e().a;
                eo8 eo8Var = this.Y;
                a07Var2.f(f, eo8Var.a, eo8Var.l);
            }
            y0(a07Var2.g.a, a07Var2.o);
            if (a07Var2 == c07Var.i) {
                Q(a07Var2.g.b, true);
                a7f.p(!z());
                k(c07Var.d().e(), new boolean[this.a.length]);
                a0(a07Var2);
                eo8 eo8Var2 = this.Y;
                w57 w57Var = eo8Var2.b;
                long j = a07Var2.g.b;
                y94Var = this;
                y94Var.Y = x(w57Var, j, eo8Var2.c, j, false, 5);
            } else {
                y94Var = this;
            }
            y94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < c07Var.q.size()) {
                a07Var = (a07) c07Var.q.get(i);
                if (a07Var.a == zz6Var) {
                    break;
                }
                i++;
            } else {
                a07Var = null;
                break;
            }
        }
        if (a07Var != null) {
            a7f.p(!a07Var.e);
            float f2 = bf3Var.e().a;
            eo8 eo8Var3 = this.Y;
            a07Var.f(f2, eo8Var3.a, eo8Var3.l);
            a07 a07Var3 = c07Var.m;
            if (a07Var3 != null && a07Var3.a == zz6Var) {
                D();
            }
        }
    }

    public final void v0(boolean z, boolean z2) {
        boolean z3;
        if (!z && this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        O(z3, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        zo8 zo8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(zo8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(zo8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(fo8 fo8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(fo8Var);
        }
        float f2 = fo8Var.a;
        a07 a07Var = this.H.i;
        while (true) {
            i = 0;
            if (a07Var == null) {
                break;
            }
            aa4[] aa4VarArr = (aa4[]) a07Var.o.d;
            int length = aa4VarArr.length;
            while (i < length) {
                aa4 aa4Var = aa4VarArr[i];
                if (aa4Var != null) {
                    aa4Var.q(f2);
                }
                i++;
            }
            a07Var = a07Var.m;
        }
        nj9[] nj9VarArr = this.a;
        int length2 = nj9VarArr.length;
        while (i < length2) {
            nj9 nj9Var = nj9VarArr[i];
            float f3 = fo8Var.a;
            nj9Var.a.E(f, f3);
            ei0 ei0Var = nj9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        nj9[] nj9VarArr;
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.c;
            ei0 ei0Var2 = nj9Var.a;
            if (nj9.k(ei0Var2)) {
                nj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                nj9.b(ei0Var);
            }
        }
    }

    public final eo8 x(w57 w57Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        fi9 fi9Var;
        a07 a07Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && w57Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        eo8 eo8Var = this.Y;
        tbc tbcVar = eo8Var.h;
        ccc cccVar = eo8Var.i;
        List list = eo8Var.j;
        if (this.I.l) {
            a07 a07Var2 = this.H.i;
            if (a07Var2 == null) {
                tbcVar = tbc.d;
                cccVar = this.e;
            } else {
                tbcVar = a07Var2.n;
                cccVar = a07Var2.o;
            }
            aa4[] aa4VarArr = (aa4[]) cccVar.d;
            ?? ou5Var = new ou5(4);
            boolean z6 = false;
            for (aa4 aa4Var : aa4VarArr) {
                if (aa4Var != null) {
                    hm7 hm7Var = aa4Var.i(0).m;
                    if (hm7Var == null) {
                        ou5Var.c(new hm7(new fm7[0]));
                    } else {
                        ou5Var.c(hm7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                fi9Var = ou5Var.f();
            } else {
                uu5 uu5Var = wu5.b;
                fi9Var = fi9.e;
            }
            list = fi9Var;
            if (a07Var2 != null) {
                b07 b07Var = a07Var2.g;
                if (b07Var.d != j2) {
                    a07Var2.g = b07Var.a(j2);
                }
            }
            nj9[] nj9VarArr = this.a;
            if (!z() && (a07Var = this.H.i) != null) {
                ccc cccVar2 = a07Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < nj9VarArr.length) {
                        if (cccVar2.q(i2)) {
                            if (nj9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((mj9[]) cccVar2.c)[i2].a != 0) {
                                z7 = true;
                            }
                        }
                        i2++;
                    } else {
                        z4 = true;
                        break;
                    }
                }
                if (z7 && z4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != this.k0) {
                    this.k0 = z5;
                    if (!z5 && this.Y.p) {
                        this.h.h(2);
                    }
                }
            }
        } else if (!w57Var.equals(eo8Var.b)) {
            tbcVar = tbc.d;
            cccVar = this.e;
            uu5 uu5Var2 = wu5.b;
            list = fi9.e;
        }
        ccc cccVar3 = cccVar;
        List list2 = list;
        tbc tbcVar2 = tbcVar;
        if (z) {
            v94 v94Var = this.Z;
            if (v94Var.d && v94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a7f.f(z3);
            } else {
                v94Var.a = true;
                v94Var.d = true;
                v94Var.e = i;
            }
        }
        eo8 eo8Var2 = this.Y;
        return eo8Var2.d(w57Var, j, j2, j3, o(eo8Var2.q), tbcVar2, cccVar3, list2);
    }

    public final void x0() {
        boolean z;
        a07 a07Var = this.H.l;
        if (!this.f0 && (a07Var == null || !a07Var.a.d())) {
            z = false;
        } else {
            z = true;
        }
        eo8 eo8Var = this.Y;
        if (z != eo8Var.g) {
            this.Y = eo8Var.b(z);
        }
    }

    public final void y0(defpackage.w57 r9, defpackage.ccc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.y0(w57, ccc):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            c07 c07Var = this.H;
            if (c07Var.i != c07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        j67 j67Var = this.I;
        j67Var.getClass();
        ArrayList arrayList = j67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        a7f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((i67) arrayList.get(i3)).a.t((hz6) list.get(i3 - i));
        }
        u(j67Var.b(), false);
    }
}
