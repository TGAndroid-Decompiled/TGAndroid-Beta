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
public final class z74 implements rk8 {
    public final js5 A;
    public final short B;
    public final pw4 C;
    public final aa0 D;
    public final y74 E;
    public final u07 F;
    public final u07 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final yz9 M;
    public u3a N;
    public ppa O;
    public nk8 P;
    public rw6 Q;
    public rw6 R;
    public kq4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public qra Z;
    public final bxb a;
    public a00 a0;
    public final g7c b;
    public float b0;
    public final nk8 c;
    public float c0;
    public final rs2 d;
    public boolean d0;
    public final Context e;
    public t53 e0;
    public final z74 f;
    public final boolean f0;
    public final fh0[] g;
    public boolean g0;
    public final fh0[] h;
    public final int h0;
    public final se3 i;
    public boolean i0;
    public final zlb j;
    public final cg3 j0;
    public final q74 k;
    public klc k0;
    public final j84 l;
    public final short l0;
    public final ib6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final zwb o;
    public rw6 o0;
    public final ArrayList p;
    public bk8 p0;
    public final boolean q;
    public int q0;
    public final y27 r;
    public long r0;
    public final kb3 s;
    public sf2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final rb3 u;
    public final xlb v;
    public final u74 w;
    public final v74 x;
    public final wj4 y;
    public final xtc z;

    static {
        kw6.a("media3.exoplayer");
    }

    public z74(m74 m74Var) {
        Context context;
        xlb xlbVar;
        boolean z;
        Looper looper;
        zlb zlbVar;
        Looper looper2;
        int i;
        byte b;
        z74 z74Var;
        z74 z74Var2;
        boolean z2;
        y74 y74Var;
        z74 obj = new Object();
        obj.a = new bxb();
        obj.t0 = new ArrayList();
        obj.d = new rs2();
        try {
            ald.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + jhc.a + "]");
            context = m74Var.a;
            xlbVar = m74Var.b;
            obj.e = context.getApplicationContext();
            m74Var.h.getClass();
            obj.s = new kb3(xlbVar);
            obj.h0 = m74Var.j;
            obj.a0 = m74Var.k;
            obj.Y = m74Var.l;
            obj.d0 = false;
            obj.B = m74Var.u;
            u74 u74Var = new u74(obj);
            obj.w = u74Var;
            obj.x = new Object();
            fh0[] d = ((ud3) m74Var.c.get()).d(new Handler(m74Var.i), u74Var, u74Var, u74Var, u74Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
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
            se3 se3Var = (se3) m74Var.e.get();
            obj.i = se3Var;
            obj.r = (y27) m74Var.d.get();
            rb3 d2 = rb3.d(m74Var.g.b);
            obj.u = d2;
            obj.q = m74Var.m;
            obj.N = m74Var.n;
            obj.l0 = m74Var.p;
            obj.m0 = m74Var.q;
            obj.n0 = m74Var.r;
            obj.M = m74Var.o;
            looper = m74Var.i;
            obj.t = looper;
            obj.v = xlbVar;
            obj.f = obj;
            obj.m = new ib6(new CopyOnWriteArraySet(), looper, looper.getThread(), xlbVar, new et3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new ppa();
            fh0[] fh0VarArr2 = obj.g;
            g7c g7cVar = new g7c(new jf9[fh0VarArr2.length], new l84[fh0VarArr2.length], i7c.b, null);
            obj.b = g7cVar;
            obj.o = new zwb();
            mk8 mk8Var = new mk8();
            mk8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            se3Var.getClass();
            mk8Var.a(29, true);
            nk8 b3 = mk8Var.b();
            obj.c = b3;
            mk8 mk8Var2 = new mk8();
            z31 z31Var = mk8Var2.a;
            z31Var.c(b3.a);
            z31Var.b(4);
            z31Var.b(10);
            obj.P = mk8Var2.b();
            obj.j = xlbVar.a(looper, null);
            q74 q74Var = new q74(obj, (byte) 0);
            obj.k = q74Var;
            obj.p0 = bk8.k(g7cVar);
            obj.s.W(obj, looper);
            wk8 wk8Var = new wk8(m74Var.B);
            j84 j84Var = new j84(obj.e, obj.g, obj.h, se3Var, g7cVar, (kd3) m74Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, m74Var.s, m74Var.t, m74Var.C, looper, xlbVar, q74Var, wk8Var, obj.x, m74Var.D);
            zlbVar = j84Var.h;
            obj.l = j84Var;
            looper2 = j84Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            rw6 rw6Var = rw6.M;
            obj.Q = rw6Var;
            obj.R = rw6Var;
            obj.o0 = rw6Var;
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
                    boolean z3 = m74Var.z;
                    zlb a = xlbVar.a(j84Var.r, null);
                    i = i3;
                    b = 1;
                    kg kgVar = new kg(context2, z3, (Object) obj, wk8Var, (byte) 17);
                    z74Var = obj;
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
                z74Var = obj;
            }
            z74Var2 = z74Var;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            pw4 pw4Var = new pw4((Object) 0, looper2, looper, xlbVar, new q74(z74Var, b));
            z74Var2.C = pw4Var;
            pw4Var.m(new px3(z74Var2, (byte) 9));
            Context context3 = m74Var.a;
            Looper looper3 = m74Var.i;
            u74 u74Var2 = z74Var2.w;
            ?? obj2 = new Object();
            obj2.b = context3.getApplicationContext();
            obj2.d = xlbVar.a(looper2, null);
            obj2.c = new b00(obj2, xlbVar.a(looper3, null), u74Var2);
            z74Var2.y = obj2;
            obj2.G();
            if (m74Var.v != Integer.MAX_VALUE && m74Var.w != Integer.MAX_VALUE && m74Var.x != Integer.MAX_VALUE && m74Var.y != Integer.MAX_VALUE) {
                z2 = b;
            } else {
                z2 = false;
            }
            xtc xtcVar = new xtc(context, looper2, xlbVar);
            z74Var2.z = xtcVar;
            if (xtcVar.a != z2) {
                xtcVar.a = z2;
                xtcVar.b(z2, xtcVar.b);
            }
            z74Var2.A = new js5(context, looper2, xlbVar);
            z74Var2.j0 = cg3.c;
            z74Var2.k0 = klc.d;
            z74Var2.Z = qra.c;
            if (i >= 34) {
                y74Var = new y74(z74Var2, context);
            } else {
                y74Var = null;
            }
            z74Var2.E = y74Var;
            z74Var2.F = new u07((byte) 25);
            z74Var2.G = new u07((byte) 25);
            obj = z74Var2;
            obj.D = new aa0(obj, z74Var2.w, z74Var2.v, m74Var.v, m74Var.w, m74Var.x, m74Var.y);
            zlbVar.c(38, obj.M).b();
            a00 a00Var = obj.a0;
            zlbVar.getClass();
            ylb d3 = zlb.d();
            d3.a = zlbVar.a.obtainMessage(31, 0, 0, a00Var);
            d3.b();
            obj.m1(b, 3, obj.a0);
            obj.m1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
            obj.m1(2, 5, 0);
            obj.m1(b, 9, Boolean.valueOf(obj.d0));
            obj.m1(6, 8, obj.x);
            obj.m1(-1, 16, Integer.valueOf(obj.h0));
            obj.d.e();
        } catch (Throwable th3) {
            th = th3;
            obj = z74Var2;
            obj.d.e();
            throw th;
        }
    }

    public static long Z0(bk8 bk8Var) {
        bxb bxbVar = new bxb();
        zwb zwbVar = new zwb();
        bk8Var.a.g(bk8Var.b.a, zwbVar);
        long j = bk8Var.c;
        if (j == -9223372036854775807L) {
            return bk8Var.a.m(zwbVar.c, bxbVar, 0L).k;
        }
        return zwbVar.e + j;
    }

    public static bk8 c1(bk8 bk8Var, int i) {
        bk8 h = bk8Var.h(i);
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
        bk8 bk8Var = this.p0;
        return bk8Var.a.b(bk8Var.b.a);
    }

    @Override
    public final void A0(int i, jw6 jw6Var) {
        r0(pr5.u(jw6Var), i, i + 1);
    }

    @Override
    public final klc B() {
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
    public final void D0(jw6 jw6Var) {
        N0(pr5.u(jw6Var));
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
    public final f7c G0() {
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
        bk8 bk8Var = this.p0;
        long j = 0;
        if (bk8Var.k.d != bk8Var.b.d) {
            return jhc.i0(bk8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = bk8Var.q;
        if (this.p0.k.c()) {
            bk8 bk8Var2 = this.p0;
            bk8Var2.a.g(bk8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        bk8 bk8Var3 = this.p0;
        cxb cxbVar = bk8Var3.a;
        Object obj = bk8Var3.k.a;
        zwb zwbVar = this.o;
        cxbVar.g(obj, zwbVar);
        return jhc.i0(j + zwbVar.e);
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
                cxb y0 = y0();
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
    public final void M(f7c f7cVar) {
        y1();
        se3 se3Var = this.i;
        se3Var.getClass();
        f7c G0 = G0();
        if (!f7cVar.equals(se3Var.f)) {
            se3Var.m(f7cVar);
        }
        if (!G0.equals(f7cVar)) {
            this.m.e(19, new pv3(f7cVar, (byte) 10));
        }
    }

    @Override
    public final rw6 M0() {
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
        x1f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            bk8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        cxb y0 = y0();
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
        x1f.f(z);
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
        float h = jhc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new p74(h, (byte) 0));
    }

    public final bk8 R0(bk8 bk8Var, int i, List list) {
        cxb cxbVar = bk8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                l37 l37Var = new l37((ch0) list.get(i2), this.q);
                arrayList.add(l37Var);
                arrayList2.add(i2 + i, new w74(l37Var.b, l37Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                gl8 gl8Var = new gl8(arrayList2, this.O);
                bk8 d1 = d1(bk8Var, gl8Var, Y0(cxbVar, gl8Var, X0(bk8Var), V0(bk8Var)));
                ppa ppaVar = this.O;
                zlb zlbVar = this.l.h;
                e84 e84Var = new e84(arrayList, ppaVar, -1, -9223372036854775807L);
                zlbVar.getClass();
                ylb d = zlb.d();
                d.a = zlbVar.a.obtainMessage(18, i, 0, e84Var);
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

    public final rw6 S0() {
        boolean z;
        cxb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        jw6 jw6Var = y0.m(l0(), this.a, 0L).b;
        pw6 a = this.o0.a();
        rw6 rw6Var = jw6Var.d;
        if (rw6Var != null) {
            pr5 pr5Var = rw6Var.L;
            byte[] bArr = rw6Var.k;
            CharSequence charSequence = rw6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = rw6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = rw6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = rw6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = rw6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = rw6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = rw6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = rw6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                x1f.f(z);
                a.h = l;
            }
            i79 i79Var = rw6Var.i;
            if (i79Var != null) {
                a.i = i79Var;
            }
            i79 i79Var2 = rw6Var.j;
            if (i79Var2 != null) {
                a.j = i79Var2;
            }
            Uri uri = rw6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, rw6Var.m);
                a.l = rw6Var.l;
            }
            Integer num = rw6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = rw6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = rw6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = rw6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = rw6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = rw6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = rw6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = rw6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = rw6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = rw6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = rw6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = rw6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = rw6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = rw6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = rw6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = rw6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = rw6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = rw6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = rw6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = rw6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = rw6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = rw6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = rw6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!pr5Var.isEmpty()) {
                a.K = pr5.q(pr5Var);
            }
        }
        return new rw6(a);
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
            arrayList.add(this.r.d((jw6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final l74 U() {
        y1();
        return this.p0.f;
    }

    public final al8 U0(zk8 zk8Var) {
        int X0 = X0(this.p0);
        cxb cxbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        j84 j84Var = this.l;
        return new al8(j84Var, zk8Var, cxbVar, X0, j84Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(bk8 bk8Var) {
        z27 z27Var = bk8Var.b;
        long j = bk8Var.c;
        cxb cxbVar = bk8Var.a;
        if (z27Var.c()) {
            Object obj = bk8Var.b.a;
            zwb zwbVar = this.o;
            cxbVar.g(obj, zwbVar);
            if (j == -9223372036854775807L) {
                return jhc.i0(cxbVar.m(X0(bk8Var), this.a, 0L).k);
            }
            return jhc.i0(j) + jhc.i0(zwbVar.e);
        }
        return jhc.i0(W0(bk8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(bk8 bk8Var) {
        long j;
        if (bk8Var.a.p()) {
            return jhc.T(this.r0);
        }
        if (bk8Var.p) {
            j = bk8Var.l();
        } else {
            j = bk8Var.s;
        }
        if (bk8Var.b.c()) {
            return j;
        }
        cxb cxbVar = bk8Var.a;
        Object obj = bk8Var.b.a;
        zwb zwbVar = this.o;
        cxbVar.g(obj, zwbVar);
        return j + zwbVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(bk8 bk8Var) {
        if (bk8Var.a.p()) {
            return this.q0;
        }
        return bk8Var.a.g(bk8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(cxb cxbVar, gl8 gl8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!cxbVar.p() && !gl8Var.p()) {
            Pair i3 = cxbVar.i(this.a, this.o, i, jhc.T(j));
            Object obj = i3.first;
            if (gl8Var.b(obj) != -1) {
                return i3;
            }
            int T = j84.T(this.a, this.o, this.H, this.I, obj, cxbVar, gl8Var);
            if (T != -1) {
                bxb bxbVar = this.a;
                gl8Var.m(T, bxbVar, 0L);
                return e1(gl8Var, T, jhc.i0(bxbVar.k));
            }
            return e1(gl8Var, -1, -9223372036854775807L);
        }
        if (cxbVar.p() || !gl8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(gl8Var, i2, j2);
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
        bk8 bk8Var = this.p0;
        if (bk8Var.e != 1) {
            return;
        }
        bk8 f = bk8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        bk8 c1 = c1(f, i);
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
        cxb y0 = y0();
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
            bk8 bk8Var = this.p0;
            if (bk8Var.k.equals(bk8Var.b)) {
                return jhc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        cxb y0 = y0();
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
    public final void c(ck8 ck8Var) {
        y1();
        if (this.p0.o.equals(ck8Var)) {
            return;
        }
        bk8 g = this.p0.g(ck8Var);
        this.J++;
        this.l.h.c(4, ck8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        cxb y0 = y0();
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
        cxb y0 = y0();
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

    public final bk8 d1(bk8 bk8Var, cxb cxbVar, Pair pair) {
        boolean z;
        z27 z27Var;
        x6c x6cVar;
        g7c g7cVar;
        List list;
        int i;
        long j;
        if (!cxbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        x1f.f(z);
        cxb cxbVar2 = bk8Var.a;
        long V0 = V0(bk8Var);
        bk8 j2 = bk8Var.j(cxbVar);
        if (cxbVar.p()) {
            z27 z27Var2 = bk8.u;
            long T = jhc.T(this.r0);
            x6c x6cVar2 = x6c.d;
            g7c g7cVar2 = this.b;
            nr5 nr5Var = pr5.b;
            bk8 c = j2.d(z27Var2, T, T, T, 0L, x6cVar2, g7cVar2, ce9.e).c(z27Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = jhc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            z27Var = new z27(pair.first);
        } else {
            z27Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = jhc.T(V0);
        if (!cxbVar2.p()) {
            T2 -= cxbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == cxbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = cxbVar.b(j2.k.a);
                if (b != -1 && cxbVar.f(b, this.o, false).c == cxbVar.g(z27Var.a, this.o).c) {
                    return j2;
                }
                cxbVar.g(z27Var.a, this.o);
                boolean c2 = z27Var.c();
                zwb zwbVar = this.o;
                if (c2) {
                    j = zwbVar.a(z27Var.b, z27Var.c);
                } else {
                    j = zwbVar.d;
                }
                z27 z27Var3 = z27Var;
                bk8 c3 = j2.d(z27Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(z27Var3);
                c3.q = j;
                return c3;
            }
            z27 z27Var4 = z27Var;
            x1f.p(!z27Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            bk8 d = j2.d(z27Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        z27 z27Var5 = z27Var;
        x1f.p(!z27Var5.c());
        if (!equals) {
            x6cVar = x6c.d;
            g7cVar = this.b;
            nr5 nr5Var2 = pr5.b;
            list = ce9.e;
        } else {
            x6cVar = j2.h;
            g7cVar = j2.i;
            list = j2.j;
        }
        bk8 c4 = j2.d(z27Var5, longValue, longValue, longValue, 0L, x6cVar, g7cVar, list).c(z27Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void e(float f) {
        c(new ck8(f, i().b));
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(cxb cxbVar, int i, long j) {
        if (cxbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= cxbVar.o()) {
            i = cxbVar.a(this.I);
            j = jhc.i0(cxbVar.m(i, this.a, 0L).k);
        }
        return cxbVar.i(this.a, this.o, i, jhc.T(j));
    }

    @Override
    public final boolean f() {
        y1();
        return this.p0.g;
    }

    @Override
    public final i7c f0() {
        y1();
        return (i7c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        qra qraVar = this.Z;
        if (i == qraVar.a && i2 == qraVar.b) {
            return;
        }
        this.Z = new qra(i, i2);
        sf2 sf2Var = this.s0;
        if (sf2Var != null) {
            sf2Var.execute(new zs(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new xl0(i, i2, (byte) 1));
        m1(2, 14, new qra(i, i2));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final rw6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        ald.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + jhc.a + "] [" + kw6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.a(false);
        y74 y74Var = this.E;
        if (y74Var != null && Build.VERSION.SDK_INT >= 34) {
            y74Var.a();
        }
        aa0 aa0Var = this.D;
        ((zlb) aa0Var.f).f();
        ((z74) aa0Var.a).p0((l30) aa0Var.b);
        j84 j84Var = this.l;
        if (!j84Var.a0 && j84Var.r.getThread().isAlive()) {
            j84Var.a0 = true;
            rs2 rs2Var = new rs2(j84Var.F);
            j84Var.h.c(7, rs2Var).b();
            z = rs2Var.c(j84Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new et3((byte) 17));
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
        bk8 bk8Var = this.p0;
        if (bk8Var.p) {
            bk8Var = bk8Var.a();
            this.p0 = bk8Var;
        }
        bk8 c1 = c1(bk8Var, 1);
        this.p0 = c1;
        bk8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        kb3 kb3Var2 = this.s;
        zlb zlbVar = kb3Var2.n;
        zlbVar.getClass();
        zlbVar.e(new od2(kb3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = t53.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            bk8 bk8Var2 = this.p0;
            if (bk8Var2.a.b(bk8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            bk8 bk8Var3 = this.p0;
            x1f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", bk8Var3.b.a, bk8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            bk8 bk8Var = this.p0;
            z27 z27Var = bk8Var.b;
            cxb cxbVar = bk8Var.a;
            Object obj = z27Var.a;
            zwb zwbVar = this.o;
            cxbVar.g(obj, zwbVar);
            return jhc.i0(zwbVar.a(z27Var.b, z27Var.c));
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

    public final bk8 h1(bk8 bk8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(bk8Var);
        long V0 = V0(bk8Var);
        cxb cxbVar = bk8Var.a;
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
        ppa ppaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = ppaVar.b;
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
        this.O = new ppa(iArr2, new Random(ppaVar.a.nextLong()));
        gl8 gl8Var = new gl8(arrayList, this.O);
        bk8 d1 = d1(bk8Var, gl8Var, Y0(cxbVar, gl8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (j84.T(this.a, this.o, this.H, this.I, bk8Var.b.a, cxbVar, gl8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        ppa ppaVar2 = this.O;
        zlb zlbVar = this.l.h;
        zlbVar.getClass();
        ylb d = zlb.d();
        d.a = zlbVar.a.obtainMessage(20, i, i2, ppaVar2);
        d.b();
        return d1;
    }

    @Override
    public final ck8 i() {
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
            ib6Var.c(20, new pv3(a00Var, (byte) 9));
        }
        a00 a00Var2 = this.a0;
        zlb zlbVar = this.l.h;
        zlbVar.getClass();
        ylb d = zlb.d();
        d.a = zlbVar.a.obtainMessage(31, z ? 1 : 0, 0, a00Var2);
        d.b();
        ib6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        u74 u74Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != u74Var) {
                ald.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(u74Var);
            this.V = null;
        }
    }

    @Override
    public final void j() {
        V(true);
    }

    @Override
    public final void j0(rw6 rw6Var) {
        y1();
        rw6Var.getClass();
        if (rw6Var.equals(this.R)) {
            return;
        }
        this.R = rw6Var;
        this.m.e(15, new q74(this, (byte) 3));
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
            x1f.f(z2);
            cxb cxbVar = this.p0.a;
            if (!cxbVar.p() && i >= cxbVar.o()) {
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
                ald.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                g84 g84Var = new g84(this.p0);
                g84Var.a(1);
                z74 z74Var = this.k.b;
                z74Var.j.e(new i14(z74Var, g84Var, (byte) 8));
                return;
            }
            bk8 bk8Var = this.p0;
            int i2 = bk8Var.e;
            if (i2 == 3 || (i2 == 4 && !cxbVar.p())) {
                bk8Var = this.p0.h(2);
            }
            int l0 = l0();
            bk8 d1 = d1(bk8Var, cxbVar, e1(cxbVar, i, j));
            this.l.h.c(3, new i84(cxbVar, i, jhc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return jhc.i0(W0(this.p0));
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
        cxb y0 = y0();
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
                al8 U0 = U0(fh0Var);
                x1f.p(!U0.f);
                U0.c = i2;
                x1f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (fh0 fh0Var2 : this.h) {
            if (fh0Var2 != null && (i == -1 || fh0Var2.b == i)) {
                al8 U02 = U0(fh0Var2);
                x1f.p(!U02.f);
                U02.c = i2;
                x1f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        cxb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        bxb bxbVar = this.a;
        if (y0.m(l0, bxbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (jhc.E(bxbVar.f) - bxbVar.e) - Y();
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
        return jhc.i0(this.p0.r);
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
            l37 l37Var = new l37((ch0) list.get(i3), this.q);
            arrayList2.add(l37Var);
            arrayList.add(i3, new w74(l37Var.b, l37Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        gl8 gl8Var = new gl8(arrayList, this.O);
        boolean p = gl8Var.p();
        int i4 = gl8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = gl8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        bk8 d1 = d1(this.p0, gl8Var, e1(gl8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!gl8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        bk8 c1 = c1(d1, i5);
        this.l.h.c(17, new e84(arrayList2, this.O, i2, jhc.T(j2))).b();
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
    public final void p0(pk8 pk8Var) {
        boolean z;
        y1();
        pk8Var.getClass();
        ib6 ib6Var = this.m;
        if (ib6Var.i) {
            if (Thread.currentThread() == ib6Var.a) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ib6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            if (hb6Var.a.equals(pk8Var)) {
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

    public final void p1(u3a u3aVar) {
        y1();
        if (u3aVar == null) {
            u3aVar = u3a.f;
        }
        if (!this.N.equals(u3aVar)) {
            this.N = u3aVar;
            this.l.h.c(5, u3aVar).b();
        }
    }

    @Override
    public final nk8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(jw6 jw6Var) {
        N0(pr5.u(jw6Var));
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
        j84 j84Var = this.l;
        if (!j84Var.a0 && j84Var.r.getThread().isAlive()) {
            rs2 rs2Var = new rs2(j84Var.F);
            j84Var.h.c(30, new Pair(surface, rs2Var)).b();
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
            t1(new l74(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(jw6 jw6Var, long j) {
        T(pr5.u(jw6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        oxb oxbVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((w74) arrayList.get(i3)).b.k.a((jw6) list.get(i3 - i))) {
                }
            }
            this.J++;
            zlb zlbVar = this.l.h;
            zlbVar.getClass();
            ylb d = zlb.d();
            d.a = zlbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                w74 w74Var = (w74) arrayList.get(i4);
                cxb cxbVar = w74Var.c;
                jw6 jw6Var = (jw6) list.get(i4 - i);
                if (cxbVar instanceof oxb) {
                    oxbVar = new oxb(((oxb) cxbVar).e, jw6Var);
                } else {
                    oxbVar = new oxb(cxbVar, jw6Var);
                }
                w74Var.c = oxbVar;
            }
            w1(this.p0.j(new gl8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        bk8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            ald.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        nr5 nr5Var = pr5.b;
        this.e0 = new t53(this.p0.s, ce9.e);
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
        x1f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            cxb y0 = y0();
            this.J++;
            jhc.S(i, min, min2, arrayList);
            ppa ppaVar = this.O;
            ppaVar.getClass();
            this.O = ppaVar;
            gl8 gl8Var = new gl8(arrayList, this.O);
            bk8 bk8Var = this.p0;
            bk8 d1 = d1(bk8Var, gl8Var, Y0(y0, gl8Var, X0(bk8Var), V0(this.p0)));
            ppa ppaVar2 = this.O;
            j84 j84Var = this.l;
            j84Var.getClass();
            j84Var.h.c(19, new f84(i, min, min2, ppaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(l74 l74Var) {
        bk8 bk8Var = this.p0;
        bk8 c = bk8Var.c(bk8Var.b);
        c.q = c.s;
        c.r = 0L;
        bk8 c1 = c1(c, 1);
        if (l74Var != null) {
            c1 = c1.f(l74Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final jw6 u() {
        cxb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        cxb y0 = y0();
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
        nk8 nk8Var = this.P;
        String str = jhc.a;
        z74 z74Var = this.f;
        boolean m = z74Var.m();
        boolean c0 = z74Var.c0();
        boolean b1 = z74Var.b1();
        boolean a1 = z74Var.a1();
        boolean P0 = z74Var.P0();
        boolean u0 = z74Var.u0();
        boolean p = z74Var.y0().p();
        mk8 mk8Var = new mk8();
        mk8Var.a.c(this.c.a);
        boolean z7 = !m;
        mk8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        mk8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        mk8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        mk8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        mk8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        mk8Var.a(9, z5);
        mk8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        mk8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        mk8Var.a(12, z8);
        nk8 b = mk8Var.b();
        this.P = b;
        if (!b.equals(nk8Var)) {
            this.m.c(13, new q74(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            r74 r74Var = new r74((byte) 0, z);
            ib6 ib6Var = this.m;
            ib6Var.c(9, r74Var);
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
        bk8 bk8Var = this.p0;
        int i3 = bk8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (bk8Var.l == z && i3 == i2 && bk8Var.m == i) {
            return;
        }
        this.J++;
        if (bk8Var.p) {
            bk8Var = bk8Var.a();
        }
        bk8 e = bk8Var.e(i, i2, z);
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
        String str = jhc.a;
        long d = rye.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return jhc.i(vve.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final bk8 bk8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        jw6 jw6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        jw6 jw6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        jw6 jw6Var3;
        Object obj4;
        long j5;
        boolean z5;
        bk8 bk8Var2 = this.p0;
        this.p0 = bk8Var;
        if (!bk8Var.a.p()) {
            if (bk8Var.a.b(bk8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            x1f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", bk8Var.b.a, bk8Var.a.getClass().getName(), Integer.valueOf(bk8Var.a.o())), z5);
        }
        boolean equals = bk8Var2.a.equals(bk8Var.a);
        bxb bxbVar = this.a;
        zwb zwbVar = this.o;
        cxb cxbVar = bk8Var2.a;
        z27 z27Var = bk8Var2.b;
        cxb cxbVar2 = bk8Var.a;
        z27 z27Var2 = bk8Var.b;
        if (cxbVar2.p() && cxbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (cxbVar2.p() != cxbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!cxbVar.m(cxbVar.g(z27Var.a, zwbVar).c, bxbVar, 0L).a.equals(cxbVar2.m(cxbVar2.g(z27Var2.a, zwbVar).c, bxbVar, 0L).a)) {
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
                    qmb.c();
                    return;
                }
            } else if (z && i2 == 0 && z27Var.d < z27Var2.d) {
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
            if (!bk8Var.a.p()) {
                jw6Var = bk8Var.a.m(bk8Var.a.g(bk8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                jw6Var = null;
            }
            this.o0 = rw6.M;
        } else {
            jw6Var = null;
        }
        if (booleanValue || !bk8Var2.j.equals(bk8Var.j)) {
            pw6 a = this.o0.a();
            List list = bk8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                gj7 gj7Var = (gj7) list.get(i12);
                int i13 = i4;
                while (true) {
                    ej7[] ej7VarArr = gj7Var.a;
                    if (i13 < ej7VarArr.length) {
                        ej7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new rw6(a);
        }
        rw6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (bk8Var2.l != bk8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (bk8Var2.e != bk8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (bk8Var2.g != bk8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new f51(bk8Var, i));
        }
        if (z) {
            zwb zwbVar2 = new zwb();
            if (!bk8Var2.a.p()) {
                Object obj5 = bk8Var2.b.a;
                bk8Var2.a.g(obj5, zwbVar2);
                int i14 = zwbVar2.c;
                int b = bk8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = bk8Var2.a.m(i14, this.a, 0L).a;
                jw6Var2 = this.a.b;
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
                jw6Var2 = null;
                obj2 = null;
            }
            z27 z27Var3 = bk8Var2.b;
            if (i2 == 0) {
                boolean c = z27Var3.c();
                z27 z27Var4 = bk8Var2.b;
                if (c) {
                    j4 = zwbVar2.a(z27Var4.b, z27Var4.c);
                    Z0 = Z0(bk8Var2);
                } else if (z27Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = zwbVar2.e;
                    j3 = zwbVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (z27Var3.c()) {
                j4 = bk8Var2.s;
                Z0 = Z0(bk8Var2);
            } else {
                j2 = zwbVar2.e;
                j3 = bk8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = jhc.i0(j4);
            long i02 = jhc.i0(Z0);
            z27 z27Var5 = bk8Var2.b;
            qk8 qk8Var = new qk8(obj, i10, jw6Var2, obj2, i11, i0, i02, z27Var5.b, z27Var5.c);
            bxb bxbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                bk8 bk8Var3 = this.p0;
                Object obj6 = bk8Var3.b.a;
                bk8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, bxbVar2, 0L).a;
                jw6Var3 = bxbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                jw6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = jhc.i0(j);
            if (this.p0.b.c()) {
                j5 = jhc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            z27 z27Var6 = this.p0.b;
            this.m.c(11, new s74(i2, qk8Var, new qk8(obj3, l0, jw6Var3, obj4, i15, i03, j5, z27Var6.b, z27Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new vg(jw6Var, intValue, (byte) 8));
        }
        if (bk8Var2.f != bk8Var.f) {
            this.m.c(10, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
                            return;
                    }
                }
            });
            if (bk8Var.f != null) {
                this.m.c(10, new fb6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        bk8 bk8Var4 = bk8Var;
                        pk8 pk8Var = (pk8) obj8;
                        switch (b2) {
                            case 0:
                                pk8Var.d(bk8Var4.g);
                                pk8Var.o(bk8Var4.g);
                                return;
                            case 1:
                                pk8Var.H(bk8Var4.e, bk8Var4.l);
                                return;
                            case 2:
                                pk8Var.t(bk8Var4.e);
                                return;
                            case 3:
                                pk8Var.p(bk8Var4.m, bk8Var4.l);
                                return;
                            case 4:
                                pk8Var.b(bk8Var4.n);
                                return;
                            case 5:
                                pk8Var.P(bk8Var4.m());
                                return;
                            case 6:
                                pk8Var.J(bk8Var4.o);
                                return;
                            case 7:
                                pk8Var.E(bk8Var4.f);
                                return;
                            case 8:
                                pk8Var.F(bk8Var4.f);
                                return;
                            default:
                                pk8Var.z((i7c) bk8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        g7c g7cVar = bk8Var2.i;
        g7c g7cVar2 = bk8Var.i;
        if (g7cVar != g7cVar2) {
            se3 se3Var = this.i;
            se3Var.getClass();
            se3Var.c = (pw4) g7cVar2.f;
            this.m.c(2, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new pv3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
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
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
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
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || bk8Var2.m != bk8Var.m) {
            this.m.c(5, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (bk8Var2.n != bk8Var.n) {
            this.m.c(6, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (bk8Var2.m() != bk8Var.m()) {
            this.m.c(7, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!bk8Var2.o.equals(bk8Var.o)) {
            this.m.c(12, new fb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    bk8 bk8Var4 = bk8Var;
                    pk8 pk8Var = (pk8) obj8;
                    switch (b2) {
                        case 0:
                            pk8Var.d(bk8Var4.g);
                            pk8Var.o(bk8Var4.g);
                            return;
                        case 1:
                            pk8Var.H(bk8Var4.e, bk8Var4.l);
                            return;
                        case 2:
                            pk8Var.t(bk8Var4.e);
                            return;
                        case 3:
                            pk8Var.p(bk8Var4.m, bk8Var4.l);
                            return;
                        case 4:
                            pk8Var.b(bk8Var4.n);
                            return;
                        case 5:
                            pk8Var.P(bk8Var4.m());
                            return;
                        case 6:
                            pk8Var.J(bk8Var4.o);
                            return;
                        case 7:
                            pk8Var.E(bk8Var4.f);
                            return;
                        case 8:
                            pk8Var.F(bk8Var4.f);
                            return;
                        default:
                            pk8Var.z((i7c) bk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (bk8Var2.p != bk8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((u74) it.next()).a.x1();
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
        js5 js5Var = this.A;
        xtc xtcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    qmb.c();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                xtcVar.c(z);
                js5Var.a(s());
                return;
            }
        }
        xtcVar.c(false);
        js5Var.a(false);
    }

    @Override
    public final void y(pk8 pk8Var) {
        pk8Var.getClass();
        this.m.a(pk8Var);
    }

    @Override
    public final cxb y0() {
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
            String str = jhc.a;
            Locale locale = Locale.US;
            String j = m00.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                ald.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            qmb.g(j);
        }
    }

    @Override
    public final long z() {
        cxb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return jhc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
