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
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
public final class yd4 implements ew8 {
    public final t16 A;
    public final short B;
    public final w35 C;
    public final kc0 D;
    public final xd4 E;
    public final zl2 F;
    public final zl2 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final jca M;
    public jga N;
    public k2b O;
    public aw8 P;
    public l67 Q;
    public l67 R;
    public gx4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public e5b Z;
    public final kbc a;
    public e20 a0;
    public final rlc b;
    public float b0;
    public final aw8 c;
    public float c0;
    public final lw2 d;
    public boolean d0;
    public final Context e;
    public n93 e0;
    public final yd4 f;
    public final boolean f0;
    public final qj0[] g;
    public boolean g0;
    public final qj0[] h;
    public final int h0;
    public final ij3 i;
    public boolean i0;
    public final a0c j;
    public final jl3 j0;
    public final od4 k;
    public a2d k0;
    public final ie4 l;
    public final short l0;
    public final il6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final ibc o;
    public l67 o0;
    public final ArrayList p;
    public nv8 p0;
    public final boolean q;
    public int q0;
    public final pc7 r;
    public long r0;
    public final lf3 s;
    public bj2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final wf3 u;
    public final yzb v;
    public final sd4 w;
    public final td4 x;
    public final tq4 y;
    public final sad z;

    static {
        e67.a("media3.exoplayer");
    }

    public yd4(id4 id4Var) {
        boolean z;
        int i;
        yd4 yd4Var;
        boolean z2;
        xd4 xd4Var;
        yd4 obj = new Object();
        obj.a = new kbc();
        obj.t0 = new ArrayList();
        obj.d = new lw2();
        try {
            b2e.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + swc.a + "]");
            Context context = id4Var.a;
            obj.e = context.getApplicationContext();
            n61 n61Var = id4Var.h;
            yzb yzbVar = id4Var.b;
            n61Var.getClass();
            obj.s = new lf3(yzbVar);
            obj.h0 = id4Var.j;
            obj.a0 = id4Var.k;
            obj.Y = id4Var.l;
            obj.d0 = false;
            obj.B = id4Var.u;
            sd4 sd4Var = new sd4(obj);
            obj.w = sd4Var;
            obj.x = new Object();
            Handler handler = new Handler(id4Var.i);
            ir9 ir9Var = (ir9) id4Var.c.get();
            qj0[] b = ir9Var.b(handler, sd4Var, sd4Var, sd4Var, sd4Var);
            obj.g = b;
            if (b.length > 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            obj.h = new qj0[b.length];
            int i2 = 0;
            while (true) {
                qj0[] qj0VarArr = obj.h;
                if (i2 >= qj0VarArr.length) {
                    break;
                }
                ir9Var.a(obj.g[i2]);
                qj0VarArr[i2] = null;
                i2++;
            }
            ij3 ij3Var = (ij3) id4Var.e.get();
            obj.i = ij3Var;
            obj.r = (pc7) id4Var.d.get();
            wf3 d = wf3.d(id4Var.g.b);
            obj.u = d;
            obj.q = id4Var.m;
            obj.N = id4Var.n;
            obj.l0 = id4Var.p;
            obj.m0 = id4Var.q;
            obj.n0 = id4Var.r;
            obj.M = id4Var.o;
            Looper looper = id4Var.i;
            obj.t = looper;
            yzb yzbVar2 = id4Var.b;
            obj.v = yzbVar2;
            obj.f = obj;
            obj.m = new il6(new CopyOnWriteArraySet(), looper, looper.getThread(), yzbVar2, new fv3(obj, (byte) 23), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new k2b();
            qj0[] qj0VarArr2 = obj.g;
            rlc rlcVar = new rlc(new gr9[qj0VarArr2.length], new le4[qj0VarArr2.length], tlc.b, null);
            obj.b = rlcVar;
            obj.o = new ibc();
            zv8 zv8Var = new zv8();
            zv8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            ij3Var.getClass();
            zv8Var.a(29, true);
            aw8 b2 = zv8Var.b();
            obj.c = b2;
            zv8 zv8Var2 = new zv8();
            l61 l61Var = zv8Var2.a;
            l61Var.c(b2.a);
            l61Var.b(4);
            l61Var.b(10);
            obj.P = zv8Var2.b();
            obj.j = yzbVar2.a(looper, null);
            od4 od4Var = new od4(obj, (byte) 0);
            obj.k = od4Var;
            obj.p0 = nv8.k(rlcVar);
            obj.s.W(obj, looper);
            jw8 jw8Var = new jw8(id4Var.B);
            ie4 ie4Var = new ie4(obj.e, obj.g, obj.h, ij3Var, rlcVar, (wh3) id4Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, id4Var.s, id4Var.t, id4Var.C, looper, yzbVar2, od4Var, jw8Var, obj.x, id4Var.D);
            a0c a0cVar = ie4Var.h;
            obj.l = ie4Var;
            Looper looper2 = ie4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            l67 l67Var = l67.M;
            obj.Q = l67Var;
            obj.R = l67Var;
            obj.o0 = l67Var;
            obj.q0 = -1;
            obj.e0 = n93.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = id4Var.z;
                    a0c a = yzbVar2.a(ie4Var.r, null);
                    i = 31;
                    gi giVar = new gi(context2, z3, (Object) obj, jw8Var, (byte) 17);
                    yd4Var = obj;
                    a.f(giVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = 31;
                yd4Var = obj;
            }
            yd4 yd4Var2 = yd4Var;
            try {
                w35 w35Var = new w35((Object) 0, looper2, looper, yzbVar2, new od4(yd4Var, (byte) 1));
                yd4Var2.C = w35Var;
                w35Var.m(new b24(yd4Var2, (byte) 14));
                Context context3 = id4Var.a;
                Looper looper3 = id4Var.i;
                sd4 sd4Var2 = yd4Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = yzbVar2.a(looper2, null);
                obj2.c = new f20(obj2, yzbVar2.a(looper3, null), sd4Var2);
                yd4Var2.y = obj2;
                obj2.D();
                if (id4Var.v != Integer.MAX_VALUE && id4Var.w != Integer.MAX_VALUE && id4Var.x != Integer.MAX_VALUE && id4Var.y != Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sad sadVar = new sad(context, looper2, yzbVar2);
                yd4Var2.z = sadVar;
                if (sadVar.a != z2) {
                    sadVar.a = z2;
                    sadVar.a(z2, sadVar.b);
                }
                yd4Var2.A = new t16(context, looper2, yzbVar2);
                yd4Var2.j0 = jl3.c;
                yd4Var2.k0 = a2d.d;
                yd4Var2.Z = e5b.c;
                if (i3 >= 34) {
                    xd4Var = new xd4(yd4Var2, context);
                } else {
                    xd4Var = null;
                }
                yd4Var2.E = xd4Var;
                yd4Var2.F = new zl2((byte) 27);
                yd4Var2.G = new zl2((byte) 27);
                obj = yd4Var2;
                obj.D = new kc0(obj, yd4Var2.w, yd4Var2.v, id4Var.v, id4Var.w, id4Var.x, id4Var.y);
                a0cVar.c(38, obj.M).b();
                a0cVar.d(obj.a0, i, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = yd4Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(nv8 nv8Var) {
        kbc kbcVar = new kbc();
        ibc ibcVar = new ibc();
        nv8Var.a.g(nv8Var.b.a, ibcVar);
        long j = nv8Var.c;
        if (j == -9223372036854775807L) {
            return nv8Var.a.m(ibcVar.c, kbcVar, 0L).k;
        }
        return ibcVar.e + j;
    }

    public static nv8 d1(nv8 nv8Var, int i) {
        nv8 h = nv8Var.h(i);
        if (i != 1 && i != 4) {
            return h;
        }
        return h.b(false);
    }

    @Override
    public final int A() {
        B1();
        if (this.p0.a.p()) {
            int i = this.q0;
            if (i == -1) {
                return 0;
            }
            return i;
        }
        nv8 nv8Var = this.p0;
        return nv8Var.a.b(nv8Var.b.a);
    }

    @Override
    public final void A0(int i, d67 d67Var) {
        r0(x06.u(d67Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        t16 t16Var = this.A;
        sad sadVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    qac.e();
                    return;
                }
            } else {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                sadVar.b(z);
                t16Var.c(s());
                return;
            }
        }
        sadVar.b(false);
        t16Var.c(false);
    }

    @Override
    public final a2d B() {
        B1();
        return this.k0;
    }

    @Override
    public final Looper B0() {
        return this.t;
    }

    public final void B1() {
        IllegalStateException illegalStateException;
        this.d.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = swc.a;
            Locale locale = Locale.US;
            String j = y50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                b2e.h("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            qac.g(j);
        }
    }

    @Override
    public final void C() {
        m1();
    }

    @Override
    public final void C0() {
        B1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override
    public final float D() {
        B1();
        return this.b0;
    }

    @Override
    public final void D0(d67 d67Var) {
        N0(x06.u(d67Var));
    }

    @Override
    public final void E() {
        k1(l0(), -9223372036854775807L, false);
    }

    @Override
    public final void E0() {
        B1();
    }

    @Override
    public final e20 F() {
        B1();
        return this.a0;
    }

    @Override
    public final boolean F0() {
        B1();
        return this.I;
    }

    @Override
    public final void G(int i, boolean z) {
        B1();
    }

    @Override
    public final qlc G0() {
        B1();
        return this.i.f;
    }

    @Override
    public final jl3 H() {
        B1();
        return this.j0;
    }

    @Override
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        nv8 nv8Var = this.p0;
        long j = 0;
        if (nv8Var.k.d != nv8Var.b.d) {
            return swc.n0(nv8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = nv8Var.q;
        if (this.p0.k.c()) {
            nv8 nv8Var2 = this.p0;
            nv8Var2.a.g(nv8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        nv8 nv8Var3 = this.p0;
        lbc lbcVar = nv8Var3.a;
        Object obj = nv8Var3.k.a;
        ibc ibcVar = this.o;
        lbcVar.g(obj, ibcVar);
        return swc.n0(j + ibcVar.e);
    }

    @Override
    public final void I() {
        B1();
    }

    @Override
    public final void I0(int i) {
        B1();
    }

    @Override
    public final void J(int i, int i2) {
        B1();
    }

    @Override
    public final void J0() {
        int e;
        if (!y0().p() && !m()) {
            if (b1()) {
                lbc y0 = y0();
                if (y0.p()) {
                    e = -1;
                } else {
                    int l0 = l0();
                    B1();
                    int i = this.H;
                    if (i == 1) {
                        i = 0;
                    }
                    B1();
                    e = y0.e(l0, i, this.I);
                }
                if (e == -1) {
                    B1();
                    return;
                } else if (e == l0()) {
                    k1(l0(), -9223372036854775807L, true);
                    return;
                } else {
                    k1(e, -9223372036854775807L, false);
                    return;
                }
            } else if (P0() && u0()) {
                k1(l0(), -9223372036854775807L, false);
                return;
            } else {
                B1();
                return;
            }
        }
        B1();
    }

    @Override
    public final void K(int i) {
        B1();
    }

    @Override
    public final void K0() {
        B1();
        long k = k() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        l1(Math.max(k, 0L));
    }

    @Override
    public final int L() {
        B1();
        if (m()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override
    public final void L0() {
        B1();
        long k = k() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        l1(Math.max(k, 0L));
    }

    @Override
    public final void M(qlc qlcVar) {
        B1();
        ij3 ij3Var = this.i;
        ij3Var.getClass();
        qlc G0 = G0();
        if (!qlcVar.equals(ij3Var.f)) {
            ij3Var.m(qlcVar);
        }
        if (!G0.equals(qlcVar)) {
            this.m.e(19, new yx3(qlcVar, (byte) 12));
        }
    }

    @Override
    public final l67 M0() {
        B1();
        return this.Q;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void N0(List list) {
        B1();
        ArrayList U0 = U0(list);
        B1();
        p1(-1, -9223372036854775807L, U0, true);
    }

    @Override
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override
    public final long O0() {
        B1();
        return this.l0;
    }

    @Override
    public final void P(int i, int i2) {
        boolean z;
        B1();
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            nv8 i1 = i1(this.p0, i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        lbc y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).a()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(SurfaceHolder surfaceHolder) {
        B1();
        if (surfaceHolder == null) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
            return;
        }
        j1();
        this.W = true;
        this.V = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface != null && surface.isValid()) {
            t1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            g1(surfaceFrame.width(), surfaceFrame.height());
            return;
        }
        t1(null);
        g1(0, 0);
    }

    public final void Q0(int i, List list) {
        boolean z;
        boolean z2;
        B1();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        int min = Math.min(i, this.p.size());
        if (this.p0.a.p()) {
            if (this.q0 == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            B1();
            p1(-1, -9223372036854775807L, list, z2);
            return;
        }
        z1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void R(float f) {
        B1();
        float i = swc.i(f, 0.0f, 1.0f);
        float f2 = this.b0;
        if (f2 == i) {
            return;
        }
        if (i != 0.0f) {
            f2 = i;
        }
        this.c0 = f2;
        this.b0 = i;
        this.l.h.c(32, Float.valueOf(i)).b();
        this.m.e(22, new tc(i, (byte) 2));
    }

    public final nv8 R0(nv8 nv8Var, int i, List list) {
        lbc lbcVar = nv8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                cd7 cd7Var = new cd7((nj0) list.get(i2), this.q);
                arrayList.add(cd7Var);
                arrayList2.add(i2 + i, new ud4(cd7Var.b, cd7Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                sw8 sw8Var = new sw8(arrayList2, this.O);
                nv8 e1 = e1(nv8Var, sw8Var, Z0(lbcVar, sw8Var, Y0(nv8Var), W0(nv8Var)));
                this.l.h.d(new de4(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
                return e1;
            }
        }
    }

    @Override
    public final void S() {
        if (!y0().p() && !m()) {
            boolean c1 = c1();
            if (P0() && !c0()) {
                if (c1) {
                    m1();
                    return;
                } else {
                    B1();
                    return;
                }
            }
            if (c1) {
                long k = k();
                B1();
                if (k <= this.n0) {
                    m1();
                    return;
                }
            }
            l1(0L);
            return;
        }
        B1();
    }

    public final l67 S0() {
        boolean z;
        lbc y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        d67 d67Var = y0.m(l0(), this.a, 0L).b;
        j67 a = this.o0.a();
        l67 l67Var = d67Var.d;
        if (l67Var != null) {
            x06 x06Var = l67Var.L;
            byte[] bArr = l67Var.k;
            CharSequence charSequence = l67Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = l67Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = l67Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = l67Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = l67Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = l67Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = l67Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = l67Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.f(z);
                a.h = l;
            }
            nj9 nj9Var = l67Var.i;
            if (nj9Var != null) {
                a.i = nj9Var;
            }
            nj9 nj9Var2 = l67Var.j;
            if (nj9Var2 != null) {
                a.j = nj9Var2;
            }
            Uri uri = l67Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, l67Var.m);
                a.l = l67Var.l;
            }
            Integer num = l67Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = l67Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = l67Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = l67Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = l67Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = l67Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = l67Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = l67Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = l67Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = l67Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = l67Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = l67Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = l67Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = l67Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = l67Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = l67Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = l67Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = l67Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = l67Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = l67Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = l67Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = l67Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = l67Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!x06Var.isEmpty()) {
                a.K = x06.q(x06Var);
            }
        }
        return new l67(a);
    }

    @Override
    public final void T(List list, int i, long j) {
        B1();
        ArrayList U0 = U0(list);
        B1();
        p1(i, j, U0, false);
    }

    public final void T0(TextureView textureView) {
        B1();
        if (textureView != null && textureView == this.X) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
        }
    }

    @Override
    public final hd4 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((d67) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final nw8 V0(mw8 mw8Var) {
        int Y0 = Y0(this.p0);
        lbc lbcVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        ie4 ie4Var = this.l;
        return new nw8(ie4Var, mw8Var, lbcVar, Y0, ie4Var.r);
    }

    @Override
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(nv8 nv8Var) {
        qc7 qc7Var = nv8Var.b;
        long j = nv8Var.c;
        lbc lbcVar = nv8Var.a;
        if (qc7Var.c()) {
            Object obj = nv8Var.b.a;
            ibc ibcVar = this.o;
            lbcVar.g(obj, ibcVar);
            if (j == -9223372036854775807L) {
                return swc.n0(lbcVar.m(Y0(nv8Var), this.a, 0L).k);
            }
            return swc.n0(j) + swc.n0(ibcVar.e);
        }
        return swc.n0(X0(nv8Var));
    }

    @Override
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(nv8 nv8Var) {
        long j;
        if (nv8Var.a.p()) {
            return swc.X(this.r0);
        }
        if (nv8Var.p) {
            j = nv8Var.l();
        } else {
            j = nv8Var.s;
        }
        if (nv8Var.b.c()) {
            return j;
        }
        lbc lbcVar = nv8Var.a;
        Object obj = nv8Var.b.a;
        ibc ibcVar = this.o;
        lbcVar.g(obj, ibcVar);
        return j + ibcVar.e;
    }

    @Override
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(nv8 nv8Var) {
        if (nv8Var.a.p()) {
            return this.q0;
        }
        return nv8Var.a.g(nv8Var.b.a, this.o).c;
    }

    @Override
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(lbc lbcVar, sw8 sw8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!lbcVar.p() && !sw8Var.p()) {
            Pair i3 = lbcVar.i(this.a, this.o, i, swc.X(j));
            Object obj = i3.first;
            if (sw8Var.b(obj) != -1) {
                return i3;
            }
            int T = ie4.T(this.a, this.o, this.H, this.I, obj, lbcVar, sw8Var);
            if (T != -1) {
                kbc kbcVar = this.a;
                sw8Var.m(T, kbcVar, 0L);
                return f1(sw8Var, T, swc.n0(kbcVar.k));
            }
            return f1(sw8Var, -1, -9223372036854775807L);
        }
        if (lbcVar.p() || !sw8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return f1(sw8Var, i2, j2);
    }

    @Override
    public final void a() {
        V(false);
    }

    @Override
    public final void a0() {
        B1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                R(f);
            }
        }
    }

    @Override
    public final void b(ov8 ov8Var) {
        B1();
        if (this.p0.o.equals(ov8Var)) {
            return;
        }
        nv8 g = this.p0.g(ov8Var);
        this.J++;
        this.l.h.c(4, ov8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long b0() {
        B1();
        if (m()) {
            nv8 nv8Var = this.p0;
            if (nv8Var.k.equals(nv8Var.b)) {
                return swc.n0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int e;
        lbc y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(long j) {
        l1(j);
    }

    @Override
    public final boolean c0() {
        lbc y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        int k;
        lbc y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void d() {
        int i;
        B1();
        nv8 nv8Var = this.p0;
        if (nv8Var.e != 1) {
            return;
        }
        nv8 f = nv8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        nv8 d1 = d1(f, i);
        this.J++;
        this.l.h.a(29).b();
        z1(d1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void d0() {
        int e;
        lbc y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            B1();
        } else if (e == l0()) {
            k1(l0(), -9223372036854775807L, true);
        } else {
            k1(e, -9223372036854775807L, false);
        }
    }

    @Override
    public final void e(float f) {
        b(new ov8(f, j().b));
    }

    @Override
    public final void e0(int i) {
        B1();
    }

    public final nv8 e1(nv8 nv8Var, lbc lbcVar, Pair pair) {
        boolean z;
        qc7 qc7Var;
        ilc ilcVar;
        rlc rlcVar;
        List list;
        int i;
        long j;
        if (!lbcVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        lbc lbcVar2 = nv8Var.a;
        long W0 = W0(nv8Var);
        nv8 j2 = nv8Var.j(lbcVar);
        if (lbcVar.p()) {
            qc7 qc7Var2 = nv8.u;
            long X = swc.X(this.r0);
            ilc ilcVar2 = ilc.d;
            rlc rlcVar2 = this.b;
            zv4 zv4Var = x06.b;
            nv8 c = j2.d(qc7Var2, X, X, X, 0L, ilcVar2, rlcVar2, zp9.e).c(qc7Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = swc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            qc7Var = new qc7(pair.first);
        } else {
            qc7Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long X2 = swc.X(W0);
        if (!lbcVar2.p()) {
            X2 -= lbcVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == lbcVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (equals && longValue >= X2) {
            if (i == 0) {
                int b = lbcVar.b(j2.k.a);
                if (b != -1 && lbcVar.f(b, this.o, false).c == lbcVar.g(qc7Var.a, this.o).c) {
                    return j2;
                }
                lbcVar.g(qc7Var.a, this.o);
                boolean c2 = qc7Var.c();
                ibc ibcVar = this.o;
                if (c2) {
                    j = ibcVar.a(qc7Var.b, qc7Var.c);
                } else {
                    j = ibcVar.d;
                }
                qc7 qc7Var3 = qc7Var;
                nv8 c3 = j2.d(qc7Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(qc7Var3);
                c3.q = j;
                return c3;
            }
            qc7 qc7Var4 = qc7Var;
            tjf.q(!qc7Var4.c());
            long max = Math.max(0L, j2.r - (longValue - X2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            nv8 d = j2.d(qc7Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        qc7 qc7Var5 = qc7Var;
        tjf.q(!qc7Var5.c());
        if (!equals) {
            ilcVar = ilc.d;
            rlcVar = this.b;
            zv4 zv4Var2 = x06.b;
            list = zp9.e;
        } else {
            ilcVar = j2.h;
            rlcVar = j2.i;
            list = j2.j;
        }
        nv8 c4 = j2.d(qc7Var5, longValue, longValue, longValue, 0L, ilcVar, rlcVar, list).c(qc7Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean f() {
        B1();
        return this.p0.g;
    }

    @Override
    public final tlc f0() {
        B1();
        return (tlc) this.p0.i.e;
    }

    public final Pair f1(lbc lbcVar, int i, long j) {
        if (lbcVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= lbcVar.o()) {
            i = lbcVar.a(this.I);
            j = swc.n0(lbcVar.m(i, this.a, 0L).k);
        }
        return lbcVar.i(this.a, this.o, i, swc.X(j));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final l67 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        e5b e5bVar = this.Z;
        if (i == e5bVar.a && i2 == e5bVar.b) {
            return;
        }
        this.Z = new e5b(i, i2);
        bj2 bj2Var = this.s0;
        if (bj2Var != null) {
            bj2Var.execute(new cv(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new ko0(i, i2, (byte) 1));
        n1(2, 14, new e5b(i, i2));
    }

    @Override
    public final long getDuration() {
        B1();
        if (m()) {
            nv8 nv8Var = this.p0;
            qc7 qc7Var = nv8Var.b;
            lbc lbcVar = nv8Var.a;
            Object obj = qc7Var.a;
            ibc ibcVar = this.o;
            lbcVar.g(obj, ibcVar);
            return swc.n0(ibcVar.a(qc7Var.b, qc7Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override
    public final n93 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        boolean z2;
        b2e.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + swc.a + "] [" + e67.b() + "]");
        B1();
        this.y.D();
        this.z.b(false);
        this.A.c(false);
        xd4 xd4Var = this.E;
        if (xd4Var != null && Build.VERSION.SDK_INT >= 34) {
            xd4Var.a();
        }
        kc0 kc0Var = this.D;
        ((a0c) kc0Var.f).h();
        ((yd4) kc0Var.a).p0((t50) kc0Var.b);
        ie4 ie4Var = this.l;
        if (!ie4Var.d0 && ie4Var.r.getThread().isAlive()) {
            ie4Var.d0 = true;
            lw2 lw2Var = new lw2(ie4Var.I);
            ie4Var.h.c(7, lw2Var).b();
            z = lw2Var.c(ie4Var.N);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new fv3((byte) 22));
        }
        this.m.d();
        this.j.h();
        wf3 wf3Var = this.u;
        lf3 lf3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) wf3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            eh0 eh0Var = (eh0) it.next();
            if (eh0Var.b == lf3Var) {
                eh0Var.c = true;
                copyOnWriteArrayList.remove(eh0Var);
            }
        }
        nv8 nv8Var = this.p0;
        if (nv8Var.p) {
            nv8Var = nv8Var.a();
            this.p0 = nv8Var;
        }
        nv8 d1 = d1(nv8Var, 1);
        this.p0 = d1;
        nv8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        lf3 lf3Var2 = this.s;
        a0c a0cVar = lf3Var2.n;
        a0cVar.getClass();
        a0cVar.f(new dd2(lf3Var2, (byte) 28));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = n93.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            nv8 nv8Var2 = this.p0;
            if (nv8Var2.a.b(nv8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            nv8 nv8Var3 = this.p0;
            tjf.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", nv8Var3.b.a, nv8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(e20 e20Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, e20Var);
        il6 il6Var = this.m;
        if (!equals) {
            this.a0 = e20Var;
            n1(1, 3, e20Var);
            il6Var.c(20, new yx3(e20Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        il6Var.b();
    }

    public final nv8 i1(nv8 nv8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(nv8Var);
        long W0 = W0(nv8Var);
        lbc lbcVar = nv8Var.a;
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
        k2b k2bVar = this.O;
        int i4 = i2 - i;
        int[] iArr = k2bVar.b;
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
        this.O = new k2b(iArr2, new Random(k2bVar.a.nextLong()));
        sw8 sw8Var = new sw8(arrayList, this.O);
        nv8 e1 = e1(nv8Var, sw8Var, Z0(lbcVar, sw8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (ie4.T(this.a, this.o, this.H, this.I, nv8Var.b.a, lbcVar, sw8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override
    public final ov8 j() {
        B1();
        return this.p0.o;
    }

    @Override
    public final void j0(l67 l67Var) {
        B1();
        l67Var.getClass();
        if (l67Var.equals(this.R)) {
            return;
        }
        this.R = l67Var;
        this.m.e(15, new od4(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        sd4 sd4Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != sd4Var) {
                b2e.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(sd4Var);
            this.V = null;
        }
    }

    @Override
    public final long k() {
        B1();
        return swc.n0(X0(this.p0));
    }

    @Override
    public final int k0() {
        B1();
        if (m()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void k1(int i, long j, boolean z) {
        boolean z2;
        B1();
        if (i != -1) {
            if (i >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tjf.f(z2);
            lbc lbcVar = this.p0.a;
            if (!lbcVar.p() && i >= lbcVar.o()) {
                return;
            }
            lf3 lf3Var = this.s;
            if (!lf3Var.r) {
                pl Q = lf3Var.Q();
                lf3Var.r = true;
                lf3Var.V(Q, -1, new uq2(Q, (byte) 17));
            }
            this.J++;
            if (m()) {
                b2e.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                fe4 fe4Var = new fe4(this.p0);
                fe4Var.a(1);
                yd4 yd4Var = this.k.b;
                yd4Var.j.f(new h34(yd4Var, fe4Var, (byte) 10));
                return;
            }
            nv8 nv8Var = this.p0;
            int i2 = nv8Var.e;
            if (i2 == 3 || (i2 == 4 && !lbcVar.p())) {
                nv8Var = this.p0.h(2);
            }
            int l0 = l0();
            nv8 e1 = e1(nv8Var, lbcVar, f1(lbcVar, i, j));
            this.l.h.c(3, new he4(lbcVar, i, swc.X(j))).b();
            z1(e1, 0, true, 1, X0(e1), l0, z);
        }
    }

    @Override
    public final int l() {
        B1();
        return 0;
    }

    @Override
    public final int l0() {
        B1();
        int Y0 = Y0(this.p0);
        if (Y0 == -1) {
            return 0;
        }
        return Y0;
    }

    public final void l1(long j) {
        k1(l0(), j, false);
    }

    @Override
    public final boolean m() {
        B1();
        return this.p0.b.c();
    }

    @Override
    public final boolean m0(int i) {
        B1();
        return this.P.a(i);
    }

    public final void m1() {
        int k;
        lbc y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            B1();
        } else if (k == l0()) {
            k1(l0(), -9223372036854775807L, true);
        } else {
            k1(k, -9223372036854775807L, false);
        }
    }

    @Override
    public final long n() {
        lbc y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        kbc kbcVar = this.a;
        if (y0.m(l0, kbcVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (swc.G(kbcVar.f) - kbcVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            vf vfVar = new vf(i, (byte) 4);
            il6 il6Var = this.m;
            il6Var.c(8, vfVar);
            x1();
            il6Var.b();
        }
    }

    public final void n1(int i, int i2, Object obj) {
        qj0[] qj0VarArr;
        qj0[] qj0VarArr2;
        for (qj0 qj0Var : this.g) {
            if (i == -1 || qj0Var.b == i) {
                nw8 V0 = V0(qj0Var);
                tjf.q(!V0.f);
                V0.c = i2;
                tjf.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (qj0 qj0Var2 : this.h) {
            if (qj0Var2 != null && (i == -1 || qj0Var2.b == i)) {
                nw8 V02 = V0(qj0Var2);
                tjf.q(!V02.f);
                V02.c = i2;
                tjf.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override
    public final long o() {
        B1();
        return swc.n0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(nj0 nj0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(nj0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override
    public final void p0(cw8 cw8Var) {
        boolean z;
        B1();
        cw8Var.getClass();
        il6 il6Var = this.m;
        if (il6Var.j) {
            if (Thread.currentThread() == il6Var.b) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = il6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            hl6 hl6Var = (hl6) it.next();
            if (hl6Var.a.equals(cw8Var)) {
                gl6 gl6Var = il6Var.d;
                hl6Var.d = true;
                if (gl6Var != null && hl6Var.c) {
                    hl6Var.c = false;
                    gl6Var.d(hl6Var.a, hl6Var.b.f());
                }
                copyOnWriteArraySet.remove(hl6Var);
            }
        }
    }

    public final void p1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        boolean z2;
        int Y0 = Y0(this.p0);
        long k = k();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            cd7 cd7Var = new cd7((nj0) list.get(i3), this.q);
            arrayList2.add(cd7Var);
            arrayList.add(i3, new ud4(cd7Var.b, cd7Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        sw8 sw8Var = new sw8(arrayList, this.O);
        boolean p = sw8Var.p();
        int i4 = sw8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = sw8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        nv8 e1 = e1(this.p0, sw8Var, f1(sw8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!sw8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        nv8 d1 = d1(e1, i5);
        this.l.h.c(17, new de4(arrayList2, this.O, i2, swc.X(j2))).b();
        if (!this.p0.b.a.equals(d1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        z1(d1, 0, z2, 4, X0(d1), -1, false);
    }

    @Override
    public final aw8 q() {
        B1();
        return this.P;
    }

    @Override
    public final void q0(d67 d67Var) {
        N0(x06.u(d67Var));
    }

    public final void q1(jga jgaVar) {
        B1();
        if (jgaVar == null) {
            jgaVar = jga.f;
        }
        if (!this.N.equals(jgaVar)) {
            this.N = jgaVar;
            this.l.h.c(5, jgaVar).b();
        }
    }

    @Override
    public final void r(d67 d67Var, long j) {
        T(x06.u(d67Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        bcc bccVar;
        B1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((ud4) arrayList.get(i3)).b.k.a((d67) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                ud4 ud4Var = (ud4) arrayList.get(i4);
                lbc lbcVar = ud4Var.c;
                d67 d67Var = (d67) list.get(i4 - i);
                if (lbcVar instanceof bcc) {
                    bccVar = new bcc(((bcc) lbcVar).e, d67Var);
                } else {
                    bccVar = new bcc(lbcVar, d67Var);
                }
                ud4Var.c = bccVar;
            }
            z1(this.p0.j(new sw8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList U0 = U0(list);
        if (this.p0.a.p()) {
            if (this.q0 != -1) {
                z2 = false;
            }
            B1();
            p1(-1, -9223372036854775807L, U0, z2);
            return;
        }
        nv8 i1 = i1(R0(this.p0, min, U0), i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(qzc.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            fv3.f("Could not find required lib-effect dependencies.", e);
        }
    }

    @Override
    public final boolean s() {
        B1();
        return this.p0.l;
    }

    @Override
    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(izc izcVar) {
        B1();
        nw8 V0 = V0(this.x);
        tjf.q(!V0.f);
        V0.c = (byte) 7;
        tjf.q(!V0.f);
        V0.d = izcVar;
        V0.b();
    }

    @Override
    public final void stop() {
        B1();
        w1(null);
        zv4 zv4Var = x06.b;
        this.e0 = new n93(this.p0.s, zp9.e);
    }

    @Override
    public final void t() {
        P(0, Integer.MAX_VALUE);
    }

    @Override
    public final void t0(int i, int i2, int i3) {
        boolean z;
        B1();
        if (i >= 0 && i <= i2 && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            lbc y0 = y0();
            this.J++;
            swc.W(i, min, min2, arrayList);
            k2b k2bVar = this.O;
            k2bVar.getClass();
            this.O = k2bVar;
            sw8 sw8Var = new sw8(arrayList, this.O);
            nv8 nv8Var = this.p0;
            nv8 e1 = e1(nv8Var, sw8Var, Z0(y0, sw8Var, Y0(nv8Var), W0(this.p0)));
            k2b k2bVar2 = this.O;
            ie4 ie4Var = this.l;
            ie4Var.getClass();
            ie4Var.h.c(19, new ee4(i, min, min2, k2bVar2)).b();
            z1(e1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(Surface surface) {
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
        ie4 ie4Var = this.l;
        if (!ie4Var.d0 && ie4Var.r.getThread().isAlive()) {
            lw2 lw2Var = new lw2(ie4Var.I);
            ie4Var.h.c(30, new Pair(surface, lw2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = lw2Var.c(j);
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
            w1(new hd4(2, new je4(3), 1003));
        }
    }

    @Override
    public final d67 u() {
        lbc y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        lbc y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).h) {
            return true;
        }
        return false;
    }

    public final void u1(Surface surface) {
        int i;
        B1();
        j1();
        t1(surface);
        if (surface == null) {
            i = 0;
        } else {
            i = -1;
        }
        g1(i, i);
    }

    @Override
    public final void v(boolean z) {
        B1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            pd4 pd4Var = new pd4((byte) 0, z);
            il6 il6Var = this.m;
            il6Var.c(9, pd4Var);
            x1();
            il6Var.b();
        }
    }

    @Override
    public final int v0() {
        B1();
        return this.p0.n;
    }

    public final void v1(TextureView textureView) {
        SurfaceTexture surfaceTexture;
        B1();
        if (textureView == null) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
            return;
        }
        j1();
        this.X = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            b2e.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        if (textureView.isAvailable()) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        if (surfaceTexture == null) {
            t1(null);
            g1(0, 0);
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        t1(surface);
        this.U = surface;
        g1(textureView.getWidth(), textureView.getHeight());
    }

    @Override
    public final int w() {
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
        return swc.j(swc.b0(b0, duration), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(hd4 hd4Var) {
        nv8 nv8Var = this.p0;
        nv8 c = nv8Var.c(nv8Var.b);
        c.q = c.s;
        c.r = 0L;
        nv8 d1 = d1(c, 1);
        if (hd4Var != null) {
            d1 = d1.f(hd4Var);
        }
        this.J++;
        this.l.h.a(6).b();
        z1(d1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long x() {
        B1();
        return this.n0;
    }

    @Override
    public final int x0() {
        B1();
        return this.H;
    }

    public final void x1() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        aw8 aw8Var = this.P;
        String str = swc.a;
        yd4 yd4Var = this.f;
        boolean m = yd4Var.m();
        boolean c0 = yd4Var.c0();
        boolean c1 = yd4Var.c1();
        boolean b1 = yd4Var.b1();
        boolean P0 = yd4Var.P0();
        boolean u0 = yd4Var.u0();
        boolean p = yd4Var.y0().p();
        zv8 zv8Var = new zv8();
        zv8Var.a.c(this.c.a);
        boolean z7 = !m;
        zv8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        zv8Var.a(5, z);
        if (c1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        zv8Var.a(6, z2);
        if (!p && ((c1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        zv8Var.a(7, z3);
        if (b1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        zv8Var.a(8, z4);
        if (!p && ((b1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        zv8Var.a(9, z5);
        zv8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        zv8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        zv8Var.a(12, z8);
        aw8 b = zv8Var.b();
        this.P = b;
        if (!b.equals(aw8Var)) {
            this.m.c(13, new od4(this, (byte) 2));
        }
    }

    @Override
    public final void y(cw8 cw8Var) {
        cw8Var.getClass();
        this.m.a(cw8Var);
    }

    @Override
    public final lbc y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        int i2;
        nv8 nv8Var = this.p0;
        int i3 = nv8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (nv8Var.l == z && i3 == i2 && nv8Var.m == i) {
            return;
        }
        this.J++;
        if (nv8Var.p) {
            nv8Var = nv8Var.a();
        }
        nv8 e = nv8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long z() {
        lbc y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return swc.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final nv8 nv8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        d67 d67Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        d67 d67Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        d67 d67Var3;
        Object obj4;
        long j5;
        boolean z5;
        nv8 nv8Var2 = this.p0;
        this.p0 = nv8Var;
        if (!nv8Var.a.p()) {
            if (nv8Var.a.b(nv8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            tjf.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", nv8Var.b.a, nv8Var.a.getClass().getName(), Integer.valueOf(nv8Var.a.o())), z5);
        }
        boolean equals = nv8Var2.a.equals(nv8Var.a);
        kbc kbcVar = this.a;
        ibc ibcVar = this.o;
        lbc lbcVar = nv8Var2.a;
        qc7 qc7Var = nv8Var2.b;
        lbc lbcVar2 = nv8Var.a;
        qc7 qc7Var2 = nv8Var.b;
        if (lbcVar2.p() && lbcVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (lbcVar2.p() != lbcVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!lbcVar.m(lbcVar.g(qc7Var.a, ibcVar).c, kbcVar, 0L).a.equals(lbcVar2.m(lbcVar2.g(qc7Var2.a, ibcVar).c, kbcVar, 0L).a)) {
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
                    qac.e();
                    return;
                }
            } else if (z && i2 == 0 && qc7Var.d < qc7Var2.d) {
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
            if (!nv8Var.a.p()) {
                d67Var = nv8Var.a.m(nv8Var.a.g(nv8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                d67Var = null;
            }
            this.o0 = l67.M;
        } else {
            d67Var = null;
        }
        if (booleanValue || !nv8Var2.j.equals(nv8Var.j)) {
            j67 a = this.o0.a();
            List list = nv8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                ct7 ct7Var = (ct7) list.get(i12);
                int i13 = i4;
                while (true) {
                    at7[] at7VarArr = ct7Var.a;
                    if (i13 < at7VarArr.length) {
                        at7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new l67(a);
        }
        l67 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (nv8Var2.l != nv8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (nv8Var2.e != nv8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            A1();
        }
        if (nv8Var2.g != nv8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new r71(nv8Var, i));
        }
        if (z) {
            ibc ibcVar2 = new ibc();
            if (!nv8Var2.a.p()) {
                Object obj5 = nv8Var2.b.a;
                nv8Var2.a.g(obj5, ibcVar2);
                int i14 = ibcVar2.c;
                int b = nv8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = nv8Var2.a.m(i14, this.a, 0L).a;
                d67Var2 = this.a.b;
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
                d67Var2 = null;
                obj2 = null;
            }
            qc7 qc7Var3 = nv8Var2.b;
            if (i2 == 0) {
                boolean c = qc7Var3.c();
                qc7 qc7Var4 = nv8Var2.b;
                if (c) {
                    j4 = ibcVar2.a(qc7Var4.b, qc7Var4.c);
                    a1 = a1(nv8Var2);
                } else if (qc7Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = ibcVar2.e;
                    j3 = ibcVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (qc7Var3.c()) {
                j4 = nv8Var2.s;
                a1 = a1(nv8Var2);
            } else {
                j2 = ibcVar2.e;
                j3 = nv8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = swc.n0(j4);
            long n02 = swc.n0(a1);
            qc7 qc7Var5 = nv8Var2.b;
            dw8 dw8Var = new dw8(obj, i10, d67Var2, obj2, i11, n0, n02, qc7Var5.b, qc7Var5.c);
            kbc kbcVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                nv8 nv8Var3 = this.p0;
                Object obj6 = nv8Var3.b.a;
                nv8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, kbcVar2, 0L).a;
                d67Var3 = kbcVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                d67Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long n03 = swc.n0(j);
            if (this.p0.b.c()) {
                j5 = swc.n0(a1(this.p0));
            } else {
                j5 = n03;
            }
            qc7 qc7Var6 = this.p0.b;
            this.m.c(11, new qd4(i2, dw8Var, new dw8(obj3, l0, d67Var3, obj4, i15, n03, j5, qc7Var6.b, qc7Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new ri(d67Var, intValue, (byte) 8));
        }
        if (nv8Var2.f != nv8Var.f) {
            this.m.c(10, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
            if (nv8Var.f != null) {
                this.m.c(10, new fl6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        nv8 nv8Var4 = nv8Var;
                        cw8 cw8Var = (cw8) obj8;
                        switch (b2) {
                            case 0:
                                cw8Var.e(nv8Var4.g);
                                cw8Var.p(nv8Var4.g);
                                return;
                            case 1:
                                cw8Var.I(nv8Var4.e, nv8Var4.l);
                                return;
                            case 2:
                                cw8Var.u(nv8Var4.e);
                                return;
                            case 3:
                                cw8Var.q(nv8Var4.m, nv8Var4.l);
                                return;
                            case 4:
                                cw8Var.c(nv8Var4.n);
                                return;
                            case 5:
                                cw8Var.P(nv8Var4.m());
                                return;
                            case 6:
                                cw8Var.K(nv8Var4.o);
                                return;
                            case 7:
                                cw8Var.F(nv8Var4.f);
                                return;
                            case 8:
                                cw8Var.G(nv8Var4.f);
                                return;
                            default:
                                cw8Var.A((tlc) nv8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        rlc rlcVar = nv8Var2.i;
        rlc rlcVar2 = nv8Var.i;
        if (rlcVar != rlcVar2) {
            ij3 ij3Var = this.i;
            ij3Var.getClass();
            ij3Var.c = (w35) rlcVar2.f;
            this.m.c(2, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new yx3(this.Q, (byte) 10));
        }
        if (i8 != 0) {
            this.m.c(3, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || nv8Var2.m != nv8Var.m) {
            this.m.c(5, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (nv8Var2.n != nv8Var.n) {
            this.m.c(6, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (nv8Var2.m() != nv8Var.m()) {
            this.m.c(7, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!nv8Var2.o.equals(nv8Var.o)) {
            this.m.c(12, new fl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nv8 nv8Var4 = nv8Var;
                    cw8 cw8Var = (cw8) obj8;
                    switch (b2) {
                        case 0:
                            cw8Var.e(nv8Var4.g);
                            cw8Var.p(nv8Var4.g);
                            return;
                        case 1:
                            cw8Var.I(nv8Var4.e, nv8Var4.l);
                            return;
                        case 2:
                            cw8Var.u(nv8Var4.e);
                            return;
                        case 3:
                            cw8Var.q(nv8Var4.m, nv8Var4.l);
                            return;
                        case 4:
                            cw8Var.c(nv8Var4.n);
                            return;
                        case 5:
                            cw8Var.P(nv8Var4.m());
                            return;
                        case 6:
                            cw8Var.K(nv8Var4.o);
                            return;
                        case 7:
                            cw8Var.F(nv8Var4.f);
                            return;
                        case 8:
                            cw8Var.G(nv8Var4.f);
                            return;
                        default:
                            cw8Var.A((tlc) nv8Var4.i.e);
                            return;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (nv8Var2.p != nv8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((sd4) it.next()).a.A1();
            }
        }
    }
}
