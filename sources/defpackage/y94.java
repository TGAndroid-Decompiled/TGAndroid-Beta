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
public final class y94 implements Handler.Callback, g17, ksc {
    public static final long x0 = spc.i0(10000);
    public final ArrayList E;
    public final itb F;
    public final f94 G;
    public final k17 H;
    public final s77 I;
    public final te3 J;
    public final short K;
    public final vq8 L;
    public final boolean M;
    public final uc3 N;
    public final ktb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public w9a S;
    public z5a T;
    public boolean U;
    public boolean V;
    public x94 W;
    public int X;
    public aq8 Y;
    public v94 Z;
    public final ol9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final eg3 d;
    public boolean d0;
    public final bs6 e;
    public long e0;
    public final we3 f;
    public boolean f0;
    public int g0;
    public final ktb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public x94 m0;
    public final kzf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public a94 r0;
    public final x4c s;
    public long s0;
    public c94 t0;
    public long u0;
    public boolean v0;
    public final v4c w;
    public float w0;
    public final long x;
    public final xe3 y;

    public y94(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, eg3 eg3Var, bs6 bs6Var, we3 we3Var, bd3 bd3Var, int i, boolean z, uc3 uc3Var, w9a w9aVar, te3 te3Var, long j, boolean z2, Looper looper, itb itbVar, f94 f94Var, vq8 vq8Var, final ksc kscVar, boolean z3) {
        c94 c94Var = c94.a;
        this.u0 = -9223372036854775807L;
        this.G = f94Var;
        this.d = eg3Var;
        this.e = bs6Var;
        this.f = we3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = w9aVar;
        this.J = te3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = itbVar;
        this.L = vq8Var;
        this.t0 = c94Var;
        this.N = uc3Var;
        this.w0 = 1.0f;
        this.T = z5a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = we3Var.m;
        u4c u4cVar = y4c.a;
        aq8 k = aq8.k(bs6Var);
        this.Y = k;
        this.Z = new v94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        eg3Var.getClass();
        this.a = new ol9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = vq8Var;
            ei0Var.h = itbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = eg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = vq8Var;
                ei0Var3.h = itbVar;
                z4 = true;
            }
            this.a[i2] = new ol9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new xe3(this, itbVar);
        this.E = new ArrayList();
        this.s = new x4c();
        this.w = new v4c();
        vaf.p(eg3Var.a == null);
        eg3Var.a = this;
        eg3Var.b = bd3Var;
        eg3Var.g = eg3Var.f;
        this.q0 = true;
        ktb a = itbVar.a(looper, null);
        this.O = a;
        this.H = new k17(uc3Var, a, new dx3(this, (byte) 16), ei0VarArr.length);
        this.I = new s77(this, uc3Var, a, vq8Var, bd3Var);
        kzf kzfVar = new kzf((byte) 2);
        this.n = kzfVar;
        Looper p = kzfVar.p();
        this.r = p;
        ktb a2 = itbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new ksc() {
            @Override
            public final void b(long j2, long j3, is4 is4Var, MediaFormat mediaFormat) {
                kscVar.b(j2, j3, is4Var, mediaFormat);
                y94.this.b(j2, j3, is4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new r94(this)).b();
    }

    public static Pair S(y4c y4cVar, x94 x94Var, boolean z, int i, boolean z2, x4c x4cVar, v4c v4cVar) {
        y4c y4cVar2;
        int T;
        y4c y4cVar3 = x94Var.a;
        if (!y4cVar.p()) {
            if (y4cVar3.p()) {
                y4cVar2 = y4cVar;
            } else {
                y4cVar2 = y4cVar3;
            }
            try {
                Pair i2 = y4cVar2.i(x4cVar, v4cVar, x94Var.b, x94Var.c);
                if (!y4cVar.equals(y4cVar2)) {
                    if (y4cVar.b(i2.first) != -1) {
                        if (y4cVar2.g(i2.first, v4cVar).f && y4cVar2.m(v4cVar.c, x4cVar, 0L).m == y4cVar2.b(i2.first)) {
                            return y4cVar.i(x4cVar, v4cVar, y4cVar.g(i2.first, v4cVar).c, x94Var.c);
                        }
                    } else if (z && (T = T(x4cVar, v4cVar, i, z2, i2.first, y4cVar2, y4cVar)) != -1) {
                        return y4cVar.i(x4cVar, v4cVar, T, -9223372036854775807L);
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

    public static int T(x4c x4cVar, v4c v4cVar, int i, boolean z, Object obj, y4c y4cVar, y4c y4cVar2) {
        x4c x4cVar2 = x4cVar;
        y4c y4cVar3 = y4cVar;
        Object obj2 = y4cVar3.m(y4cVar3.g(obj, v4cVar).c, x4cVar, 0L).a;
        for (int i2 = 0; i2 < y4cVar2.o(); i2++) {
            if (y4cVar2.m(i2, x4cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = y4cVar3.b(obj);
        int h = y4cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            y4c y4cVar4 = y4cVar3;
            int d = y4cVar4.d(b, v4cVar, x4cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = y4cVar2.b(y4cVar4.l(d));
            i4++;
            y4cVar3 = y4cVar4;
            b = d;
            x4cVar2 = x4cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return y4cVar2.f(i3, v4cVar, false).c;
    }

    public static boolean y(i17 i17Var) {
        t3a[] t3aVarArr;
        long h;
        if (i17Var != null) {
            try {
                ht6 ht6Var = i17Var.a;
                if (!i17Var.e) {
                    ht6Var.k();
                } else {
                    for (t3a t3aVar : i17Var.c) {
                        if (t3aVar != null) {
                            t3aVar.f();
                        }
                    }
                }
                if (!i17Var.e) {
                    h = 0;
                } else {
                    h = ht6Var.h();
                }
                if (h != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, f77 f77Var) {
        k17 k17Var = this.H;
        i17 i17Var = k17Var.k[i];
        if (i17Var != null && i17Var.g.a.equals(f77Var)) {
            return this.a[i].h(k17Var.k[i]);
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
        aq8 aq8Var = this.Y;
        if (aq8Var.l != z2 || aq8Var.n != i2 || aq8Var.m != i3) {
            this.Y = aq8Var.e(i3, i2, z2);
            D0(false, false);
            k17 k17Var = this.H;
            for (i17 i17Var = k17Var.i; i17Var != null; i17Var = i17Var.m) {
                for (aa4 aa4Var : (aa4[]) i17Var.o.d) {
                    if (aa4Var != null) {
                        aa4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                aq8 aq8Var2 = this.Y;
                if (aq8Var2.p) {
                    this.Y = aq8Var2.i(false);
                }
                k17Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            ktb ktbVar = this.h;
            if (i4 == 3) {
                xe3 xe3Var = this.y;
                xe3Var.b = true;
                ((gh2) xe3Var.c).c();
                u0();
                ktbVar.h(2);
            } else if (i4 == 2) {
                ktbVar.h(2);
            }
        }
    }

    public final boolean B() {
        i17 i17Var = this.H.i;
        long j = i17Var.g.e;
        if (i17Var.e) {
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
        i17 i17Var = this.H.i;
        if (i17Var != null) {
            if (i17Var.e) {
                j = i17Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!i17Var.g()) {
                    this.H.s(i17Var);
                    g();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    aq8 aq8Var = this.Y;
                    this.Y = x(aq8Var.b, j, aq8Var.c, j, true, 5);
                }
            } else {
                xe3 xe3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) xe3Var.c;
                ei0 ei0Var = (ei0) xe3Var.e;
                if (ei0Var != null && !ei0Var.n() && ((!z || ((ei0) xe3Var.e).n == 2) && (((ei0) xe3Var.e).o() || (!z && !((ei0) xe3Var.e).m())))) {
                    eu6 eu6Var = (eu6) xe3Var.f;
                    eu6Var.getClass();
                    long g = eu6Var.g();
                    if (xe3Var.a) {
                        if (g < gh2Var.g()) {
                            if (gh2Var.c) {
                                gh2Var.a(gh2Var.g());
                                gh2Var.c = false;
                            }
                        } else {
                            xe3Var.a = false;
                            if (xe3Var.b) {
                                gh2Var.c();
                            }
                        }
                    }
                    gh2Var.a(g);
                    bq8 f2 = eu6Var.f();
                    if (!f2.equals((bq8) gh2Var.e)) {
                        gh2Var.b(f2);
                        ((y94) xe3Var.d).h.c(16, f2).b();
                    }
                } else {
                    xe3Var.a = true;
                    if (xe3Var.b) {
                        gh2Var.c();
                    }
                }
                long g2 = xe3Var.g();
                this.n0 = g2;
                long j5 = g2 - i17Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    aq8 aq8Var2 = this.Y;
                    aq8Var2.a.b(aq8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        xhc.e();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        xhc.e();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    aq8 aq8Var3 = this.Y;
                    this.Y = x(aq8Var3.b, j5, aq8Var3.c, j5, z2, 6);
                } else {
                    aq8 aq8Var4 = this.Y;
                    aq8Var4.s = j5;
                    aq8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            aq8 aq8Var5 = this.Y;
            aq8Var5.r = o(aq8Var5.q);
            aq8 aq8Var6 = this.Y;
            if (aq8Var6.l && aq8Var6.e == 3 && t0(aq8Var6.a, aq8Var6.b)) {
                aq8 aq8Var7 = this.Y;
                float f3 = 1.0f;
                if (aq8Var7.o.a == 1.0f) {
                    te3 te3Var = this.J;
                    long l = l(aq8Var7.a, aq8Var7.b.a, aq8Var7.s);
                    long j7 = this.Y.r;
                    if (te3Var.c != -9223372036854775807L) {
                        long j8 = l - j7;
                        if (te3Var.m == -9223372036854775807L) {
                            te3Var.m = j8;
                            te3Var.n = 0L;
                        } else {
                            te3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            te3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) te3Var.n) * 0.999f);
                        }
                        if (te3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - te3Var.l < 1000) {
                                f3 = te3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        te3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (te3Var.n * 3) + te3Var.m;
                        if (te3Var.h > j9) {
                            float T = (float) spc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, te3Var.e, te3Var.h - (((te3Var.k - 1.0f) * T) + ((te3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j4) {
                                    j4 = j10;
                                }
                            }
                            te3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = spc.j(l - (Math.max(0.0f, te3Var.k - 1.0f) / 1.0E-7f), te3Var.h, j9);
                            te3Var.h = j4;
                            long j11 = te3Var.g;
                            if (j11 != -9223372036854775807L && j4 > j11) {
                                te3Var.h = j11;
                                j4 = j11;
                            }
                        }
                        long j12 = l - j4;
                        if (Math.abs(j12) < te3Var.a) {
                            te3Var.k = 1.0f;
                        } else {
                            f3 = spc.h((f * ((float) j12)) + 1.0f, te3Var.j, te3Var.i);
                            te3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        bq8 bq8Var = new bq8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(bq8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long h;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            i17 i17Var = this.H.l;
            if (!i17Var.e) {
                h = 0;
            } else {
                h = i17Var.a.h();
            }
            long o = o(h);
            i17 i17Var2 = this.H.i;
            if (t0(this.Y.a, i17Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            vq8 vq8Var = this.L;
            y4c y4cVar = this.Y.a;
            f77 f77Var = i17Var.g.a;
            float f = this.y.f().a;
            boolean z4 = this.Y.l;
            mh6 mh6Var = new mh6(vq8Var, y4cVar, f77Var, o, f, this.d0, j);
            c = this.f.c(mh6Var);
            i17 i17Var3 = this.H.i;
            if (!c && i17Var3.e && o < 500000 && this.x > 0) {
                i17Var3.a.n(this.Y.s);
                c = this.f.c(mh6Var);
            }
        }
        this.f0 = c;
        if (c) {
            i17 i17Var4 = this.H.l;
            i17Var4.getClass();
            di6 di6Var = new di6();
            di6Var.a = this.n0 - i17Var4.p;
            float f2 = this.y.f().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            vaf.f(z);
            di6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            vaf.f(z2);
            di6Var.c = j2;
            ei6 ei6Var = new ei6(di6Var);
            if (i17Var4.m == null) {
                z3 = true;
            }
            vaf.p(z3);
            i17Var4.a.t(ei6Var);
        }
        x0();
    }

    public final void C0(y4c y4cVar, f77 f77Var, y4c y4cVar2, f77 f77Var2, long j, boolean z) {
        Object obj;
        bq8 bq8Var;
        boolean t0 = t0(y4cVar, f77Var);
        Object obj2 = f77Var.a;
        if (!t0) {
            if (f77Var.c()) {
                bq8Var = bq8.d;
            } else {
                bq8Var = this.Y.o;
            }
            xe3 xe3Var = this.y;
            if (!xe3Var.f().equals(bq8Var)) {
                this.h.g(16);
                xe3Var.b(bq8Var);
                w(this.Y.o, bq8Var.a, false, false);
                return;
            }
            return;
        }
        v4c v4cVar = this.w;
        int i = y4cVar.g(obj2, v4cVar).c;
        x4c x4cVar = this.s;
        y4cVar.n(i, x4cVar);
        j07 j07Var = x4cVar.i;
        String str = spc.a;
        te3 te3Var = this.J;
        te3Var.getClass();
        te3Var.c = spc.T(j07Var.a);
        te3Var.f = spc.T(j07Var.b);
        te3Var.g = spc.T(j07Var.c);
        float f = j07Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        te3Var.j = f;
        float f2 = j07Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        te3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            te3Var.c = -9223372036854775807L;
        }
        te3Var.a();
        if (j != -9223372036854775807L) {
            te3Var.d = l(y4cVar, obj2, j);
            te3Var.a();
            return;
        }
        Object obj3 = x4cVar.a;
        if (!y4cVar2.p()) {
            obj = y4cVar2.m(y4cVar2.g(f77Var2.a, v4cVar).c, x4cVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        te3Var.d = -9223372036854775807L;
        te3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        k17 k17Var = this.H;
        k17Var.p();
        i17 i17Var = k17Var.m;
        if (i17Var != null) {
            ht6 ht6Var = i17Var.a;
            if ((!i17Var.d || i17Var.e) && !ht6Var.g()) {
                y4c y4cVar = this.Y.a;
                if (i17Var.e) {
                    ht6Var.v();
                }
                for (ve3 ve3Var : this.f.o.values()) {
                    if (ve3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!i17Var.d) {
                    long j = i17Var.g.b;
                    i17Var.d = true;
                    ht6Var.q(this, j);
                    return;
                }
                di6 di6Var = new di6();
                di6Var.a = this.n0 - i17Var.p;
                float f = this.y.f().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                vaf.f(z);
                di6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                vaf.f(z2);
                di6Var.c = j2;
                ei6 ei6Var = new ei6(di6Var);
                if (i17Var.m != null) {
                    z3 = false;
                }
                vaf.p(z3);
                ht6Var.t(ei6Var);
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
        aq8 aq8Var = this.Y;
        boolean z3 = v94Var.a;
        if (v94Var.b != aq8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        v94Var.a = z4;
        v94Var.b = aq8Var;
        if (z4) {
            if (!aq8Var.a.p()) {
                aq8 aq8Var2 = this.Y;
                if (aq8Var2.a.b(aq8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                aq8 aq8Var3 = this.Y;
                vaf.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", aq8Var3.b.a, aq8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            v94 v94Var2 = this.Z;
            o94 o94Var = this.G.b;
            o94Var.j.e(new z24(o94Var, v94Var2, (byte) 7));
            this.Z = new v94(this.Y);
        }
    }

    public final void F(int i) {
        ol9 ol9Var = this.a[i];
        try {
            i17 i17Var = this.H.i;
            i17Var.getClass();
            ei0 d = ol9Var.d(i17Var);
            d.getClass();
            t3a t3aVar = d.r;
            t3aVar.getClass();
            t3aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = ol9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            bs6 bs6Var = this.H.i.o;
            rtd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(is4.c(((aa4[]) bs6Var.d)[i].n())), e);
            bs6 bs6Var2 = new bs6((nl9[]) ((nl9[]) bs6Var.c).clone(), (aa4[]) ((aa4[]) bs6Var.d).clone(), (dfc) bs6Var.e, (xy4) bs6Var.f);
            ((nl9[]) bs6Var2.c)[i] = null;
            ((aa4[]) bs6Var2.d)[i] = null;
            h(i);
            i17 i17Var2 = this.H.i;
            i17Var2.a(bs6Var2, this.Y.s, false, new boolean[i17Var2.j.length]);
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
        y4c b;
        this.Z.a(1);
        int i = u94Var.a;
        int i2 = u94Var.b;
        int i3 = u94Var.c;
        tva tvaVar = u94Var.d;
        s77 s77Var = this.I;
        ArrayList arrayList = s77Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        s77Var.k = tvaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((r77) arrayList.get(min)).d;
            spc.S(i, i2, i3, arrayList);
            while (min <= max) {
                r77 r77Var = (r77) arrayList.get(min);
                r77Var.d = i4;
                i4 += r77Var.a.o.e.o();
                min++;
            }
            b = s77Var.b();
        } else {
            b = s77Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.o;
        long id = Thread.currentThread().getId();
        long j = we3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        vaf.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        we3Var.p = id;
        vq8 vq8Var = this.L;
        ve3 ve3Var = (ve3) concurrentHashMap.get(vq8Var);
        if (ve3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(vq8Var, obj);
        } else {
            ve3Var.a++;
        }
        ve3 ve3Var2 = (ve3) concurrentHashMap.get(vq8Var);
        ve3Var2.getClass();
        Integer num = (Integer) we3Var.n.get(vq8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        ve3Var2.c = i;
        ve3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        aq8 aq8Var = this.Y;
        boolean z2 = aq8Var.l;
        A0(this.Q.c(aq8Var.e, z2), aq8Var.n, aq8Var.m, z2);
        s77 s77Var = this.I;
        ArrayList arrayList = s77Var.c;
        vaf.p(!s77Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            r77 r77Var = (r77) arrayList.get(i3);
            s77Var.e(r77Var);
            s77Var.h.add(r77Var);
        }
        s77Var.l = true;
        this.h.h(2);
    }

    public final void K(cu2 cu2Var) {
        d0b d0bVar;
        try {
            O(true, false, true, false);
            L();
            we3 we3Var = this.f;
            vq8 vq8Var = this.L;
            ConcurrentHashMap concurrentHashMap = we3Var.o;
            ve3 ve3Var = (ve3) concurrentHashMap.get(vq8Var);
            if (ve3Var != null) {
                int i = ve3Var.a - 1;
                ve3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(vq8Var);
                    we3Var.d();
                }
            }
            if (we3Var.o.isEmpty()) {
                we3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            eg3 eg3Var = this.d;
            if (eg3Var.h != null) {
                vaf.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(eg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (d0bVar = eg3Var.i) != null) {
                d0bVar.e();
                eg3Var.i = null;
            }
            eg3Var.a = null;
            eg3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            cu2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            ol9 ol9Var = this.a[i];
            ei0 ei0Var2 = ol9Var.a;
            boolean z2 = true;
            if (ei0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            vaf.p(z);
            ei0Var2.t();
            ol9Var.e = false;
            ei0 ei0Var3 = ol9Var.c;
            if (ei0Var3 != null) {
                if (ei0Var3.n != 0) {
                    z2 = false;
                }
                vaf.p(z2);
                ei0Var3.t();
                ol9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, tva tvaVar) {
        boolean z = true;
        this.Z.a(1);
        s77 s77Var = this.I;
        s77Var.getClass();
        if (i < 0 || i > i2 || i2 > s77Var.c.size()) {
            z = false;
        }
        vaf.f(z);
        s77Var.k = tvaVar;
        s77Var.f(i, i2);
        u(s77Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        i17 i17Var = this.H.i;
        if (i17Var != null && i17Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        k17 k17Var;
        long j2;
        ol9[] ol9VarArr;
        aa4[] aa4VarArr;
        i17 i17Var = this.H.i;
        if (i17Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = i17Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((gh2) this.y.c).a(j3);
        for (ol9 ol9Var : this.a) {
            long j4 = this.n0;
            ei0 d = ol9Var.d(i17Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (i17 i17Var2 = k17Var.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            for (aa4 aa4Var : (aa4[]) i17Var2.o.d) {
                if (aa4Var != null) {
                    aa4Var.s();
                }
            }
        }
    }

    public final void R(y4c y4cVar, y4c y4cVar2) {
        if (y4cVar.p() && y4cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            xu2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        ol9[] ol9VarArr;
        i17 i17Var;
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
        for (ol9 ol9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            ei0 ei0Var = ol9Var.c;
            ei0 ei0Var2 = ol9Var.a;
            if (ol9.k(ei0Var2)) {
                j2 = ei0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ei0Var != null && ei0Var.n != 0) {
                j2 = Math.min(j2, ei0Var.j(j5, j6));
            }
            j3 = Math.min(j3, spc.i0(j2));
        }
        if (this.Y.m()) {
            i17 i17Var2 = this.H.i;
            if (i17Var2 != null) {
                i17Var = i17Var2.m;
            } else {
                i17Var = null;
            }
            if (i17Var != null) {
                if ((((float) spc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) i17Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        f77 f77Var = this.H.i.g.a;
        long X = X(f77Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            aq8 aq8Var = this.Y;
            this.Y = x(f77Var, X, aq8Var.c, aq8Var.d, z, 5);
        }
    }

    public final void W(defpackage.x94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.W(x94):void");
    }

    public final long X(f77 f77Var, long j, boolean z, boolean z2) {
        k17 k17Var;
        ol9[] ol9VarArr;
        boolean z3;
        ol9[] ol9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        i17 i17Var = this.H.i;
        i17 i17Var2 = i17Var;
        while (i17Var2 != null && !f77Var.equals(i17Var2.g.a)) {
            i17Var2 = i17Var2.m;
        }
        if (z || i17Var != i17Var2 || (i17Var2 != null && i17Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (i17Var2 != null) {
                while (true) {
                    k17Var = this.H;
                    if (k17Var.i == i17Var2) {
                        break;
                    }
                    k17Var.a();
                }
                k17Var.s(i17Var2);
                i17Var2.p = 1000000000000L;
                vaf.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(i17Var2);
            }
        }
        g();
        if (this.U) {
            for (ol9 ol9Var : this.a) {
                if (ol9Var.j() && ((b = ol9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        k17 k17Var2 = this.H;
        if (i17Var2 != null) {
            k17Var2.s(i17Var2);
            if (!i17Var2.e) {
                i17Var2.g = i17Var2.g.b(j, -9223372036854775807L);
            } else if (i17Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && i17Var2.g.a.equals(this.Y.b)) {
                        long j2 = i17Var2.p + j;
                        boolean z5 = true;
                        for (ol9 ol9Var2 : this.a) {
                            if (ol9Var2.j()) {
                                ei0 d = ol9Var2.d(i17Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            ht6 ht6Var = i17Var2.a;
                            long j3 = this.Y.s;
                            w9a w9aVar = w9a.e;
                            if (ht6Var.i(j3, w9aVar) == i17Var2.a.i(j, w9aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = i17Var2.a.l(j);
                i17Var2.a.n(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            k17Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(zq8 zq8Var) {
        zq8Var.getClass();
        ktb ktbVar = this.h;
        if (zq8Var.e == this.r) {
            synchronized (zq8Var) {
            }
            try {
                zq8Var.a.d(zq8Var.c, zq8Var.d);
                zq8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                ktbVar.h(2);
                return;
            } catch (Throwable th) {
                zq8Var.a(true);
                throw th;
            }
        }
        ktbVar.c(15, zq8Var).b();
    }

    public final void Z(zq8 zq8Var) {
        Looper looper = zq8Var.e;
        if (!looper.getThread().isAlive()) {
            rtd.f("TAG", "Trying to send message on a dead thread.");
            zq8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new nz3(this, zq8Var));
    }

    @Override
    public final void a(h17 h17Var) {
        this.h.c(8, h17Var).b();
    }

    public final void a0(i17 i17Var) {
        for (int i = 0; i < this.a.length; i++) {
            i17Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.z00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.b0(z00, boolean):void");
    }

    public final void c(t94 t94Var, int i) {
        this.Z.a(1);
        s77 s77Var = this.I;
        if (i == -1) {
            i = s77Var.c.size();
        }
        u(s77Var.a(i, t94Var.a, t94Var.b), false);
    }

    public final void c0(int i) {
        ol9[] ol9VarArr;
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        ol9[] ol9VarArr;
        z5a z5aVar;
        for (ol9 ol9Var : this.a) {
            if (this.U) {
                z5aVar = this.T;
            } else {
                z5aVar = null;
            }
            ol9Var.a.d(18, z5aVar);
            ei0 ei0Var = ol9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, z5aVar);
            }
        }
    }

    public final void d0(boolean z, cu2 cu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ol9 ol9Var : this.a) {
                    ol9Var.n();
                }
            }
        }
        if (cu2Var != null) {
            cu2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ol9 ol9Var : this.a) {
                if (ol9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(r94 r94Var) {
        ol9[] ol9VarArr;
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, r94Var);
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, r94Var);
                }
            }
        }
    }

    @Override
    public final void f(hja hjaVar) {
        this.h.c(9, (h17) hjaVar).b();
    }

    public final void f0(t94 t94Var) {
        this.Z.a(1);
        int i = t94Var.c;
        tva tvaVar = t94Var.b;
        ArrayList arrayList = t94Var.a;
        if (i != -1) {
            this.m0 = new x94(new er8(arrayList, tvaVar), t94Var.c, t94Var.d);
        }
        s77 s77Var = this.I;
        ArrayList arrayList2 = s77Var.c;
        s77Var.f(0, arrayList2.size());
        u(s77Var.a(arrayList2.size(), arrayList, tvaVar), false);
    }

    public final void g() {
        ol9[] ol9VarArr;
        boolean z;
        ei0 ei0Var;
        if (this.P && e()) {
            for (ol9 ol9Var : this.a) {
                int c = ol9Var.c();
                xe3 xe3Var = this.y;
                if (ol9Var.g()) {
                    byte b = ol9Var.d;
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
                            ei0Var = ol9Var.a;
                        } catch (RuntimeException e) {
                            rtd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = ol9Var.c;
                        ei0Var.getClass();
                    }
                    ol9Var.a(ei0Var, xe3Var);
                    try {
                        ol9Var.l(z);
                    } catch (RuntimeException e2) {
                        rtd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ol9Var.d = b2;
                }
                this.l0 -= c - ol9Var.c();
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
        ol9[] ol9VarArr = this.a;
        int c = ol9VarArr[i].c();
        ol9 ol9Var = ol9VarArr[i];
        ei0 ei0Var = ol9Var.a;
        xe3 xe3Var = this.y;
        ol9Var.a(ei0Var, xe3Var);
        ei0 ei0Var2 = ol9Var.c;
        if (ei0Var2 != null) {
            byte b = ol9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ol9Var.a(ei0Var2, xe3Var);
            ol9Var.l(false);
            if (z) {
                ei0 ei0Var3 = ol9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        ol9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(bq8 bq8Var) {
        this.h.g(16);
        xe3 xe3Var = this.y;
        xe3Var.b(bq8Var);
        bq8 f = xe3Var.f();
        w(f, f.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        ktb ktbVar;
        int i2;
        i17 i17Var;
        f77 f77Var;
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
                    h0((bq8) message.obj);
                    break;
                case 5:
                    this.S = (w9a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((cu2) message.obj);
                    return true;
                case 8:
                    v((h17) message.obj);
                    break;
                case 9:
                    r((h17) message.obj);
                    break;
                case 10:
                    this.d.i((bfc) message.obj);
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
                    d0(z3, (cu2) message.obj);
                    break;
                case 14:
                    Y((zq8) message.obj);
                    break;
                case 15:
                    Z((zq8) message.obj);
                    break;
                case 16:
                    bq8 bq8Var = (bq8) message.obj;
                    w(bq8Var, bq8Var.a, true, false);
                    break;
                case 17:
                    f0((t94) message.obj);
                    break;
                case 18:
                    c((t94) message.obj, message.arg1);
                    break;
                case 19:
                    I((u94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (tva) message.obj);
                    break;
                case 21:
                    n0((tva) message.obj);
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
                    q0(pair.first, (cu2) pair.second);
                    break;
                case 31:
                    z00 z00Var = (z00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(z00Var, z6);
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
                    p0((ksc) message.obj);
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
                    l0((z5a) message.obj);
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
            k17 k17Var = this.H;
            if (b == 1 && e.r == null) {
                ol9 ol9Var = this.a[e.f];
                i17 i17Var2 = k17Var.i;
                while (true) {
                    if (i17Var2 != null) {
                        if (ol9Var.i(i17Var2)) {
                            break;
                        }
                        i17Var2 = i17Var2.m;
                    } else {
                        i17Var2 = k17Var.d();
                        break;
                    }
                }
                if (i17Var2 != null) {
                    e = e.a(i17Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            ktb ktbVar2 = this.h;
            if (b2 == 1 && (f77Var = e.r) != null && A(i5, f77Var)) {
                this.v0 = true;
                g();
                i17 k = k17Var.k(i5);
                i17 i17Var3 = k17Var.i;
                if (i17Var3 != k) {
                    while (i17Var3 != null) {
                        i17 i17Var4 = i17Var3.m;
                        if (i17Var4 == k) {
                            break;
                        }
                        i17Var3 = i17Var4;
                    }
                }
                k17Var.s(i17Var3);
                if (this.Y.e != 4) {
                    C();
                    ktbVar2.h(2);
                }
            } else {
                a94 a94Var = this.r0;
                if (a94Var != null) {
                    a94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && k17Var.i != k17Var.f()) {
                    i17 i17Var5 = k17Var.i;
                    while (true) {
                        if (i17Var5 != null) {
                            if (i17Var5.g.a.equals(e.r)) {
                                break;
                            }
                            i17Var5 = i17Var5.m;
                        } else {
                            i17Var5 = k17Var.d();
                            break;
                        }
                    }
                    while (true) {
                        i17Var = k17Var.i;
                        if (i17Var == i17Var5) {
                            break;
                        }
                        k17Var.a();
                    }
                    vaf.k(i17Var);
                    E(message.what);
                    j17 j17Var = i17Var.g;
                    f77 f77Var2 = j17Var.a;
                    long j = j17Var.b;
                    ktbVar = ktbVar2;
                    this.Y = x(f77Var2, j, j17Var.d, j, true, 0);
                } else {
                    ktbVar = ktbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    rtd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    jtb c = ktbVar.c(25, e);
                    Handler handler = ktbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    rtd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (aa3 e2) {
            s(e2, e2.a);
        } catch (RuntimeException e3) {
            a94 a94Var2 = new a94(2, e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1004);
            rtd.d("ExoPlayerImplInternal", "Playback error", a94Var2);
            v0(true, false);
            this.Y = this.Y.f(a94Var2);
        } catch (ju3 e4) {
            s(e4, e4.a);
        } catch (p88 e5) {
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
        y4c y4cVar = this.Y.a;
        k17 k17Var = this.H;
        k17Var.getClass();
        c94Var.getClass();
        if (!k17Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < k17Var.q.size(); i++) {
                ((i17) k17Var.q.get(i)).i();
            }
            k17Var.q = arrayList;
            k17Var.m = null;
            k17Var.p();
        }
    }

    public final void j(i17 i17Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        ol9 ol9Var = this.a[i];
        boolean j2 = ol9Var.j();
        ei0 ei0Var = ol9Var.a;
        if (!j2) {
            if (i17Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            bs6 bs6Var = i17Var.o;
            nl9 nl9Var = ((nl9[]) bs6Var.c)[i];
            aa4 aa4Var = ((aa4[]) bs6Var.d)[i];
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
            t3a t3aVar = i17Var.c[i];
            long j3 = i17Var.p;
            f77 f77Var = i17Var.g.a;
            ei0 ei0Var2 = ol9Var.c;
            if (aa4Var != null) {
                i2 = aa4Var.length();
            } else {
                i2 = 0;
            }
            is4[] is4VarArr = new is4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                aa4Var.getClass();
                is4VarArr[i3] = aa4Var.i(i3);
            }
            byte b = ol9Var.d;
            xe3 xe3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                ol9Var.f = true;
                ei0Var2.getClass();
                if (ei0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                vaf.p(z6);
                ei0Var2.d = nl9Var;
                ei0Var2.H = f77Var;
                ei0Var2.n = (byte) 1;
                ei0Var2.r(z4, z2);
                ei0Var2.C(is4VarArr, t3aVar, j, j3, f77Var);
                ei0Var2.D(j, z4, true);
                xe3Var.i(ei0Var2);
            } else {
                ol9Var.e = true;
                if (ei0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                vaf.p(z5);
                ei0Var.d = nl9Var;
                ei0Var.H = f77Var;
                ei0Var.n = (byte) 1;
                ei0Var.r(z4, z2);
                ei0Var.C(is4VarArr, t3aVar, j, j3, f77Var);
                ei0Var.D(j, z4, true);
                xe3Var.i(ei0Var);
            }
            s94 s94Var = new s94(this);
            ei0 d = ol9Var.d(i17Var);
            d.getClass();
            d.d(11, s94Var);
            if (z3 && z2) {
                ol9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        y4c y4cVar = this.Y.a;
        k17 k17Var = this.H;
        k17Var.g = i;
        int w = k17Var.w(y4cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        ol9[] ol9VarArr;
        y94 y94Var;
        long j2;
        vaf.p(!z());
        i17 d = this.H.d();
        bs6 bs6Var = d.o;
        int i = 0;
        while (true) {
            ol9VarArr = this.a;
            if (i >= ol9VarArr.length) {
                break;
            }
            if (!bs6Var.r(i)) {
                ol9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ol9VarArr.length) {
            if (bs6Var.r(i2) && !ol9VarArr[i2].i(d)) {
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
            ktb ktbVar = this.h;
            if (x94Var != null && this.V && !ktbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new d33(this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            ktbVar.g(37);
            x94 x94Var2 = this.W;
            if (x94Var2 != null) {
                W(x94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(y4c y4cVar, Object obj, long j) {
        v4c v4cVar = this.w;
        int i = y4cVar.g(obj, v4cVar).c;
        x4c x4cVar = this.s;
        y4cVar.n(i, x4cVar);
        if (x4cVar.e == -9223372036854775807L || !x4cVar.a() || !x4cVar.h) {
            return -9223372036854775807L;
        }
        return spc.T(spc.E(x4cVar.f) - x4cVar.e) - (j + v4cVar.e);
    }

    public final void l0(z5a z5aVar) {
        this.T = z5aVar;
        d();
    }

    public final Pair m(y4c y4cVar) {
        long j = 0;
        if (y4cVar.p()) {
            return Pair.create(aq8.u, 0L);
        }
        int a = y4cVar.a(this.h0);
        Pair i = y4cVar.i(this.s, this.w, a, -9223372036854775807L);
        f77 u = this.H.u(this.Y, y4cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            v4c v4cVar = this.w;
            y4cVar.g(obj, v4cVar);
            if (u.c == v4cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        y4c y4cVar = this.Y.a;
        k17 k17Var = this.H;
        k17Var.h = z;
        int w = k17Var.w(y4cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(i17 i17Var, int i) {
        if (i17Var == null) {
            return 0L;
        }
        if (i17Var.e) {
            ol9[] ol9VarArr = this.a;
            if (ol9VarArr[i].i(i17Var)) {
                ei0 d = ol9VarArr[i].d(i17Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return i17Var.p;
    }

    public final void n0(tva tvaVar) {
        this.Z.a(1);
        s77 s77Var = this.I;
        int size = s77Var.c.size();
        if (tvaVar.c() != size) {
            tvaVar = tvaVar.a().b(0, size);
        }
        s77Var.k = tvaVar;
        u(s77Var.b(), false);
    }

    public final long o(long j) {
        i17 i17Var = this.H.l;
        if (i17Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - i17Var.p));
    }

    public final void o0(int i) {
        aq8 aq8Var = this.Y;
        if (aq8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && aq8Var.p) {
                aq8Var = aq8Var.i(false);
                this.Y = aq8Var;
            }
            this.Y = aq8Var.h(i);
        }
    }

    public final void p(int i) {
        aq8 aq8Var = this.Y;
        A0(i, aq8Var.n, aq8Var.m, aq8Var.l);
    }

    public final void p0(ksc kscVar) {
        ol9[] ol9VarArr;
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, kscVar);
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, kscVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, cu2 cu2Var) {
        ol9[] ol9VarArr;
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            if (ei0Var.b == 2) {
                byte b = ol9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ei0Var.d(1, obj);
                } else {
                    ei0 ei0Var2 = ol9Var.c;
                    ei0Var2.getClass();
                    ei0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (cu2Var != null) {
            cu2Var.e();
        }
    }

    public final void r(h17 h17Var) {
        k17 k17Var = this.H;
        i17 i17Var = k17Var.l;
        if (i17Var != null && i17Var.a == h17Var) {
            k17Var.r(this.n0);
            C();
            return;
        }
        i17 i17Var2 = k17Var.m;
        if (i17Var2 != null && i17Var2.a == h17Var) {
            D();
        }
    }

    public final void r0(float f) {
        ol9[] ol9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        a94 a94Var = new a94(0, iOException, i);
        i17 i17Var = this.H.i;
        if (i17Var != null) {
            a94Var = a94Var.a(i17Var.g.a);
        }
        rtd.d("ExoPlayerImplInternal", "Playback error", a94Var);
        v0(false, false);
        this.Y = this.Y.f(a94Var);
    }

    public final boolean s0() {
        aq8 aq8Var = this.Y;
        if (aq8Var.l && aq8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        f77 f77Var;
        long d;
        i17 i17Var = this.H.l;
        if (i17Var == null) {
            f77Var = this.Y.b;
        } else {
            f77Var = i17Var.g.a;
        }
        boolean equals = this.Y.k.equals(f77Var);
        if (!equals) {
            this.Y = this.Y.c(f77Var);
        }
        aq8 aq8Var = this.Y;
        if (i17Var == null) {
            d = aq8Var.s;
        } else {
            d = i17Var.d();
        }
        aq8Var.q = d;
        aq8 aq8Var2 = this.Y;
        aq8Var2.r = o(aq8Var2.q);
        if ((!equals || z) && i17Var != null && i17Var.e) {
            y0(i17Var.g.a, i17Var.o);
        }
    }

    public final boolean t0(y4c y4cVar, f77 f77Var) {
        if (!f77Var.c() && !y4cVar.p()) {
            int i = y4cVar.g(f77Var.a, this.w).c;
            x4c x4cVar = this.s;
            y4cVar.n(i, x4cVar);
            if (x4cVar.a() && x4cVar.h && x4cVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.y4c r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.u(y4c, boolean):void");
    }

    public final void u0() {
        i17 i17Var = this.H.i;
        if (i17Var != null) {
            bs6 bs6Var = i17Var.o;
            int i = 0;
            while (true) {
                ol9[] ol9VarArr = this.a;
                if (i < ol9VarArr.length) {
                    if (bs6Var.r(i)) {
                        ol9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(h17 h17Var) {
        i17 i17Var;
        y94 y94Var;
        k17 k17Var = this.H;
        i17 i17Var2 = k17Var.l;
        xe3 xe3Var = this.y;
        if (i17Var2 != null && i17Var2.a == h17Var) {
            i17Var2.getClass();
            if (!i17Var2.e) {
                float f = xe3Var.f().a;
                aq8 aq8Var = this.Y;
                i17Var2.f(f, aq8Var.a, aq8Var.l);
            }
            y0(i17Var2.g.a, i17Var2.o);
            if (i17Var2 == k17Var.i) {
                Q(i17Var2.g.b, true);
                vaf.p(!z());
                k(k17Var.d().e(), new boolean[this.a.length]);
                a0(i17Var2);
                aq8 aq8Var2 = this.Y;
                f77 f77Var = aq8Var2.b;
                long j = i17Var2.g.b;
                y94Var = this;
                y94Var.Y = x(f77Var, j, aq8Var2.c, j, false, 5);
            } else {
                y94Var = this;
            }
            y94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < k17Var.q.size()) {
                i17Var = (i17) k17Var.q.get(i);
                if (i17Var.a == h17Var) {
                    break;
                }
                i++;
            } else {
                i17Var = null;
                break;
            }
        }
        if (i17Var != null) {
            vaf.p(!i17Var.e);
            float f2 = xe3Var.f().a;
            aq8 aq8Var3 = this.Y;
            i17Var.f(f2, aq8Var3.a, aq8Var3.l);
            i17 i17Var3 = k17Var.m;
            if (i17Var3 != null && i17Var3.a == h17Var) {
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
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.o;
        vq8 vq8Var = this.L;
        ve3 ve3Var = (ve3) concurrentHashMap.get(vq8Var);
        if (ve3Var != null) {
            int i = ve3Var.a - 1;
            ve3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(vq8Var);
                we3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(bq8 bq8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(bq8Var);
        }
        float f2 = bq8Var.a;
        i17 i17Var = this.H.i;
        while (true) {
            i = 0;
            if (i17Var == null) {
                break;
            }
            aa4[] aa4VarArr = (aa4[]) i17Var.o.d;
            int length = aa4VarArr.length;
            while (i < length) {
                aa4 aa4Var = aa4VarArr[i];
                if (aa4Var != null) {
                    aa4Var.q(f2);
                }
                i++;
            }
            i17Var = i17Var.m;
        }
        ol9[] ol9VarArr = this.a;
        int length2 = ol9VarArr.length;
        while (i < length2) {
            ol9 ol9Var = ol9VarArr[i];
            float f3 = bq8Var.a;
            ol9Var.a.E(f, f3);
            ei0 ei0Var = ol9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ol9[] ol9VarArr;
        xe3 xe3Var = this.y;
        xe3Var.b = false;
        gh2 gh2Var = (gh2) xe3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.g());
            gh2Var.c = false;
        }
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.c;
            ei0 ei0Var2 = ol9Var.a;
            if (ol9.k(ei0Var2)) {
                ol9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                ol9.b(ei0Var);
            }
        }
    }

    public final aq8 x(f77 f77Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        gk9 gk9Var;
        i17 i17Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && f77Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        aq8 aq8Var = this.Y;
        tec tecVar = aq8Var.h;
        bs6 bs6Var = aq8Var.i;
        List list = aq8Var.j;
        if (this.I.l) {
            i17 i17Var2 = this.H.i;
            if (i17Var2 == null) {
                tecVar = tec.d;
                bs6Var = this.e;
            } else {
                tecVar = i17Var2.n;
                bs6Var = i17Var2.o;
            }
            aa4[] aa4VarArr = (aa4[]) bs6Var.d;
            ?? dv5Var = new dv5(4);
            boolean z6 = false;
            for (aa4 aa4Var : aa4VarArr) {
                if (aa4Var != null) {
                    pn7 pn7Var = aa4Var.i(0).m;
                    if (pn7Var == null) {
                        dv5Var.c(new pn7(new nn7[0]));
                    } else {
                        dv5Var.c(pn7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                gk9Var = dv5Var.f();
            } else {
                jv5 jv5Var = lv5.b;
                gk9Var = gk9.e;
            }
            list = gk9Var;
            if (i17Var2 != null) {
                j17 j17Var = i17Var2.g;
                if (j17Var.d != j2) {
                    i17Var2.g = j17Var.a(j2);
                }
            }
            ol9[] ol9VarArr = this.a;
            if (!z() && (i17Var = this.H.i) != null) {
                bs6 bs6Var2 = i17Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < ol9VarArr.length) {
                        if (bs6Var2.r(i2)) {
                            if (ol9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((nl9[]) bs6Var2.c)[i2].a != 0) {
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
        } else if (!f77Var.equals(aq8Var.b)) {
            tecVar = tec.d;
            bs6Var = this.e;
            jv5 jv5Var2 = lv5.b;
            list = gk9.e;
        }
        bs6 bs6Var3 = bs6Var;
        List list2 = list;
        tec tecVar2 = tecVar;
        if (z) {
            v94 v94Var = this.Z;
            if (v94Var.d && v94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                vaf.f(z3);
            } else {
                v94Var.a = true;
                v94Var.d = true;
                v94Var.e = i;
            }
        }
        aq8 aq8Var2 = this.Y;
        return aq8Var2.d(f77Var, j, j2, j3, o(aq8Var2.q), tecVar2, bs6Var3, list2);
    }

    public final void x0() {
        boolean z;
        i17 i17Var = this.H.l;
        if (!this.f0 && (i17Var == null || !i17Var.a.g())) {
            z = false;
        } else {
            z = true;
        }
        aq8 aq8Var = this.Y;
        if (z != aq8Var.g) {
            this.Y = aq8Var.b(z);
        }
    }

    public final void y0(defpackage.f77 r9, defpackage.bs6 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.y0(f77, bs6):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            k17 k17Var = this.H;
            if (k17Var.i != k17Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        s77 s77Var = this.I;
        s77Var.getClass();
        ArrayList arrayList = s77Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        vaf.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((r77) arrayList.get(i3)).a.t((p07) list.get(i3 - i));
        }
        u(s77Var.b(), false);
    }
}
