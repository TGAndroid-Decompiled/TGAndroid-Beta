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
public final class y2a extends o0a implements qnd {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public mnd d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public rnd j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ov9 n0;
    public int o0;
    public int p0;
    public String q0;
    public cod r0;
    public p5c[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    public y2a(defpackage.s1a r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2a.<init>(s1a, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = xwa.U0;
        if (i2 >= 15) {
            i = cn.M(2.0f);
        } else if (i2 >= 11) {
            i = cn.M(1.0f);
        } else {
            i = 0;
        }
        return (cn.M(9.0f) + i) - cn.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / cn.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = cn.M(6.0f) + i;
        if (xwa.U0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (cn.M(f) << 1);
        if (z) {
            i2 = cn.M(20.0f);
        } else {
            i2 = 0;
        }
        return cn.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override
    public final p5c[] M() {
        return this.s0;
    }

    @Override
    public final boolean Q() {
        rnd rndVar = this.j0;
        if (rndVar != null && this.k0 && rndVar.w && (rndVar.L & 3) != 2) {
            if (rndVar.z || rndVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        mnd mndVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (mndVar == null) {
            mndVar = gnd.h(pageblockembed.url);
            this.d0 = mndVar;
        }
        if (mndVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new rnd(this, cn.p);
        }
        dnd dndVar = (dnd) gnd.a.get(pageblockembed.url);
        if (dndVar != null) {
            ArrayList arrayList = dndVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (gnd.p(arrayList) != this) {
                rnd rndVar = this.j0;
                mnd mndVar2 = this.d0;
                rndVar.r();
                rndVar.p = mndVar2;
                if (mndVar2 != null) {
                    z = true;
                }
                rndVar.r = z;
                return;
            }
            y2a y2aVar = dndVar.y;
            dndVar.y = this;
            if (y2aVar != null && y2aVar != this && y2aVar.k0 && y2aVar.j0 != null) {
                y2aVar.t0();
                rnd rndVar2 = y2aVar.j0;
                mnd mndVar3 = y2aVar.d0;
                rndVar2.r();
                rndVar2.p = mndVar3;
                if (mndVar3 != null) {
                    z = true;
                }
                rndVar2.r = z;
                View view = y2aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        rnd rndVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            dnd dndVar = (dnd) gnd.a.get(this.c0.url);
            if (dndVar != null) {
                ArrayList arrayList = dndVar.x;
                arrayList.remove(this);
                if (dndVar.y == this) {
                    y2a p = gnd.p(arrayList);
                    dndVar.y = p;
                    if (p != null && !p.k0 && p.b0 != null && (rndVar = p.j0) != null && p.d0 != null) {
                        rndVar.r();
                        p.s0();
                        p.b0.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2a.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        dnd dndVar;
        if (this.j0 != null && this.k0) {
            String str = this.c0.url;
            if (gnd.m(str)) {
                dndVar = (dnd) gnd.a.get(str);
            } else {
                dndVar = null;
            }
            if (dndVar == null || !dndVar.k) {
                motionEvent.offsetLocation(this.p0, 0.0f);
                try {
                    return this.j0.n(motionEvent);
                } finally {
                    motionEvent.offsetLocation(-this.p0, 0.0f);
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        dg2 dg2Var = this.a.E;
        if (dg2Var != null && dg2Var.rb != null) {
            try {
                dg2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            dg2Var.rb.v(dg2Var, dg2Var.k1, dg2Var.l1);
        }
    }

    @Override
    public final void h() {
        vnd d;
        cod codVar;
        mnd mndVar = this.d0;
        if (mndVar == null) {
            d = null;
        } else {
            d = mndVar.d();
        }
        if (d == null) {
            codVar = null;
        } else {
            codVar = d.g;
        }
        if (codVar != this.r0) {
            this.r0 = codVar;
            if (codVar == null) {
                this.s0 = null;
            } else {
                ArrayList arrayList = codVar.a;
                this.s0 = new p5c[arrayList.size()];
                int i = 0;
                while (true) {
                    p5c[] p5cVarArr = this.s0;
                    if (i >= p5cVarArr.length) {
                        break;
                    }
                    p5cVarArr[i] = new mv9(this, (aod) arrayList.get(i));
                    i++;
                }
            }
            this.a.P();
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        dnd dndVar;
        boolean z;
        String str = this.c0.url;
        mnd mndVar = this.d0;
        ConcurrentHashMap concurrentHashMap = gnd.a;
        if (mndVar != null && mndVar.h > 0) {
            return mndVar.k;
        }
        end endVar = null;
        if (gnd.m(str)) {
            dndVar = (dnd) gnd.a.get(str);
        } else {
            dndVar = null;
        }
        if (dndVar != null) {
            endVar = (end) gnd.b.get(dndVar.a());
        }
        if (endVar != null) {
            synchronized (endVar) {
                if (!endVar.a.isEmpty() && ((int[]) endVar.a.get(0)).length > 2) {
                    if (((int[]) endVar.a.get(0))[2] != 0) {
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
        ov9 ov9Var = this.n0;
        cn.r(ov9Var);
        if (!this.m0) {
            if (!this.d0.e()) {
                cn.h3(ov9Var, 1500L);
                return;
            }
            this.m0 = true;
            this.l0 = SystemClock.uptimeMillis();
            if (l0() != this.o0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.l0 < 1500) {
            cn.h3(ov9Var, 200L);
        } else if (l0() != this.o0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return gnd.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        long j;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (!e41.a) {
            return;
        }
        long j2 = -1;
        if (this.k0) {
            j = SystemClock.uptimeMillis() - this.l0;
        } else {
            j = -1;
        }
        rnd rndVar = this.j0;
        if (rndVar != null && rndVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - rndVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.c0.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / cn.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.o0 / cn.p));
        sb.append(" (");
        sb.append(this.q0);
        sb.append("), width ");
        sb.append(Math.round(v0() / cn.p));
        String str9 = "";
        if (!z) {
            str3 = "";
        } else {
            str3 = ", animated";
        }
        sb.append(str3);
        if (this.b0 != null) {
            str4 = ", on screen";
        } else {
            str4 = ", off screen";
        }
        sb.append(str4);
        if (j >= 0) {
            str5 = k09.n(j, ", running ", " ms");
        } else {
            str5 = ", not running";
        }
        sb.append(str5);
        if (this.d0 != null) {
            StringBuilder sb2 = new StringBuilder(", session ");
            sb2.append(this.d0.p);
            if (this.d0.f == null) {
                str7 = "";
            } else {
                str7 = " (snapshot)";
            }
            sb2.append(str7);
            z zVar = this.d0.e;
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
            str9 = k09.n(j2, ", touched ", " ms ago");
        }
        hd9.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            mnd mndVar = this.d0;
            if ((mndVar == null || mndVar.h <= 0) && l0() != this.o0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.o0;
        if (l0 == i) {
            return;
        }
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = gnd.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        s1a s1aVar = this.a;
        s1aVar.P();
        qh7 qh7Var = s1aVar.b;
        if (qh7Var != null) {
            qh7Var.M1 = true;
        }
        this.t0 = true;
    }

    public final void r0(String str, boolean z) {
        boolean z2;
        int l0 = l0();
        int i = this.o0;
        boolean z3 = false;
        if (l0 != i) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = gnd.j(this.c0.url, this.d0, v0());
        s1a s1aVar = this.a;
        if (z2) {
            p0(i, str, str2, z);
            s1aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        qh7 qh7Var = s1aVar.b;
        if (qh7Var != null) {
            qh7Var.M1 = true;
        }
        dg2 dg2Var = s1aVar.E;
        wf2 wf2Var = s1aVar.F;
        View view = this.b0;
        if (view != null && dg2Var != null && wf2Var != null) {
            if (z2 && !j0() && (dg2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) dg2Var.getParent();
                if (dg2Var.getBottom() > view2.getPaddingTop() && dg2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                wf2Var.o1(dg2Var, z3, z3);
            } else {
                wf2Var.d2(dg2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        z6c z6cVar;
        qh7 qh7Var;
        boolean z = true;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        s1a s1aVar = this.a;
        dg2 dg2Var = s1aVar.E;
        if (dg2Var != null) {
            z6cVar = dg2Var.getResourcesProvider();
        } else {
            z6cVar = null;
        }
        this.f0 = xnd.e(z6cVar, s1aVar.D());
        this.d0.k(xnd.a(z6cVar, s1aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        dnd dndVar = (dnd) gnd.a.get(this.c0.url);
        if (dndVar != null) {
            dndVar.w = this;
        }
        gnd.u(this.d0);
        if (!this.t0 || (qh7Var = s1aVar.b) == null || !qh7Var.M1) {
            z = false;
        }
        this.t0 = false;
        if (!z && l0() == this.o0) {
            return;
        }
        cn.g3(new mj8((byte) 6, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.b0;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            gk0.m(view, str);
        }
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            cn.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            mnd mndVar = this.d0;
            if (mndVar != null) {
                gnd.r(mndVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
