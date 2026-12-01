package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
public final class y74 implements pk8 {
    public final is5 A;
    public final short B;
    public final ow4 C;
    public final aa0 D;
    public final x74 E;
    public final t07 F;
    public final t07 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final vz9 M;
    public r3a N;
    public mpa O;
    public lk8 P;
    public qw6 Q;
    public qw6 R;
    public jq4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public nra Z;
    public final ywb a;
    public a00 a0;
    public final d7c b;
    public float b0;
    public final lk8 c;
    public float c0;
    public final rs2 d;
    public boolean d0;
    public final Context e;
    public t53 e0;
    public final y74 f;
    public final boolean f0;
    public final fh0[] g;
    public boolean g0;
    public final fh0[] h;
    public final int h0;
    public final se3 i;
    public boolean i0;
    public final wlb j;
    public final cg3 j0;
    public final p74 k;
    public hlc k0;
    public final i84 l;
    public final short l0;
    public final ib6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final wwb o;
    public qw6 o0;
    public final ArrayList p;
    public zj8 p0;
    public final boolean q;
    public int q0;
    public final x27 r;
    public long r0;
    public final kb3 s;
    public sf2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final rb3 u;
    public final ulb v;
    public final t74 w;
    public final u74 x;
    public final wj4 y;
    public final utc z;

    static {
        jw6.a("media3.exoplayer");
    }

    public y74(l74 l74Var) {
        boolean z;
        int i;
        byte b;
        y74 y74Var;
        boolean z2;
        x74 x74Var;
        y74 obj = new Object();
        obj.a = new ywb();
        obj.t0 = new ArrayList();
        obj.d = new rs2();
        try {
            xkd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + ghc.a + "]");
            Context context = l74Var.a;
            ulb ulbVar = l74Var.b;
            obj.e = context.getApplicationContext();
            l74Var.h.getClass();
            obj.s = new kb3(ulbVar);
            obj.h0 = l74Var.j;
            obj.a0 = l74Var.k;
            obj.Y = l74Var.l;
            obj.d0 = false;
            obj.B = l74Var.u;
            t74 t74Var = new t74(obj);
            obj.w = t74Var;
            obj.x = new Object();
            fh0[] d = ((ud3) l74Var.c.get()).d(new Handler(l74Var.i), t74Var, t74Var, t74Var, t74Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
            obj.h = new fh0[d.length];
            int i2 = 0;
            while (true) {
                fh0[] fh0VarArr = obj.h;
                if (i2 >= fh0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                fh0VarArr[i2] = null;
                i2++;
            }
            se3 se3Var = (se3) l74Var.e.get();
            obj.i = se3Var;
            obj.r = (x27) l74Var.d.get();
            rb3 d2 = rb3.d(l74Var.g.b);
            obj.u = d2;
            obj.q = l74Var.m;
            obj.N = l74Var.n;
            obj.l0 = l74Var.p;
            obj.m0 = l74Var.q;
            obj.n0 = l74Var.r;
            obj.M = l74Var.o;
            Looper looper = l74Var.i;
            obj.t = looper;
            obj.v = ulbVar;
            obj.f = obj;
            obj.m = new ib6(new CopyOnWriteArraySet(), looper, looper.getThread(), ulbVar, new dt3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new mpa();
            fh0[] fh0VarArr2 = obj.g;
            d7c d7cVar = new d7c(new gf9[fh0VarArr2.length], new k84[fh0VarArr2.length], f7c.b, null);
            obj.b = d7cVar;
            obj.o = new wwb();
            kk8 kk8Var = new kk8();
            kk8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            se3Var.getClass();
            kk8Var.a(29, true);
            lk8 b3 = kk8Var.b();
            obj.c = b3;
            kk8 kk8Var2 = new kk8();
            z31 z31Var = kk8Var2.a;
            z31Var.c(b3.a);
            z31Var.b(4);
            z31Var.b(10);
            obj.P = kk8Var2.b();
            obj.j = ulbVar.a(looper, null);
            p74 p74Var = new p74(obj, (byte) 0);
            obj.k = p74Var;
            obj.p0 = zj8.k(d7cVar);
            obj.s.W(obj, looper);
            uk8 uk8Var = new uk8(l74Var.B);
            i84 i84Var = new i84(obj.e, obj.g, obj.h, se3Var, d7cVar, (kd3) l74Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, l74Var.s, l74Var.t, l74Var.C, looper, ulbVar, p74Var, uk8Var, obj.x, l74Var.D);
            wlb wlbVar = i84Var.h;
            obj.l = i84Var;
            Looper looper2 = i84Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            qw6 qw6Var = qw6.M;
            obj.Q = qw6Var;
            obj.R = qw6Var;
            obj.o0 = qw6Var;
            obj.q0 = -1;
            obj.e0 = t53.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = l74Var.z;
                    wlb a = ulbVar.a(i84Var.r, null);
                    i = i3;
                    b = 1;
                    kg kgVar = new kg(context2, z3, (Object) obj, uk8Var, (byte) 17);
                    y74Var = obj;
                    a.e(kgVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                y74Var = obj;
            }
            y74 y74Var2 = y74Var;
            try {
                ow4 ow4Var = new ow4((Object) 0, looper2, looper, ulbVar, new p74(y74Var, b));
                y74Var2.C = ow4Var;
                ow4Var.m(new zw3(y74Var2, (byte) 11));
                Context context3 = l74Var.a;
                Looper looper3 = l74Var.i;
                t74 t74Var2 = y74Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = ulbVar.a(looper2, null);
                obj2.c = new b00(obj2, ulbVar.a(looper3, null), t74Var2);
                y74Var2.y = obj2;
                obj2.G();
                if (l74Var.v != Integer.MAX_VALUE && l74Var.w != Integer.MAX_VALUE && l74Var.x != Integer.MAX_VALUE && l74Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                utc utcVar = new utc(context, looper2, ulbVar);
                y74Var2.z = utcVar;
                if (utcVar.a != z2) {
                    utcVar.a = z2;
                    utcVar.b(z2, utcVar.b);
                }
                y74Var2.A = new is5(context, looper2, ulbVar);
                y74Var2.j0 = cg3.c;
                y74Var2.k0 = hlc.d;
                y74Var2.Z = nra.c;
                if (i >= 34) {
                    x74Var = new x74(y74Var2, context);
                } else {
                    x74Var = null;
                }
                y74Var2.E = x74Var;
                y74Var2.F = new t07((byte) 25);
                y74Var2.G = new t07((byte) 25);
                obj = y74Var2;
                obj.D = new aa0(obj, y74Var2.w, y74Var2.v, l74Var.v, l74Var.w, l74Var.x, l74Var.y);
                wlbVar.c(38, obj.M).b();
                a00 a00Var = obj.a0;
                wlbVar.getClass();
                vlb d3 = wlb.d();
                d3.a = wlbVar.a.obtainMessage(31, 0, 0, a00Var);
                d3.b();
                obj.m1(b, 3, obj.a0);
                obj.m1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.m1(2, 5, 0);
                obj.m1(b, 9, Boolean.valueOf(obj.d0));
                obj.m1(6, 8, obj.x);
                obj.m1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = y74Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(zj8 zj8Var) {
        ywb ywbVar = new ywb();
        wwb wwbVar = new wwb();
        zj8Var.a.g(zj8Var.b.a, wwbVar);
        long j = zj8Var.c;
        if (j == -9223372036854775807L) {
            return zj8Var.a.m(wwbVar.c, ywbVar, 0L).k;
        }
        return wwbVar.e + j;
    }

    public static zj8 c1(zj8 zj8Var, int i) {
        zj8 h = zj8Var.h(i);
        if (i != 1 && i != 4) {
            return h;
        }
        return h.b(false);
    }

    @Override
    public final int A() {
        y1();
        if (this.p0.a.p()) {
            int i = this.q0;
            if (i == -1) {
                return 0;
            }
            return i;
        }
        zj8 zj8Var = this.p0;
        return zj8Var.a.b(zj8Var.b.a);
    }

    @Override
    public final void A0(int i, iw6 iw6Var) {
        r0(or5.u(iw6Var), i, i + 1);
    }

    @Override
    public final hlc B() {
        y1();
        return this.k0;
    }

    @Override
    public final Looper B0() {
        return this.t;
    }

    @Override
    public final void C() {
        l1();
    }

    @Override
    public final void C0() {
        y1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override
    public final float D() {
        y1();
        return this.b0;
    }

    @Override
    public final void D0(iw6 iw6Var) {
        N0(or5.u(iw6Var));
    }

    @Override
    public final void E() {
        j1(l0(), -9223372036854775807L, false);
    }

    @Override
    public final void E0() {
        y1();
    }

    @Override
    public final a00 F() {
        y1();
        return this.a0;
    }

    @Override
    public final boolean F0() {
        y1();
        return this.I;
    }

    @Override
    public final void G(int i, boolean z) {
        y1();
    }

    @Override
    public final c7c G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final cg3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        zj8 zj8Var = this.p0;
        long j = 0;
        if (zj8Var.k.d != zj8Var.b.d) {
            return ghc.i0(zj8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = zj8Var.q;
        if (this.p0.k.c()) {
            zj8 zj8Var2 = this.p0;
            zj8Var2.a.g(zj8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        zj8 zj8Var3 = this.p0;
        zwb zwbVar = zj8Var3.a;
        Object obj = zj8Var3.k.a;
        wwb wwbVar = this.o;
        zwbVar.g(obj, wwbVar);
        return ghc.i0(j + wwbVar.e);
    }

    @Override
    public final void I() {
        y1();
    }

    @Override
    public final void I0(int i) {
        y1();
    }

    @Override
    public final void J(int i, int i2) {
        y1();
    }

    @Override
    public final void J0() {
        int e;
        if (!y0().p() && !m()) {
            if (a1()) {
                zwb y0 = y0();
                if (y0.p()) {
                    e = -1;
                } else {
                    int l0 = l0();
                    y1();
                    int i = this.H;
                    if (i == 1) {
                        i = 0;
                    }
                    y1();
                    e = y0.e(l0, i, this.I);
                }
                if (e == -1) {
                    y1();
                    return;
                } else if (e == l0()) {
                    j1(l0(), -9223372036854775807L, true);
                    return;
                } else {
                    j1(e, -9223372036854775807L, false);
                    return;
                }
            } else if (P0() && u0()) {
                j1(l0(), -9223372036854775807L, false);
                return;
            } else {
                y1();
                return;
            }
        }
        y1();
    }

    @Override
    public final void K(int i) {
        y1();
    }

    @Override
    public final void K0() {
        y1();
        long k = k() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        k1(Math.max(k, 0L));
    }

    @Override
    public final int L() {
        y1();
        if (m()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override
    public final void L0() {
        y1();
        long k = k() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        k1(Math.max(k, 0L));
    }

    @Override
    public final void M(c7c c7cVar) {
        y1();
        se3 se3Var = this.i;
        se3Var.getClass();
        c7c G0 = G0();
        if (!c7cVar.equals(se3Var.f)) {
            se3Var.m(c7cVar);
        }
        if (!G0.equals(c7cVar)) {
            this.m.e(19, new ov3(c7cVar, (byte) 10));
        }
    }

    @Override
    public final qw6 M0() {
        y1();
        return this.Q;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void N0(List list) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(-1, -9223372036854775807L, T0, true);
    }

    @Override
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override
    public final long O0() {
        y1();
        return this.l0;
    }

    @Override
    public final void P(int i, int i2) {
        boolean z;
        y1();
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            zj8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        zwb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).a()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(SurfaceHolder surfaceHolder) {
        y1();
        if (surfaceHolder == null) {
            y1();
            i1();
            q1(null);
            f1(0, 0);
            return;
        }
        i1();
        this.W = true;
        this.V = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface != null && surface.isValid()) {
            q1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            f1(surfaceFrame.width(), surfaceFrame.height());
            return;
        }
        q1(null);
        f1(0, 0);
    }

    public final void Q0(int i, List list) {
        boolean z;
        boolean z2;
        y1();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        int min = Math.min(i, this.p.size());
        if (this.p0.a.p()) {
            if (this.q0 == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            y1();
            o1(-1, -9223372036854775807L, list, z2);
            return;
        }
        w1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void R(float f) {
        y1();
        float h = ghc.h(f, 0.0f, 1.0f);
        float f2 = this.b0;
        if (f2 == h) {
            return;
        }
        if (h != 0.0f) {
            f2 = h;
        }
        this.c0 = f2;
        this.b0 = h;
        this.l.h.c(32, Float.valueOf(h)).b();
        this.m.e(22, new o74(h, (byte) 0));
    }

    public final zj8 R0(zj8 zj8Var, int i, List list) {
        zwb zwbVar = zj8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                k37 k37Var = new k37((ch0) list.get(i2), this.q);
                arrayList.add(k37Var);
                arrayList2.add(i2 + i, new v74(k37Var.b, k37Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                dl8 dl8Var = new dl8(arrayList2, this.O);
                zj8 d1 = d1(zj8Var, dl8Var, Y0(zwbVar, dl8Var, X0(zj8Var), V0(zj8Var)));
                mpa mpaVar = this.O;
                wlb wlbVar = this.l.h;
                d84 d84Var = new d84(arrayList, mpaVar, -1, -9223372036854775807L);
                wlbVar.getClass();
                vlb d = wlb.d();
                d.a = wlbVar.a.obtainMessage(18, i, 0, d84Var);
                d.b();
                return d1;
            }
        }
    }

    @Override
    public final void S() {
        if (!y0().p() && !m()) {
            boolean b1 = b1();
            if (P0() && !c0()) {
                if (b1) {
                    l1();
                    return;
                } else {
                    y1();
                    return;
                }
            }
            if (b1) {
                long k = k();
                y1();
                if (k <= this.n0) {
                    l1();
                    return;
                }
            }
            k1(0L);
            return;
        }
        y1();
    }

    public final qw6 S0() {
        boolean z;
        zwb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        iw6 iw6Var = y0.m(l0(), this.a, 0L).b;
        ow6 a = this.o0.a();
        qw6 qw6Var = iw6Var.d;
        if (qw6Var != null) {
            or5 or5Var = qw6Var.L;
            byte[] bArr = qw6Var.k;
            CharSequence charSequence = qw6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = qw6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = qw6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = qw6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = qw6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = qw6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = qw6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = qw6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                u1f.f(z);
                a.h = l;
            }
            f79 f79Var = qw6Var.i;
            if (f79Var != null) {
                a.i = f79Var;
            }
            f79 f79Var2 = qw6Var.j;
            if (f79Var2 != null) {
                a.j = f79Var2;
            }
            Uri uri = qw6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, qw6Var.m);
                a.l = qw6Var.l;
            }
            Integer num = qw6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = qw6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = qw6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = qw6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = qw6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = qw6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = qw6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = qw6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = qw6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = qw6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = qw6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = qw6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = qw6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = qw6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = qw6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = qw6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = qw6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = qw6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = qw6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = qw6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = qw6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = qw6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = qw6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!or5Var.isEmpty()) {
                a.K = or5.q(or5Var);
            }
        }
        return new qw6(a);
    }

    @Override
    public final void T(List list, int i, long j) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(i, j, T0, false);
    }

    public final ArrayList T0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((iw6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final k74 U() {
        y1();
        return this.p0.f;
    }

    public final yk8 U0(xk8 xk8Var) {
        int X0 = X0(this.p0);
        zwb zwbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        i84 i84Var = this.l;
        return new yk8(i84Var, xk8Var, zwbVar, X0, i84Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(zj8 zj8Var) {
        y27 y27Var = zj8Var.b;
        long j = zj8Var.c;
        zwb zwbVar = zj8Var.a;
        if (y27Var.c()) {
            Object obj = zj8Var.b.a;
            wwb wwbVar = this.o;
            zwbVar.g(obj, wwbVar);
            if (j == -9223372036854775807L) {
                return ghc.i0(zwbVar.m(X0(zj8Var), this.a, 0L).k);
            }
            return ghc.i0(j) + ghc.i0(wwbVar.e);
        }
        return ghc.i0(W0(zj8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(zj8 zj8Var) {
        long j;
        if (zj8Var.a.p()) {
            return ghc.T(this.r0);
        }
        if (zj8Var.p) {
            j = zj8Var.l();
        } else {
            j = zj8Var.s;
        }
        if (zj8Var.b.c()) {
            return j;
        }
        zwb zwbVar = zj8Var.a;
        Object obj = zj8Var.b.a;
        wwb wwbVar = this.o;
        zwbVar.g(obj, wwbVar);
        return j + wwbVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(zj8 zj8Var) {
        if (zj8Var.a.p()) {
            return this.q0;
        }
        return zj8Var.a.g(zj8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(zwb zwbVar, dl8 dl8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!zwbVar.p() && !dl8Var.p()) {
            Pair i3 = zwbVar.i(this.a, this.o, i, ghc.T(j));
            Object obj = i3.first;
            if (dl8Var.b(obj) != -1) {
                return i3;
            }
            int T = i84.T(this.a, this.o, this.H, this.I, obj, zwbVar, dl8Var);
            if (T != -1) {
                ywb ywbVar = this.a;
                dl8Var.m(T, ywbVar, 0L);
                return e1(dl8Var, T, ghc.i0(ywbVar.k));
            }
            return e1(dl8Var, -1, -9223372036854775807L);
        }
        if (zwbVar.p() || !dl8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(dl8Var, i2, j2);
    }

    @Override
    public final void Z(int i, List list) {
        y1();
        Q0(i, T0(list));
    }

    @Override
    public final void a() {
        int i;
        y1();
        zj8 zj8Var = this.p0;
        if (zj8Var.e != 1) {
            return;
        }
        zj8 f = zj8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        zj8 c1 = c1(f, i);
        this.J++;
        this.l.h.a(29).b();
        w1(c1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void a0() {
        y1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                R(f);
            }
        }
    }

    public final boolean a1() {
        int e;
        zwb y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void b() {
        V(false);
    }

    @Override
    public final long b0() {
        y1();
        if (m()) {
            zj8 zj8Var = this.p0;
            if (zj8Var.k.equals(zj8Var.b)) {
                return ghc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        zwb y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(ak8 ak8Var) {
        y1();
        if (this.p0.o.equals(ak8Var)) {
            return;
        }
        zj8 g = this.p0.g(ak8Var);
        this.J++;
        this.l.h.c(4, ak8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        zwb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(long j) {
        k1(j);
    }

    @Override
    public final void d0() {
        int e;
        zwb y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            y1();
        } else if (e == l0()) {
            j1(l0(), -9223372036854775807L, true);
        } else {
            j1(e, -9223372036854775807L, false);
        }
    }

    public final zj8 d1(zj8 zj8Var, zwb zwbVar, Pair pair) {
        boolean z;
        y27 y27Var;
        u6c u6cVar;
        d7c d7cVar;
        List list;
        int i;
        long j;
        if (!zwbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        u1f.f(z);
        zwb zwbVar2 = zj8Var.a;
        long V0 = V0(zj8Var);
        zj8 j2 = zj8Var.j(zwbVar);
        if (zwbVar.p()) {
            y27 y27Var2 = zj8.u;
            long T = ghc.T(this.r0);
            u6c u6cVar2 = u6c.d;
            d7c d7cVar2 = this.b;
            mr5 mr5Var = or5.b;
            zj8 c = j2.d(y27Var2, T, T, T, 0L, u6cVar2, d7cVar2, zd9.e).c(y27Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = ghc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            y27Var = new y27(pair.first);
        } else {
            y27Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = ghc.T(V0);
        if (!zwbVar2.p()) {
            T2 -= zwbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == zwbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = zwbVar.b(j2.k.a);
                if (b != -1 && zwbVar.f(b, this.o, false).c == zwbVar.g(y27Var.a, this.o).c) {
                    return j2;
                }
                zwbVar.g(y27Var.a, this.o);
                boolean c2 = y27Var.c();
                wwb wwbVar = this.o;
                if (c2) {
                    j = wwbVar.a(y27Var.b, y27Var.c);
                } else {
                    j = wwbVar.d;
                }
                y27 y27Var3 = y27Var;
                zj8 c3 = j2.d(y27Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(y27Var3);
                c3.q = j;
                return c3;
            }
            y27 y27Var4 = y27Var;
            u1f.p(!y27Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            zj8 d = j2.d(y27Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        y27 y27Var5 = y27Var;
        u1f.p(!y27Var5.c());
        if (!equals) {
            u6cVar = u6c.d;
            d7cVar = this.b;
            mr5 mr5Var2 = or5.b;
            list = zd9.e;
        } else {
            u6cVar = j2.h;
            d7cVar = j2.i;
            list = j2.j;
        }
        zj8 c4 = j2.d(y27Var5, longValue, longValue, longValue, 0L, u6cVar, d7cVar, list).c(y27Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void e(float f) {
        c(new ak8(f, i().b));
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(zwb zwbVar, int i, long j) {
        if (zwbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= zwbVar.o()) {
            i = zwbVar.a(this.I);
            j = ghc.i0(zwbVar.m(i, this.a, 0L).k);
        }
        return zwbVar.i(this.a, this.o, i, ghc.T(j));
    }

    @Override
    public final boolean f() {
        y1();
        return this.p0.g;
    }

    @Override
    public final f7c f0() {
        y1();
        return (f7c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        nra nraVar = this.Z;
        if (i == nraVar.a && i2 == nraVar.b) {
            return;
        }
        this.Z = new nra(i, i2);
        sf2 sf2Var = this.s0;
        if (sf2Var != null) {
            sf2Var.execute(new zs(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new xl0(i, i2, (byte) 1));
        m1(2, 14, new nra(i, i2));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final qw6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        xkd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghc.a + "] [" + jw6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.a(false);
        x74 x74Var = this.E;
        if (x74Var != null && Build.VERSION.SDK_INT >= 34) {
            x74Var.a();
        }
        aa0 aa0Var = this.D;
        ((wlb) aa0Var.f).f();
        ((y74) aa0Var.a).p0((l30) aa0Var.b);
        i84 i84Var = this.l;
        if (!i84Var.a0 && i84Var.r.getThread().isAlive()) {
            i84Var.a0 = true;
            rs2 rs2Var = new rs2(i84Var.F);
            i84Var.h.c(7, rs2Var).b();
            z = rs2Var.c(i84Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new dt3((byte) 17));
        }
        this.m.d();
        this.j.f();
        rb3 rb3Var = this.u;
        kb3 kb3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) rb3Var.c.a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            te0 te0Var = (te0) it.next();
            if (te0Var.b == kb3Var) {
                te0Var.c = true;
                copyOnWriteArrayList.remove(te0Var);
            }
        }
        zj8 zj8Var = this.p0;
        if (zj8Var.p) {
            zj8Var = zj8Var.a();
            this.p0 = zj8Var;
        }
        zj8 c1 = c1(zj8Var, 1);
        this.p0 = c1;
        zj8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        kb3 kb3Var2 = this.s;
        wlb wlbVar = kb3Var2.n;
        wlbVar.getClass();
        wlbVar.e(new od2(kb3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = t53.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            zj8 zj8Var2 = this.p0;
            if (zj8Var2.a.b(zj8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            zj8 zj8Var3 = this.p0;
            u1f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", zj8Var3.b.a, zj8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            zj8 zj8Var = this.p0;
            y27 y27Var = zj8Var.b;
            zwb zwbVar = zj8Var.a;
            Object obj = y27Var.a;
            wwb wwbVar = this.o;
            zwbVar.g(obj, wwbVar);
            return ghc.i0(wwbVar.a(y27Var.b, y27Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final t53 h0() {
        y1();
        return this.e0;
    }

    public final zj8 h1(zj8 zj8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(zj8Var);
        long V0 = V0(zj8Var);
        zwb zwbVar = zj8Var.a;
        this.J++;
        int i3 = i2 - 1;
        while (true) {
            arrayList = this.p;
            if (i3 < i) {
                break;
            }
            arrayList.remove(i3);
            i3--;
        }
        mpa mpaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = mpaVar.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 >= i && i7 < i2) {
                i5++;
            } else {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            }
        }
        this.O = new mpa(iArr2, new Random(mpaVar.a.nextLong()));
        dl8 dl8Var = new dl8(arrayList, this.O);
        zj8 d1 = d1(zj8Var, dl8Var, Y0(zwbVar, dl8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (i84.T(this.a, this.o, this.H, this.I, zj8Var.b.a, zwbVar, dl8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        mpa mpaVar2 = this.O;
        wlb wlbVar = this.l.h;
        wlbVar.getClass();
        vlb d = wlb.d();
        d.a = wlbVar.a.obtainMessage(20, i, i2, mpaVar2);
        d.b();
        return d1;
    }

    @Override
    public final ak8 i() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void i0(a00 a00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, a00Var);
        ib6 ib6Var = this.m;
        if (!equals) {
            this.a0 = a00Var;
            m1(1, 3, a00Var);
            ib6Var.c(20, new ov3(a00Var, (byte) 9));
        }
        a00 a00Var2 = this.a0;
        wlb wlbVar = this.l.h;
        wlbVar.getClass();
        vlb d = wlb.d();
        d.a = wlbVar.a.obtainMessage(31, z ? 1 : 0, 0, a00Var2);
        d.b();
        ib6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        t74 t74Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != t74Var) {
                xkd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(t74Var);
            this.V = null;
        }
    }

    @Override
    public final void j() {
        V(true);
    }

    @Override
    public final void j0(qw6 qw6Var) {
        y1();
        qw6Var.getClass();
        if (qw6Var.equals(this.R)) {
            return;
        }
        this.R = qw6Var;
        this.m.e(15, new p74(this, (byte) 3));
    }

    public final void j1(int i, long j, boolean z) {
        boolean z2;
        y1();
        if (i != -1) {
            if (i >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            u1f.f(z2);
            zwb zwbVar = this.p0.a;
            if (!zwbVar.p() && i >= zwbVar.o()) {
                return;
            }
            kb3 kb3Var = this.s;
            if (!kb3Var.r) {
                tj Q = kb3Var.Q();
                kb3Var.r = true;
                kb3Var.V(Q, -1, new ku2(Q, (byte) 16));
            }
            this.J++;
            if (m()) {
                xkd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                f84 f84Var = new f84(this.p0);
                f84Var.a(1);
                y74 y74Var = this.k.b;
                y74Var.j.e(new h14(y74Var, f84Var, (byte) 8));
                return;
            }
            zj8 zj8Var = this.p0;
            int i2 = zj8Var.e;
            if (i2 == 3 || (i2 == 4 && !zwbVar.p())) {
                zj8Var = this.p0.h(2);
            }
            int l0 = l0();
            zj8 d1 = d1(zj8Var, zwbVar, e1(zwbVar, i, j));
            this.l.h.c(3, new h84(zwbVar, i, ghc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return ghc.i0(W0(this.p0));
    }

    @Override
    public final int k0() {
        y1();
        if (m()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void k1(long j) {
        j1(l0(), j, false);
    }

    @Override
    public final int l() {
        y1();
        return 0;
    }

    @Override
    public final int l0() {
        y1();
        int X0 = X0(this.p0);
        if (X0 == -1) {
            return 0;
        }
        return X0;
    }

    public final void l1() {
        int k;
        zwb y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            y1();
        } else if (k == l0()) {
            j1(l0(), -9223372036854775807L, true);
        } else {
            j1(k, -9223372036854775807L, false);
        }
    }

    @Override
    public final boolean m() {
        y1();
        return this.p0.b.c();
    }

    @Override
    public final boolean m0(int i) {
        y1();
        return this.P.a(i);
    }

    public final void m1(int i, int i2, Object obj) {
        fh0[] fh0VarArr;
        fh0[] fh0VarArr2;
        for (fh0 fh0Var : this.g) {
            if (i == -1 || fh0Var.b == i) {
                yk8 U0 = U0(fh0Var);
                u1f.p(!U0.f);
                U0.c = i2;
                u1f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (fh0 fh0Var2 : this.h) {
            if (fh0Var2 != null && (i == -1 || fh0Var2.b == i)) {
                yk8 U02 = U0(fh0Var2);
                u1f.p(!U02.f);
                U02.c = i2;
                u1f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        zwb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        ywb ywbVar = this.a;
        if (y0.m(l0, ywbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (ghc.E(ywbVar.f) - ywbVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            xd xdVar = new xd(i, (byte) 3);
            ib6 ib6Var = this.m;
            ib6Var.c(8, xdVar);
            u1();
            ib6Var.b();
        }
    }

    public final void n1(ch0 ch0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(ch0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return ghc.i0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        y1();
    }

    public final void o1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        boolean z2;
        int X0 = X0(this.p0);
        long k = k();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            k37 k37Var = new k37((ch0) list.get(i3), this.q);
            arrayList2.add(k37Var);
            arrayList.add(i3, new v74(k37Var.b, k37Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        dl8 dl8Var = new dl8(arrayList, this.O);
        boolean p = dl8Var.p();
        int i4 = dl8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = dl8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        zj8 d1 = d1(this.p0, dl8Var, e1(dl8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!dl8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        zj8 c1 = c1(d1, i5);
        this.l.h.c(17, new d84(arrayList2, this.O, i2, ghc.T(j2))).b();
        if (!this.p0.b.a.equals(c1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        w1(c1, 0, z2, 4, W0(c1), -1, false);
    }

    @Override
    public final void p(int i, long j) {
        j1(i, j, false);
    }

    @Override
    public final void p0(nk8 nk8Var) {
        boolean z;
        y1();
        nk8Var.getClass();
        ib6 ib6Var = this.m;
        if (ib6Var.i) {
            if (Thread.currentThread() == ib6Var.a) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ib6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            if (hb6Var.a.equals(nk8Var)) {
                gb6 gb6Var = ib6Var.c;
                hb6Var.d = true;
                if (gb6Var != null && hb6Var.c) {
                    hb6Var.c = false;
                    gb6Var.e(hb6Var.a, hb6Var.b.f());
                }
                copyOnWriteArraySet.remove(hb6Var);
            }
        }
    }

    public final void p1(r3a r3aVar) {
        y1();
        if (r3aVar == null) {
            r3aVar = r3a.f;
        }
        if (!this.N.equals(r3aVar)) {
            this.N = r3aVar;
            this.l.h.c(5, r3aVar).b();
        }
    }

    @Override
    public final lk8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(iw6 iw6Var) {
        N0(or5.u(iw6Var));
    }

    public final void q1(Surface surface) {
        boolean z;
        long j;
        Surface surface2 = this.T;
        boolean z2 = true;
        if (surface2 != null && surface2 != surface) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            j = this.B;
        } else {
            j = -9223372036854775807L;
        }
        i84 i84Var = this.l;
        if (!i84Var.a0 && i84Var.r.getThread().isAlive()) {
            rs2 rs2Var = new rs2(i84Var.F);
            i84Var.h.c(30, new Pair(surface, rs2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = rs2Var.c(j);
            }
        }
        if (z) {
            Surface surface3 = this.T;
            Surface surface4 = this.U;
            if (surface3 == surface4) {
                try {
                    surface4.release();
                } catch (Throwable unused) {
                }
                this.U = null;
            }
        }
        this.T = surface;
        if (!z2) {
            t1(new k74(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(iw6 iw6Var, long j) {
        T(or5.u(iw6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        lxb lxbVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((v74) arrayList.get(i3)).b.k.a((iw6) list.get(i3 - i))) {
                }
            }
            this.J++;
            wlb wlbVar = this.l.h;
            wlbVar.getClass();
            vlb d = wlb.d();
            d.a = wlbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                v74 v74Var = (v74) arrayList.get(i4);
                zwb zwbVar = v74Var.c;
                iw6 iw6Var = (iw6) list.get(i4 - i);
                if (zwbVar instanceof lxb) {
                    lxbVar = new lxb(((lxb) zwbVar).e, iw6Var);
                } else {
                    lxbVar = new lxb(zwbVar, iw6Var);
                }
                v74Var.c = lxbVar;
            }
            w1(this.p0.j(new dl8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList T0 = T0(list);
        if (this.p0.a.p()) {
            if (this.q0 != -1) {
                z2 = false;
            }
            y1();
            o1(-1, -9223372036854775807L, T0, z2);
            return;
        }
        zj8 h1 = h1(R0(this.p0, min, T0), i, min);
        w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
    }

    public final void r1(Surface surface) {
        int i;
        y1();
        i1();
        q1(surface);
        if (surface == null) {
            i = 0;
        } else {
            i = -1;
        }
        f1(i, i);
    }

    @Override
    public final boolean s() {
        y1();
        return this.p0.l;
    }

    @Override
    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(TextureView textureView) {
        SurfaceTexture surfaceTexture;
        y1();
        if (textureView == null) {
            y1();
            i1();
            q1(null);
            f1(0, 0);
            return;
        }
        i1();
        this.X = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            xkd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        if (textureView.isAvailable()) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        if (surfaceTexture == null) {
            q1(null);
            f1(0, 0);
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        q1(surface);
        this.U = surface;
        f1(textureView.getWidth(), textureView.getHeight());
    }

    @Override
    public final void stop() {
        y1();
        t1(null);
        mr5 mr5Var = or5.b;
        this.e0 = new t53(this.p0.s, zd9.e);
    }

    @Override
    public final void t() {
        P(0, Integer.MAX_VALUE);
    }

    @Override
    public final void t0(int i, int i2, int i3) {
        boolean z;
        y1();
        if (i >= 0 && i <= i2 && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            zwb y0 = y0();
            this.J++;
            ghc.S(i, min, min2, arrayList);
            mpa mpaVar = this.O;
            mpaVar.getClass();
            this.O = mpaVar;
            dl8 dl8Var = new dl8(arrayList, this.O);
            zj8 zj8Var = this.p0;
            zj8 d1 = d1(zj8Var, dl8Var, Y0(y0, dl8Var, X0(zj8Var), V0(this.p0)));
            mpa mpaVar2 = this.O;
            i84 i84Var = this.l;
            i84Var.getClass();
            i84Var.h.c(19, new e84(i, min, min2, mpaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(k74 k74Var) {
        zj8 zj8Var = this.p0;
        zj8 c = zj8Var.c(zj8Var.b);
        c.q = c.s;
        c.r = 0L;
        zj8 c1 = c1(c, 1);
        if (k74Var != null) {
            c1 = c1.f(k74Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final iw6 u() {
        zwb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        zwb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).h) {
            return true;
        }
        return false;
    }

    public final void u1() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        lk8 lk8Var = this.P;
        String str = ghc.a;
        y74 y74Var = this.f;
        boolean m = y74Var.m();
        boolean c0 = y74Var.c0();
        boolean b1 = y74Var.b1();
        boolean a1 = y74Var.a1();
        boolean P0 = y74Var.P0();
        boolean u0 = y74Var.u0();
        boolean p = y74Var.y0().p();
        kk8 kk8Var = new kk8();
        kk8Var.a.c(this.c.a);
        boolean z7 = !m;
        kk8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        kk8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        kk8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        kk8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        kk8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        kk8Var.a(9, z5);
        kk8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        kk8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        kk8Var.a(12, z8);
        lk8 b = kk8Var.b();
        this.P = b;
        if (!b.equals(lk8Var)) {
            this.m.c(13, new p74(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            q74 q74Var = new q74((byte) 0, z);
            ib6 ib6Var = this.m;
            ib6Var.c(9, q74Var);
            u1();
            ib6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        zj8 zj8Var = this.p0;
        int i3 = zj8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (zj8Var.l == z && i3 == i2 && zj8Var.m == i) {
            return;
        }
        this.J++;
        if (zj8Var.p) {
            zj8Var = zj8Var.a();
        }
        zj8 e = zj8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        w1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final int w() {
        long j;
        if (!m0(16)) {
            return 0;
        }
        long b0 = b0();
        long duration = getDuration();
        if (b0 == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        String str = ghc.a;
        long d = oye.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return ghc.i(sve.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final zj8 zj8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        iw6 iw6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        iw6 iw6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        iw6 iw6Var3;
        Object obj4;
        long j5;
        boolean z5;
        zj8 zj8Var2 = this.p0;
        this.p0 = zj8Var;
        if (!zj8Var.a.p()) {
            if (zj8Var.a.b(zj8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            u1f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", zj8Var.b.a, zj8Var.a.getClass().getName(), Integer.valueOf(zj8Var.a.o())), z5);
        }
        boolean equals = zj8Var2.a.equals(zj8Var.a);
        ywb ywbVar = this.a;
        wwb wwbVar = this.o;
        zwb zwbVar = zj8Var2.a;
        y27 y27Var = zj8Var2.b;
        zwb zwbVar2 = zj8Var.a;
        y27 y27Var2 = zj8Var.b;
        if (zwbVar2.p() && zwbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (zwbVar2.p() != zwbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!zwbVar.m(zwbVar.g(y27Var.a, wwbVar).c, ywbVar, 0L).a.equals(zwbVar2.m(zwbVar2.g(y27Var2.a, wwbVar).c, ywbVar, 0L).a)) {
                if (z) {
                    i5 = 1;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            i5 = 2;
                        }
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                }
                if (!equals) {
                    i5 = 3;
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                } else {
                    nmb.c();
                    return;
                }
            } else if (z && i2 == 0 && y27Var.d < y27Var2.d) {
                pair = new Pair(Boolean.TRUE, 0);
            } else if (z && i2 == 1 && z2) {
                pair = new Pair(Boolean.TRUE, 2);
            } else {
                pair = new Pair(Boolean.FALSE, -1);
            }
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue = ((Integer) pair.second).intValue();
        if (booleanValue) {
            if (!zj8Var.a.p()) {
                iw6Var = zj8Var.a.m(zj8Var.a.g(zj8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                iw6Var = null;
            }
            this.o0 = qw6.M;
        } else {
            iw6Var = null;
        }
        if (booleanValue || !zj8Var2.j.equals(zj8Var.j)) {
            ow6 a = this.o0.a();
            List list = zj8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                fj7 fj7Var = (fj7) list.get(i12);
                int i13 = i4;
                while (true) {
                    dj7[] dj7VarArr = fj7Var.a;
                    if (i13 < dj7VarArr.length) {
                        dj7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new qw6(a);
        }
        qw6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (zj8Var2.l != zj8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (zj8Var2.e != zj8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (zj8Var2.g != zj8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new f51(zj8Var, i));
        }
        if (z) {
            wwb wwbVar2 = new wwb();
            if (!zj8Var2.a.p()) {
                Object obj5 = zj8Var2.b.a;
                zj8Var2.a.g(obj5, wwbVar2);
                int i14 = wwbVar2.c;
                int b = zj8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = zj8Var2.a.m(i14, this.a, 0L).a;
                iw6Var2 = this.a.b;
                obj2 = obj5;
                i10 = i14;
                i11 = b;
            } else {
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                i10 = i3;
                i11 = i10;
                obj = null;
                iw6Var2 = null;
                obj2 = null;
            }
            y27 y27Var3 = zj8Var2.b;
            if (i2 == 0) {
                boolean c = y27Var3.c();
                y27 y27Var4 = zj8Var2.b;
                if (c) {
                    j4 = wwbVar2.a(y27Var4.b, y27Var4.c);
                    Z0 = Z0(zj8Var2);
                } else if (y27Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = wwbVar2.e;
                    j3 = wwbVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (y27Var3.c()) {
                j4 = zj8Var2.s;
                Z0 = Z0(zj8Var2);
            } else {
                j2 = wwbVar2.e;
                j3 = zj8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = ghc.i0(j4);
            long i02 = ghc.i0(Z0);
            y27 y27Var5 = zj8Var2.b;
            ok8 ok8Var = new ok8(obj, i10, iw6Var2, obj2, i11, i0, i02, y27Var5.b, y27Var5.c);
            ywb ywbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                zj8 zj8Var3 = this.p0;
                Object obj6 = zj8Var3.b.a;
                zj8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, ywbVar2, 0L).a;
                iw6Var3 = ywbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                iw6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = ghc.i0(j);
            if (this.p0.b.c()) {
                j5 = ghc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            y27 y27Var6 = this.p0.b;
            this.m.c(11, new r74(i2, ok8Var, new ok8(obj3, l0, iw6Var3, obj4, i15, i03, j5, y27Var6.b, y27Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new vg(iw6Var, intValue, (byte) 8));
        }
        if (zj8Var2.f != zj8Var.f) {
            this.m.c(10, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
            if (zj8Var.f != null) {
                this.m.c(10, new fb6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        zj8 zj8Var4 = zj8Var;
                        nk8 nk8Var = (nk8) obj8;
                        switch (b2) {
                            case 0:
                                nk8Var.d(zj8Var4.g);
                                nk8Var.o(zj8Var4.g);
                                return;
                            case 1:
                                nk8Var.H(zj8Var4.e, zj8Var4.l);
                                return;
                            case 2:
                                nk8Var.t(zj8Var4.e);
                                return;
                            case 3:
                                nk8Var.p(zj8Var4.m, zj8Var4.l);
                                return;
                            case 4:
                                nk8Var.b(zj8Var4.n);
                                return;
                            case 5:
                                nk8Var.P(zj8Var4.m());
                                return;
                            case 6:
                                nk8Var.J(zj8Var4.o);
                                return;
                            case 7:
                                nk8Var.E(zj8Var4.f);
                                return;
                            case 8:
                                nk8Var.F(zj8Var4.f);
                                return;
                            default:
                                nk8Var.z((f7c) zj8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        d7c d7cVar = zj8Var2.i;
        d7c d7cVar2 = zj8Var.i;
        if (d7cVar != d7cVar2) {
            se3 se3Var = this.i;
            se3Var.getClass();
            se3Var.c = (ow4) d7cVar2.f;
            this.m.c(2, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ov3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || zj8Var2.m != zj8Var.m) {
            this.m.c(5, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (zj8Var2.n != zj8Var.n) {
            this.m.c(6, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (zj8Var2.m() != zj8Var.m()) {
            this.m.c(7, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!zj8Var2.o.equals(zj8Var.o)) {
            this.m.c(12, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    zj8 zj8Var4 = zj8Var;
                    nk8 nk8Var = (nk8) obj8;
                    switch (b2) {
                        case 0:
                            nk8Var.d(zj8Var4.g);
                            nk8Var.o(zj8Var4.g);
                            return;
                        case 1:
                            nk8Var.H(zj8Var4.e, zj8Var4.l);
                            return;
                        case 2:
                            nk8Var.t(zj8Var4.e);
                            return;
                        case 3:
                            nk8Var.p(zj8Var4.m, zj8Var4.l);
                            return;
                        case 4:
                            nk8Var.b(zj8Var4.n);
                            return;
                        case 5:
                            nk8Var.P(zj8Var4.m());
                            return;
                        case 6:
                            nk8Var.J(zj8Var4.o);
                            return;
                        case 7:
                            nk8Var.E(zj8Var4.f);
                            return;
                        case 8:
                            nk8Var.F(zj8Var4.f);
                            return;
                        default:
                            nk8Var.z((f7c) zj8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (zj8Var2.p != zj8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((t74) it.next()).a.x1();
            }
        }
    }

    @Override
    public final long x() {
        y1();
        return this.n0;
    }

    @Override
    public final int x0() {
        y1();
        return this.H;
    }

    public final void x1() {
        int h = h();
        is5 is5Var = this.A;
        utc utcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    nmb.c();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                utcVar.c(z);
                is5Var.a(s());
                return;
            }
        }
        utcVar.c(false);
        is5Var.a(false);
    }

    @Override
    public final void y(nk8 nk8Var) {
        nk8Var.getClass();
        this.m.a(nk8Var);
    }

    @Override
    public final zwb y0() {
        y1();
        return this.p0.a;
    }

    public final void y1() {
        IllegalStateException illegalStateException;
        this.d.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = ghc.a;
            Locale locale = Locale.US;
            String j = m00.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                xkd.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            nmb.g(j);
        }
    }

    @Override
    public final long z() {
        zwb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return ghc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
