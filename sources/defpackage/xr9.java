package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;
public final class xr9 extends np9 implements n7d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public j7d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public o7d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final ua9 k0;
    public int l0;
    public int m0;
    public String n0;
    public a8d o0;
    public jsb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public xr9(defpackage.rq9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr9.<init>(rq9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = mka.T0;
        if (i2 >= 15) {
            i = ol.M(2.0f);
        } else if (i2 >= 11) {
            i = ol.M(1.0f);
        } else {
            i = 0;
        }
        return (ol.M(9.0f) + i) - ol.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / ol.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = ol.M(6.0f) + i;
        if (mka.T0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (ol.M(f) << 1);
        if (z) {
            i2 = ol.M(20.0f);
        } else {
            i2 = 0;
        }
        return ol.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override
    public final jsb[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        o7d o7dVar = this.g0;
        if (o7dVar != null && this.h0 && o7dVar.w && (o7dVar.L & 3) != 2) {
            if (o7dVar.z || o7dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        j7d j7dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (j7dVar == null) {
            j7dVar = c7d.h(pageblockembed.url);
            this.a0 = j7dVar;
        }
        if (j7dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new o7d(this, ol.p);
        }
        y6d y6dVar = (y6d) c7d.a.get(pageblockembed.url);
        if (y6dVar != null) {
            ArrayList arrayList = y6dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (c7d.p(arrayList) != this) {
                o7d o7dVar = this.g0;
                j7d j7dVar2 = this.a0;
                o7dVar.r();
                o7dVar.p = j7dVar2;
                if (j7dVar2 != null) {
                    z = true;
                }
                o7dVar.r = z;
                return;
            }
            xr9 xr9Var = y6dVar.y;
            y6dVar.y = this;
            if (xr9Var != null && xr9Var != this && xr9Var.h0 && xr9Var.g0 != null) {
                xr9Var.t0();
                o7d o7dVar2 = xr9Var.g0;
                j7d j7dVar3 = xr9Var.a0;
                o7dVar2.r();
                o7dVar2.p = j7dVar3;
                if (j7dVar3 != null) {
                    z = true;
                }
                o7dVar2.r = z;
                View view = xr9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        o7d o7dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            y6d y6dVar = (y6d) c7d.a.get(this.Z.url);
            if (y6dVar != null) {
                ArrayList arrayList = y6dVar.x;
                arrayList.remove(this);
                if (y6dVar.y == this) {
                    xr9 p = c7d.p(arrayList);
                    y6dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (o7dVar = p.g0) != null && p.a0 != null) {
                        o7dVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        y6d y6dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (c7d.m(str)) {
                y6dVar = (y6d) c7d.a.get(str);
            } else {
                y6dVar = null;
            }
            if (y6dVar == null || !y6dVar.k) {
                motionEvent.offsetLocation(this.m0, 0.0f);
                try {
                    return this.g0.n(motionEvent);
                } finally {
                    motionEvent.offsetLocation(-this.m0, 0.0f);
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        ld2 ld2Var = this.a.E;
        if (ld2Var != null && ld2Var.ib != null) {
            try {
                ld2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            ld2Var.ib.v(ld2Var, ld2Var.h1, ld2Var.i1);
        }
    }

    @Override
    public final void i() {
        t7d d;
        a8d a8dVar;
        j7d j7dVar = this.a0;
        if (j7dVar == null) {
            d = null;
        } else {
            d = j7dVar.d();
        }
        if (d == null) {
            a8dVar = null;
        } else {
            a8dVar = d.g;
        }
        if (a8dVar != this.o0) {
            this.o0 = a8dVar;
            if (a8dVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = a8dVar.a;
                this.p0 = new jsb[arrayList.size()];
                int i = 0;
                while (true) {
                    jsb[] jsbVarArr = this.p0;
                    if (i >= jsbVarArr.length) {
                        break;
                    }
                    jsbVarArr[i] = new lk9(this, (y7d) arrayList.get(i));
                    i++;
                }
            }
            this.a.P();
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        y6d y6dVar;
        boolean z;
        String str = this.Z.url;
        j7d j7dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = c7d.a;
        if (j7dVar != null && j7dVar.h > 0) {
            return j7dVar.k;
        }
        z6d z6dVar = null;
        if (c7d.m(str)) {
            y6dVar = (y6d) c7d.a.get(str);
        } else {
            y6dVar = null;
        }
        if (y6dVar != null) {
            z6dVar = (z6d) c7d.b.get(y6dVar.a());
        }
        if (z6dVar != null) {
            synchronized (z6dVar) {
                if (!z6dVar.a.isEmpty() && ((int[]) z6dVar.a.get(0)).length > 2) {
                    if (((int[]) z6dVar.a.get(0))[2] != 0) {
                        z = true;
                    }
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void k() {
        ua9 ua9Var = this.k0;
        ol.r(ua9Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                ol.e3(ua9Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            ol.e3(ua9Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return c7d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        long j;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (!d21.a) {
            return;
        }
        long j2 = -1;
        if (this.h0) {
            j = SystemClock.uptimeMillis() - this.i0;
        } else {
            j = -1;
        }
        o7d o7dVar = this.g0;
        if (o7dVar != null && o7dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - o7dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.Z.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / ol.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.l0 / ol.p));
        sb.append(" (");
        sb.append(this.n0);
        sb.append("), width ");
        sb.append(Math.round(v0() / ol.p));
        String str9 = "";
        if (!z) {
            str3 = "";
        } else {
            str3 = ", animated";
        }
        sb.append(str3);
        if (this.Y != null) {
            str4 = ", on screen";
        } else {
            str4 = ", off screen";
        }
        sb.append(str4);
        if (j >= 0) {
            str5 = op8.n(j, ", running ", " ms");
        } else {
            str5 = ", not running";
        }
        sb.append(str5);
        if (this.a0 != null) {
            StringBuilder sb2 = new StringBuilder(", session ");
            sb2.append(this.a0.p);
            if (this.a0.f == null) {
                str7 = "";
            } else {
                str7 = " (snapshot)";
            }
            sb2.append(str7);
            z zVar = this.a0.e;
            if (zVar != null && zVar.I) {
                str8 = "";
            } else {
                str8 = ", scripts held";
            }
            sb2.append(str8);
            str6 = sb2.toString();
        } else {
            str6 = ", no widget yet";
        }
        sb.append(str6);
        if (j2 >= 0 && j2 < 5000) {
            str9 = op8.n(j2, ", touched ", " ms ago");
        }
        dn9.s(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            j7d j7dVar = this.a0;
            if ((j7dVar == null || j7dVar.h <= 0) && l0() != this.l0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.l0;
        if (l0 == i) {
            return;
        }
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = c7d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        rq9 rq9Var = this.a;
        rq9Var.P();
        t87 t87Var = rq9Var.b;
        if (t87Var != null) {
            t87Var.M1 = true;
        }
        this.q0 = true;
    }

    public final void r0(String str, boolean z) {
        boolean z2;
        int l0 = l0();
        int i = this.l0;
        boolean z3 = false;
        if (l0 != i) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = c7d.j(this.Z.url, this.a0, v0());
        rq9 rq9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            rq9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        t87 t87Var = rq9Var.b;
        if (t87Var != null) {
            t87Var.M1 = true;
        }
        ld2 ld2Var = rq9Var.E;
        fd2 fd2Var = rq9Var.F;
        View view = this.Y;
        if (view != null && ld2Var != null && fd2Var != null) {
            if (z2 && !j0() && (ld2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) ld2Var.getParent();
                if (ld2Var.getBottom() > view2.getPaddingTop() && ld2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                fd2Var.r1(ld2Var, z3, z3);
            } else {
                fd2Var.h2(ld2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        stb stbVar;
        t87 t87Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        rq9 rq9Var = this.a;
        ld2 ld2Var = rq9Var.E;
        if (ld2Var != null) {
            stbVar = ld2Var.getResourcesProvider();
        } else {
            stbVar = null;
        }
        this.c0 = v7d.e(stbVar, rq9Var.D());
        this.a0.k(v7d.a(stbVar, rq9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        y6d y6dVar = (y6d) c7d.a.get(this.Z.url);
        if (y6dVar != null) {
            y6dVar.w = this;
        }
        c7d.u(this.a0);
        if (!this.q0 || (t87Var = rq9Var.b) == null || !t87Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        ol.d3(new r88((byte) 6, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.Y;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            ii0.l(view, str);
        }
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            ol.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            j7d j7dVar = this.a0;
            if (j7dVar != null) {
                c7d.r(j7dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
