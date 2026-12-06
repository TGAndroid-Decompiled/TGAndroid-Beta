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
public final class x84 implements xm8 {
    public final st5 A;
    public final short B;
    public final yx4 C;
    public final ta0 D;
    public final w84 E;
    public final e27 F;
    public final e27 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final h2a M;
    public d6a N;
    public zra O;
    public tm8 P;
    public by6 Q;
    public by6 R;
    public or4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public gua Z;
    public final tzb a;
    public t00 a0;
    public final v9c b;
    public float b0;
    public final tm8 c;
    public float c0;
    public final ot2 d;
    public boolean d0;
    public final Context e;
    public q63 e0;
    public final x84 f;
    public final boolean f0;
    public final yh0[] g;
    public boolean g0;
    public final yh0[] h;
    public final int h0;
    public final rf3 i;
    public boolean i0;
    public final oob j;
    public final bh3 j0;
    public final o84 k;
    public foc k0;
    public final h94 l;
    public final short l0;
    public final sc6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final rzb o;
    public by6 o0;
    public final ArrayList p;
    public hm8 p0;
    public final boolean q;
    public int q0;
    public final i47 r;
    public long r0;
    public final ic3 s;
    public kg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final pc3 u;
    public final mob v;
    public final s84 w;
    public final t84 x;
    public final dl4 y;
    public final qwc z;

    static {
        ux6.a("media3.exoplayer");
    }

    public x84(k84 k84Var) {
        boolean z;
        int i;
        byte b;
        x84 x84Var;
        boolean z2;
        w84 w84Var;
        x84 obj = new Object();
        obj.a = new tzb();
        obj.t0 = new ArrayList();
        obj.d = new ot2();
        try {
            vnd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + dkc.a + "]");
            Context context = k84Var.a;
            mob mobVar = k84Var.b;
            obj.e = context.getApplicationContext();
            k84Var.h.getClass();
            obj.s = new ic3(mobVar);
            obj.h0 = k84Var.j;
            obj.a0 = k84Var.k;
            obj.Y = k84Var.l;
            obj.d0 = false;
            obj.B = k84Var.u;
            s84 s84Var = new s84(obj);
            obj.w = s84Var;
            obj.x = new Object();
            yh0[] d = ((te3) k84Var.c.get()).d(new Handler(k84Var.i), s84Var, s84Var, s84Var, s84Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
            obj.h = new yh0[d.length];
            int i2 = 0;
            while (true) {
                yh0[] yh0VarArr = obj.h;
                if (i2 >= yh0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                yh0VarArr[i2] = null;
                i2++;
            }
            rf3 rf3Var = (rf3) k84Var.e.get();
            obj.i = rf3Var;
            obj.r = (i47) k84Var.d.get();
            pc3 d2 = pc3.d(k84Var.g.b);
            obj.u = d2;
            obj.q = k84Var.m;
            obj.N = k84Var.n;
            obj.l0 = k84Var.p;
            obj.m0 = k84Var.q;
            obj.n0 = k84Var.r;
            obj.M = k84Var.o;
            Looper looper = k84Var.i;
            obj.t = looper;
            obj.v = mobVar;
            obj.f = obj;
            obj.m = new sc6(new CopyOnWriteArraySet(), looper, looper.getThread(), mobVar, new du3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new zra();
            yh0[] yh0VarArr2 = obj.g;
            v9c v9cVar = new v9c(new qh9[yh0VarArr2.length], new j94[yh0VarArr2.length], x9c.b, null);
            obj.b = v9cVar;
            obj.o = new rzb();
            sm8 sm8Var = new sm8();
            sm8Var.a.e(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            rf3Var.getClass();
            sm8Var.a(29, true);
            tm8 b3 = sm8Var.b();
            obj.c = b3;
            sm8 sm8Var2 = new sm8();
            r41 r41Var = sm8Var2.a;
            r41Var.c(b3.a);
            r41Var.b(4);
            r41Var.b(10);
            obj.P = sm8Var2.b();
            obj.j = mobVar.a(looper, null);
            o84 o84Var = new o84(obj, (byte) 0);
            obj.k = o84Var;
            obj.p0 = hm8.k(v9cVar);
            obj.s.W(obj, looper);
            cn8 cn8Var = new cn8(k84Var.B);
            h94 h94Var = new h94(obj.e, obj.g, obj.h, rf3Var, v9cVar, (je3) k84Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, k84Var.s, k84Var.t, k84Var.C, looper, mobVar, o84Var, cn8Var, obj.x, k84Var.D);
            oob oobVar = h94Var.h;
            obj.l = h94Var;
            Looper looper2 = h94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            by6 by6Var = by6.M;
            obj.Q = by6Var;
            obj.R = by6Var;
            obj.o0 = by6Var;
            obj.q0 = -1;
            obj.e0 = q63.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = k84Var.z;
                    oob a = mobVar.a(h94Var.r, null);
                    i = i3;
                    b = 1;
                    zg zgVar = new zg(context2, z3, (Object) obj, cn8Var, (byte) 17);
                    x84Var = obj;
                    a.e(zgVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                x84Var = obj;
            }
            x84 x84Var2 = x84Var;
            try {
                yx4 yx4Var = new yx4((Object) 0, looper2, looper, mobVar, new o84(x84Var, b));
                x84Var2.C = yx4Var;
                yx4Var.m(new dy3(x84Var2, (byte) 10));
                Context context3 = k84Var.a;
                Looper looper3 = k84Var.i;
                s84 s84Var2 = x84Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = mobVar.a(looper2, null);
                obj2.c = new u00(obj2, mobVar.a(looper3, null), s84Var2);
                x84Var2.y = obj2;
                obj2.G();
                if (k84Var.v != Integer.MAX_VALUE && k84Var.w != Integer.MAX_VALUE && k84Var.x != Integer.MAX_VALUE && k84Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                qwc qwcVar = new qwc(context, looper2, mobVar);
                x84Var2.z = qwcVar;
                if (qwcVar.a != z2) {
                    qwcVar.a = z2;
                    qwcVar.b(z2, qwcVar.b);
                }
                x84Var2.A = new st5(context, looper2, mobVar);
                x84Var2.j0 = bh3.c;
                x84Var2.k0 = foc.d;
                x84Var2.Z = gua.c;
                if (i >= 34) {
                    w84Var = new w84(x84Var2, context);
                } else {
                    w84Var = null;
                }
                x84Var2.E = w84Var;
                x84Var2.F = new e27((byte) 24);
                x84Var2.G = new e27((byte) 24);
                obj = x84Var2;
                obj.D = new ta0(obj, x84Var2.w, x84Var2.v, k84Var.v, k84Var.w, k84Var.x, k84Var.y);
                oobVar.c(38, obj.M).b();
                t00 t00Var = obj.a0;
                oobVar.getClass();
                nob d3 = oob.d();
                d3.a = oobVar.a.obtainMessage(31, 0, 0, t00Var);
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
                obj = x84Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(hm8 hm8Var) {
        tzb tzbVar = new tzb();
        rzb rzbVar = new rzb();
        hm8Var.a.g(hm8Var.b.a, rzbVar);
        long j = hm8Var.c;
        if (j == -9223372036854775807L) {
            return hm8Var.a.m(rzbVar.c, tzbVar, 0L).k;
        }
        return rzbVar.e + j;
    }

    public static hm8 c1(hm8 hm8Var, int i) {
        hm8 h = hm8Var.h(i);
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
        hm8 hm8Var = this.p0;
        return hm8Var.a.b(hm8Var.b.a);
    }

    @Override
    public final void A0(int i, tx6 tx6Var) {
        r0(ys5.u(tx6Var), i, i + 1);
    }

    @Override
    public final foc B() {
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
    public final void D0(tx6 tx6Var) {
        N0(ys5.u(tx6Var));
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
    public final t00 F() {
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
    public final u9c G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final bh3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        hm8 hm8Var = this.p0;
        long j = 0;
        if (hm8Var.k.d != hm8Var.b.d) {
            return dkc.i0(hm8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = hm8Var.q;
        if (this.p0.k.c()) {
            hm8 hm8Var2 = this.p0;
            hm8Var2.a.g(hm8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        hm8 hm8Var3 = this.p0;
        uzb uzbVar = hm8Var3.a;
        Object obj = hm8Var3.k.a;
        rzb rzbVar = this.o;
        uzbVar.g(obj, rzbVar);
        return dkc.i0(j + rzbVar.e);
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
                uzb y0 = y0();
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
    public final void M(u9c u9cVar) {
        y1();
        rf3 rf3Var = this.i;
        rf3Var.getClass();
        u9c G0 = G0();
        if (!u9cVar.equals(rf3Var.f)) {
            rf3Var.m(u9cVar);
        }
        if (!G0.equals(u9cVar)) {
            this.m.e(19, new ow3(u9cVar, (byte) 10));
        }
    }

    @Override
    public final by6 M0() {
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
        u4f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            hm8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        uzb y0 = y0();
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
        u4f.f(z);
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
        float h = dkc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new n84(h, (byte) 0));
    }

    public final hm8 R0(hm8 hm8Var, int i, List list) {
        uzb uzbVar = hm8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                v47 v47Var = new v47((uh0) list.get(i2), this.q);
                arrayList.add(v47Var);
                arrayList2.add(i2 + i, new u84(v47Var.b, v47Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                ln8 ln8Var = new ln8(arrayList2, this.O);
                hm8 d1 = d1(hm8Var, ln8Var, Y0(uzbVar, ln8Var, X0(hm8Var), V0(hm8Var)));
                zra zraVar = this.O;
                oob oobVar = this.l.h;
                c94 c94Var = new c94(arrayList, zraVar, -1, -9223372036854775807L);
                oobVar.getClass();
                nob d = oob.d();
                d.a = oobVar.a.obtainMessage(18, i, 0, c94Var);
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

    public final by6 S0() {
        boolean z;
        uzb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        tx6 tx6Var = y0.m(l0(), this.a, 0L).b;
        zx6 a = this.o0.a();
        by6 by6Var = tx6Var.d;
        if (by6Var != null) {
            ys5 ys5Var = by6Var.L;
            byte[] bArr = by6Var.k;
            CharSequence charSequence = by6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = by6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = by6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = by6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = by6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = by6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = by6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = by6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                u4f.f(z);
                a.h = l;
            }
            u99 u99Var = by6Var.i;
            if (u99Var != null) {
                a.i = u99Var;
            }
            u99 u99Var2 = by6Var.j;
            if (u99Var2 != null) {
                a.j = u99Var2;
            }
            Uri uri = by6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, by6Var.m);
                a.l = by6Var.l;
            }
            Integer num = by6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = by6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = by6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = by6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = by6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = by6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = by6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = by6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = by6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = by6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = by6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = by6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = by6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = by6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = by6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = by6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = by6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = by6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = by6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = by6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = by6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = by6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = by6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!ys5Var.isEmpty()) {
                a.K = ys5.q(ys5Var);
            }
        }
        return new by6(a);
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
            arrayList.add(this.r.d((tx6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final j84 U() {
        y1();
        return this.p0.f;
    }

    public final gn8 U0(fn8 fn8Var) {
        int X0 = X0(this.p0);
        uzb uzbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        h94 h94Var = this.l;
        return new gn8(h94Var, fn8Var, uzbVar, X0, h94Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(hm8 hm8Var) {
        j47 j47Var = hm8Var.b;
        long j = hm8Var.c;
        uzb uzbVar = hm8Var.a;
        if (j47Var.c()) {
            Object obj = hm8Var.b.a;
            rzb rzbVar = this.o;
            uzbVar.g(obj, rzbVar);
            if (j == -9223372036854775807L) {
                return dkc.i0(uzbVar.m(X0(hm8Var), this.a, 0L).k);
            }
            return dkc.i0(j) + dkc.i0(rzbVar.e);
        }
        return dkc.i0(W0(hm8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(hm8 hm8Var) {
        long j;
        if (hm8Var.a.p()) {
            return dkc.T(this.r0);
        }
        if (hm8Var.p) {
            j = hm8Var.l();
        } else {
            j = hm8Var.s;
        }
        if (hm8Var.b.c()) {
            return j;
        }
        uzb uzbVar = hm8Var.a;
        Object obj = hm8Var.b.a;
        rzb rzbVar = this.o;
        uzbVar.g(obj, rzbVar);
        return j + rzbVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(hm8 hm8Var) {
        if (hm8Var.a.p()) {
            return this.q0;
        }
        return hm8Var.a.g(hm8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(uzb uzbVar, ln8 ln8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!uzbVar.p() && !ln8Var.p()) {
            Pair i3 = uzbVar.i(this.a, this.o, i, dkc.T(j));
            Object obj = i3.first;
            if (ln8Var.b(obj) != -1) {
                return i3;
            }
            int T = h94.T(this.a, this.o, this.H, this.I, obj, uzbVar, ln8Var);
            if (T != -1) {
                tzb tzbVar = this.a;
                ln8Var.m(T, tzbVar, 0L);
                return e1(ln8Var, T, dkc.i0(tzbVar.k));
            }
            return e1(ln8Var, -1, -9223372036854775807L);
        }
        if (uzbVar.p() || !ln8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(ln8Var, i2, j2);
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
        hm8 hm8Var = this.p0;
        if (hm8Var.e != 1) {
            return;
        }
        hm8 f = hm8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        hm8 c1 = c1(f, i);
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
        uzb y0 = y0();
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
            hm8 hm8Var = this.p0;
            if (hm8Var.k.equals(hm8Var.b)) {
                return dkc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        uzb y0 = y0();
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
    public final void c(im8 im8Var) {
        y1();
        if (this.p0.o.equals(im8Var)) {
            return;
        }
        hm8 g = this.p0.g(im8Var);
        this.J++;
        this.l.h.c(4, im8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        uzb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(float f) {
        c(new im8(f, j().b));
    }

    @Override
    public final void d0() {
        int e;
        uzb y0 = y0();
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

    public final hm8 d1(hm8 hm8Var, uzb uzbVar, Pair pair) {
        boolean z;
        j47 j47Var;
        m9c m9cVar;
        v9c v9cVar;
        List list;
        int i;
        long j;
        if (!uzbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        u4f.f(z);
        uzb uzbVar2 = hm8Var.a;
        long V0 = V0(hm8Var);
        hm8 j2 = hm8Var.j(uzbVar);
        if (uzbVar.p()) {
            j47 j47Var2 = hm8.u;
            long T = dkc.T(this.r0);
            m9c m9cVar2 = m9c.d;
            v9c v9cVar2 = this.b;
            ws5 ws5Var = ys5.b;
            hm8 c = j2.d(j47Var2, T, T, T, 0L, m9cVar2, v9cVar2, ig9.e).c(j47Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = dkc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            j47Var = new j47(pair.first);
        } else {
            j47Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = dkc.T(V0);
        if (!uzbVar2.p()) {
            T2 -= uzbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == uzbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = uzbVar.b(j2.k.a);
                if (b != -1 && uzbVar.f(b, this.o, false).c == uzbVar.g(j47Var.a, this.o).c) {
                    return j2;
                }
                uzbVar.g(j47Var.a, this.o);
                boolean c2 = j47Var.c();
                rzb rzbVar = this.o;
                if (c2) {
                    j = rzbVar.a(j47Var.b, j47Var.c);
                } else {
                    j = rzbVar.d;
                }
                j47 j47Var3 = j47Var;
                hm8 c3 = j2.d(j47Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(j47Var3);
                c3.q = j;
                return c3;
            }
            j47 j47Var4 = j47Var;
            u4f.p(!j47Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            hm8 d = j2.d(j47Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        j47 j47Var5 = j47Var;
        u4f.p(!j47Var5.c());
        if (!equals) {
            m9cVar = m9c.d;
            v9cVar = this.b;
            ws5 ws5Var2 = ys5.b;
            list = ig9.e;
        } else {
            m9cVar = j2.h;
            v9cVar = j2.i;
            list = j2.j;
        }
        hm8 c4 = j2.d(j47Var5, longValue, longValue, longValue, 0L, m9cVar, v9cVar, list).c(j47Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean e() {
        y1();
        return this.p0.g;
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(uzb uzbVar, int i, long j) {
        if (uzbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= uzbVar.o()) {
            i = uzbVar.a(this.I);
            j = dkc.i0(uzbVar.m(i, this.a, 0L).k);
        }
        return uzbVar.i(this.a, this.o, i, dkc.T(j));
    }

    @Override
    public final void f(long j) {
        k1(j);
    }

    @Override
    public final x9c f0() {
        y1();
        return (x9c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        gua guaVar = this.Z;
        if (i == guaVar.a && i2 == guaVar.b) {
            return;
        }
        this.Z = new gua(i, i2);
        kg2 kg2Var = this.s0;
        if (kg2Var != null) {
            kg2Var.execute(new tt(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new pm0(i, i2, (byte) 1));
        m1(2, 14, new gua(i, i2));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final by6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        vnd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + dkc.a + "] [" + ux6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.c(false);
        w84 w84Var = this.E;
        if (w84Var != null && Build.VERSION.SDK_INT >= 34) {
            w84Var.a();
        }
        ta0 ta0Var = this.D;
        ((oob) ta0Var.f).f();
        ((x84) ta0Var.a).p0((e40) ta0Var.b);
        h94 h94Var = this.l;
        if (!h94Var.a0 && h94Var.r.getThread().isAlive()) {
            h94Var.a0 = true;
            ot2 ot2Var = new ot2(h94Var.F);
            h94Var.h.c(7, ot2Var).b();
            z = ot2Var.c(h94Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new du3((byte) 17));
        }
        this.m.d();
        this.j.f();
        pc3 pc3Var = this.u;
        ic3 ic3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) pc3Var.c.a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            mf0 mf0Var = (mf0) it.next();
            if (mf0Var.b == ic3Var) {
                mf0Var.c = true;
                copyOnWriteArrayList.remove(mf0Var);
            }
        }
        hm8 hm8Var = this.p0;
        if (hm8Var.p) {
            hm8Var = hm8Var.a();
            this.p0 = hm8Var;
        }
        hm8 c1 = c1(hm8Var, 1);
        this.p0 = c1;
        hm8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        ic3 ic3Var2 = this.s;
        oob oobVar = ic3Var2.n;
        oobVar.getClass();
        oobVar.e(new ge2(ic3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = q63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            hm8 hm8Var2 = this.p0;
            if (hm8Var2.a.b(hm8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            hm8 hm8Var3 = this.p0;
            u4f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", hm8Var3.b.a, hm8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            hm8 hm8Var = this.p0;
            j47 j47Var = hm8Var.b;
            uzb uzbVar = hm8Var.a;
            Object obj = j47Var.a;
            rzb rzbVar = this.o;
            uzbVar.g(obj, rzbVar);
            return dkc.i0(rzbVar.a(j47Var.b, j47Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final q63 h0() {
        y1();
        return this.e0;
    }

    public final hm8 h1(hm8 hm8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(hm8Var);
        long V0 = V0(hm8Var);
        uzb uzbVar = hm8Var.a;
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
        zra zraVar = this.O;
        int i4 = i2 - i;
        int[] iArr = zraVar.b;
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
        this.O = new zra(iArr2, new Random(zraVar.a.nextLong()));
        ln8 ln8Var = new ln8(arrayList, this.O);
        hm8 d1 = d1(hm8Var, ln8Var, Y0(uzbVar, ln8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (h94.T(this.a, this.o, this.H, this.I, hm8Var.b.a, uzbVar, ln8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        zra zraVar2 = this.O;
        oob oobVar = this.l.h;
        oobVar.getClass();
        nob d = oob.d();
        d.a = oobVar.a.obtainMessage(20, i, i2, zraVar2);
        d.b();
        return d1;
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(t00 t00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, t00Var);
        sc6 sc6Var = this.m;
        if (!equals) {
            this.a0 = t00Var;
            m1(1, 3, t00Var);
            sc6Var.c(20, new ow3(t00Var, (byte) 9));
        }
        t00 t00Var2 = this.a0;
        oob oobVar = this.l.h;
        oobVar.getClass();
        nob d = oob.d();
        d.a = oobVar.a.obtainMessage(31, z ? 1 : 0, 0, t00Var2);
        d.b();
        sc6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        s84 s84Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != s84Var) {
                vnd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(s84Var);
            this.V = null;
        }
    }

    @Override
    public final im8 j() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void j0(by6 by6Var) {
        y1();
        by6Var.getClass();
        if (by6Var.equals(this.R)) {
            return;
        }
        this.R = by6Var;
        this.m.e(15, new o84(this, (byte) 3));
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
            u4f.f(z2);
            uzb uzbVar = this.p0.a;
            if (!uzbVar.p() && i >= uzbVar.o()) {
                return;
            }
            ic3 ic3Var = this.s;
            if (!ic3Var.r) {
                ik Q = ic3Var.Q();
                ic3Var.r = true;
                ic3Var.V(Q, -1, new yv2(Q, (byte) 15));
            }
            this.J++;
            if (m()) {
                vnd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                e94 e94Var = new e94(this.p0);
                e94Var.a(1);
                x84 x84Var = this.k.b;
                x84Var.j.e(new h24(x84Var, e94Var, (byte) 8));
                return;
            }
            hm8 hm8Var = this.p0;
            int i2 = hm8Var.e;
            if (i2 == 3 || (i2 == 4 && !uzbVar.p())) {
                hm8Var = this.p0.h(2);
            }
            int l0 = l0();
            hm8 d1 = d1(hm8Var, uzbVar, e1(uzbVar, i, j));
            this.l.h.c(3, new g94(uzbVar, i, dkc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return dkc.i0(W0(this.p0));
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
        uzb y0 = y0();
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
        yh0[] yh0VarArr;
        yh0[] yh0VarArr2;
        for (yh0 yh0Var : this.g) {
            if (i == -1 || yh0Var.b == i) {
                gn8 U0 = U0(yh0Var);
                u4f.p(!U0.f);
                U0.c = i2;
                u4f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (yh0 yh0Var2 : this.h) {
            if (yh0Var2 != null && (i == -1 || yh0Var2.b == i)) {
                gn8 U02 = U0(yh0Var2);
                u4f.p(!U02.f);
                U02.c = i2;
                u4f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        uzb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        tzb tzbVar = this.a;
        if (y0.m(l0, tzbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (dkc.E(tzbVar.f) - tzbVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            me meVar = new me(i, (byte) 3);
            sc6 sc6Var = this.m;
            sc6Var.c(8, meVar);
            u1();
            sc6Var.b();
        }
    }

    public final void n1(uh0 uh0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(uh0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return dkc.i0(this.p0.r);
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
            v47 v47Var = new v47((uh0) list.get(i3), this.q);
            arrayList2.add(v47Var);
            arrayList.add(i3, new u84(v47Var.b, v47Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        ln8 ln8Var = new ln8(arrayList, this.O);
        boolean p = ln8Var.p();
        int i4 = ln8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = ln8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        hm8 d1 = d1(this.p0, ln8Var, e1(ln8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!ln8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        hm8 c1 = c1(d1, i5);
        this.l.h.c(17, new c94(arrayList2, this.O, i2, dkc.T(j2))).b();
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
    public final void p0(vm8 vm8Var) {
        boolean z;
        y1();
        vm8Var.getClass();
        sc6 sc6Var = this.m;
        if (sc6Var.i) {
            if (Thread.currentThread() == sc6Var.a) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = sc6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            if (rc6Var.a.equals(vm8Var)) {
                qc6 qc6Var = sc6Var.c;
                rc6Var.d = true;
                if (qc6Var != null && rc6Var.c) {
                    rc6Var.c = false;
                    qc6Var.f(rc6Var.a, rc6Var.b.g());
                }
                copyOnWriteArraySet.remove(rc6Var);
            }
        }
    }

    public final void p1(d6a d6aVar) {
        y1();
        if (d6aVar == null) {
            d6aVar = d6a.f;
        }
        if (!this.N.equals(d6aVar)) {
            this.N = d6aVar;
            this.l.h.c(5, d6aVar).b();
        }
    }

    @Override
    public final tm8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(tx6 tx6Var) {
        N0(ys5.u(tx6Var));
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
        h94 h94Var = this.l;
        if (!h94Var.a0 && h94Var.r.getThread().isAlive()) {
            ot2 ot2Var = new ot2(h94Var.F);
            h94Var.h.c(30, new Pair(surface, ot2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = ot2Var.c(j);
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
            t1(new j84(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(tx6 tx6Var, long j) {
        T(ys5.u(tx6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        f0c f0cVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((u84) arrayList.get(i3)).b.k.a((tx6) list.get(i3 - i))) {
                }
            }
            this.J++;
            oob oobVar = this.l.h;
            oobVar.getClass();
            nob d = oob.d();
            d.a = oobVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                u84 u84Var = (u84) arrayList.get(i4);
                uzb uzbVar = u84Var.c;
                tx6 tx6Var = (tx6) list.get(i4 - i);
                if (uzbVar instanceof f0c) {
                    f0cVar = new f0c(((f0c) uzbVar).e, tx6Var);
                } else {
                    f0cVar = new f0c(uzbVar, tx6Var);
                }
                u84Var.c = f0cVar;
            }
            w1(this.p0.j(new ln8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        hm8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            vnd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        ws5 ws5Var = ys5.b;
        this.e0 = new q63(this.p0.s, ig9.e);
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
        u4f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            uzb y0 = y0();
            this.J++;
            dkc.S(i, min, min2, arrayList);
            zra zraVar = this.O;
            zraVar.getClass();
            this.O = zraVar;
            ln8 ln8Var = new ln8(arrayList, this.O);
            hm8 hm8Var = this.p0;
            hm8 d1 = d1(hm8Var, ln8Var, Y0(y0, ln8Var, X0(hm8Var), V0(this.p0)));
            zra zraVar2 = this.O;
            h94 h94Var = this.l;
            h94Var.getClass();
            h94Var.h.c(19, new d94(i, min, min2, zraVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(j84 j84Var) {
        hm8 hm8Var = this.p0;
        hm8 c = hm8Var.c(hm8Var.b);
        c.q = c.s;
        c.r = 0L;
        hm8 c1 = c1(c, 1);
        if (j84Var != null) {
            c1 = c1.f(j84Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final tx6 u() {
        uzb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        uzb y0 = y0();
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
        tm8 tm8Var = this.P;
        String str = dkc.a;
        x84 x84Var = this.f;
        boolean m = x84Var.m();
        boolean c0 = x84Var.c0();
        boolean b1 = x84Var.b1();
        boolean a1 = x84Var.a1();
        boolean P0 = x84Var.P0();
        boolean u0 = x84Var.u0();
        boolean p = x84Var.y0().p();
        sm8 sm8Var = new sm8();
        sm8Var.a.c(this.c.a);
        boolean z7 = !m;
        sm8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        sm8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        sm8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        sm8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        sm8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        sm8Var.a(9, z5);
        sm8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        sm8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        sm8Var.a(12, z8);
        tm8 b = sm8Var.b();
        this.P = b;
        if (!b.equals(tm8Var)) {
            this.m.c(13, new o84(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            p84 p84Var = new p84((byte) 0, z);
            sc6 sc6Var = this.m;
            sc6Var.c(9, p84Var);
            u1();
            sc6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        hm8 hm8Var = this.p0;
        int i3 = hm8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (hm8Var.l == z && i3 == i2 && hm8Var.m == i) {
            return;
        }
        this.J++;
        if (hm8Var.p) {
            hm8Var = hm8Var.a();
        }
        hm8 e = hm8Var.e(i, i2, z);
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
        String str = dkc.a;
        long d = k1f.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return dkc.i(oye.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final hm8 hm8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        tx6 tx6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        tx6 tx6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        tx6 tx6Var3;
        Object obj4;
        long j5;
        boolean z5;
        hm8 hm8Var2 = this.p0;
        this.p0 = hm8Var;
        if (!hm8Var.a.p()) {
            if (hm8Var.a.b(hm8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            u4f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", hm8Var.b.a, hm8Var.a.getClass().getName(), Integer.valueOf(hm8Var.a.o())), z5);
        }
        boolean equals = hm8Var2.a.equals(hm8Var.a);
        tzb tzbVar = this.a;
        rzb rzbVar = this.o;
        uzb uzbVar = hm8Var2.a;
        j47 j47Var = hm8Var2.b;
        uzb uzbVar2 = hm8Var.a;
        j47 j47Var2 = hm8Var.b;
        if (uzbVar2.p() && uzbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (uzbVar2.p() != uzbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!uzbVar.m(uzbVar.g(j47Var.a, rzbVar).c, tzbVar, 0L).a.equals(uzbVar2.m(uzbVar2.g(j47Var2.a, rzbVar).c, tzbVar, 0L).a)) {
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
                    fpb.b();
                    return;
                }
            } else if (z && i2 == 0 && j47Var.d < j47Var2.d) {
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
            if (!hm8Var.a.p()) {
                tx6Var = hm8Var.a.m(hm8Var.a.g(hm8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                tx6Var = null;
            }
            this.o0 = by6.M;
        } else {
            tx6Var = null;
        }
        if (booleanValue || !hm8Var2.j.equals(hm8Var.j)) {
            zx6 a = this.o0.a();
            List list = hm8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                rk7 rk7Var = (rk7) list.get(i12);
                int i13 = i4;
                while (true) {
                    pk7[] pk7VarArr = rk7Var.a;
                    if (i13 < pk7VarArr.length) {
                        pk7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new by6(a);
        }
        by6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (hm8Var2.l != hm8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (hm8Var2.e != hm8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (hm8Var2.g != hm8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new x51(hm8Var, i));
        }
        if (z) {
            rzb rzbVar2 = new rzb();
            if (!hm8Var2.a.p()) {
                Object obj5 = hm8Var2.b.a;
                hm8Var2.a.g(obj5, rzbVar2);
                int i14 = rzbVar2.c;
                int b = hm8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = hm8Var2.a.m(i14, this.a, 0L).a;
                tx6Var2 = this.a.b;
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
                tx6Var2 = null;
                obj2 = null;
            }
            j47 j47Var3 = hm8Var2.b;
            if (i2 == 0) {
                boolean c = j47Var3.c();
                j47 j47Var4 = hm8Var2.b;
                if (c) {
                    j4 = rzbVar2.a(j47Var4.b, j47Var4.c);
                    Z0 = Z0(hm8Var2);
                } else if (j47Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = rzbVar2.e;
                    j3 = rzbVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (j47Var3.c()) {
                j4 = hm8Var2.s;
                Z0 = Z0(hm8Var2);
            } else {
                j2 = rzbVar2.e;
                j3 = hm8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = dkc.i0(j4);
            long i02 = dkc.i0(Z0);
            j47 j47Var5 = hm8Var2.b;
            wm8 wm8Var = new wm8(obj, i10, tx6Var2, obj2, i11, i0, i02, j47Var5.b, j47Var5.c);
            tzb tzbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                hm8 hm8Var3 = this.p0;
                Object obj6 = hm8Var3.b.a;
                hm8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, tzbVar2, 0L).a;
                tx6Var3 = tzbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                tx6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = dkc.i0(j);
            if (this.p0.b.c()) {
                j5 = dkc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            j47 j47Var6 = this.p0.b;
            this.m.c(11, new q84(i2, wm8Var, new wm8(obj3, l0, tx6Var3, obj4, i15, i03, j5, j47Var6.b, j47Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new kh(tx6Var, intValue, (byte) 8));
        }
        if (hm8Var2.f != hm8Var.f) {
            this.m.c(10, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
            if (hm8Var.f != null) {
                this.m.c(10, new pc6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        hm8 hm8Var4 = hm8Var;
                        vm8 vm8Var = (vm8) obj8;
                        switch (b2) {
                            case 0:
                                vm8Var.f(hm8Var4.g);
                                vm8Var.o(hm8Var4.g);
                                return;
                            case 1:
                                vm8Var.H(hm8Var4.e, hm8Var4.l);
                                return;
                            case 2:
                                vm8Var.t(hm8Var4.e);
                                return;
                            case 3:
                                vm8Var.p(hm8Var4.m, hm8Var4.l);
                                return;
                            case 4:
                                vm8Var.c(hm8Var4.n);
                                return;
                            case 5:
                                vm8Var.P(hm8Var4.m());
                                return;
                            case 6:
                                vm8Var.J(hm8Var4.o);
                                return;
                            case 7:
                                vm8Var.E(hm8Var4.f);
                                return;
                            case 8:
                                vm8Var.F(hm8Var4.f);
                                return;
                            default:
                                vm8Var.z((x9c) hm8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        v9c v9cVar = hm8Var2.i;
        v9c v9cVar2 = hm8Var.i;
        if (v9cVar != v9cVar2) {
            rf3 rf3Var = this.i;
            rf3Var.getClass();
            rf3Var.c = (yx4) v9cVar2.f;
            this.m.c(2, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ow3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || hm8Var2.m != hm8Var.m) {
            this.m.c(5, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (hm8Var2.n != hm8Var.n) {
            this.m.c(6, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (hm8Var2.m() != hm8Var.m()) {
            this.m.c(7, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!hm8Var2.o.equals(hm8Var.o)) {
            this.m.c(12, new pc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    hm8 hm8Var4 = hm8Var;
                    vm8 vm8Var = (vm8) obj8;
                    switch (b2) {
                        case 0:
                            vm8Var.f(hm8Var4.g);
                            vm8Var.o(hm8Var4.g);
                            return;
                        case 1:
                            vm8Var.H(hm8Var4.e, hm8Var4.l);
                            return;
                        case 2:
                            vm8Var.t(hm8Var4.e);
                            return;
                        case 3:
                            vm8Var.p(hm8Var4.m, hm8Var4.l);
                            return;
                        case 4:
                            vm8Var.c(hm8Var4.n);
                            return;
                        case 5:
                            vm8Var.P(hm8Var4.m());
                            return;
                        case 6:
                            vm8Var.J(hm8Var4.o);
                            return;
                        case 7:
                            vm8Var.E(hm8Var4.f);
                            return;
                        case 8:
                            vm8Var.F(hm8Var4.f);
                            return;
                        default:
                            vm8Var.z((x9c) hm8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (hm8Var2.p != hm8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((s84) it.next()).a.x1();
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
        st5 st5Var = this.A;
        qwc qwcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    fpb.b();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                qwcVar.c(z);
                st5Var.c(s());
                return;
            }
        }
        qwcVar.c(false);
        st5Var.c(false);
    }

    @Override
    public final void y(vm8 vm8Var) {
        vm8Var.getClass();
        this.m.a(vm8Var);
    }

    @Override
    public final uzb y0() {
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
            String str = dkc.a;
            Locale locale = Locale.US;
            String j = f10.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                vnd.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            fpb.c(j);
        }
    }

    @Override
    public final long z() {
        uzb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return dkc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
