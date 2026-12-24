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
public final class z3a extends p1a implements apd {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public wod d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public bpd j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final hy9 n0;
    public int o0;
    public int p0;
    public String q0;
    public mpd r0;
    public w6c[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    public z3a(defpackage.t2a r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3a.<init>(t2a, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = yxa.U0;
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
        if (yxa.U0 < 10) {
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
    public final w6c[] M() {
        return this.s0;
    }

    @Override
    public final boolean Q() {
        bpd bpdVar = this.j0;
        if (bpdVar != null && this.k0 && bpdVar.w && (bpdVar.L & 3) != 2) {
            if (bpdVar.z || bpdVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        wod wodVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (wodVar == null) {
            wodVar = ood.h(pageblockembed.url);
            this.d0 = wodVar;
        }
        if (wodVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new bpd(this, cn.p);
        }
        lod lodVar = (lod) ood.a.get(pageblockembed.url);
        if (lodVar != null) {
            ArrayList arrayList = lodVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (ood.p(arrayList) != this) {
                bpd bpdVar = this.j0;
                wod wodVar2 = this.d0;
                bpdVar.r();
                bpdVar.p = wodVar2;
                if (wodVar2 != null) {
                    z = true;
                }
                bpdVar.r = z;
                return;
            }
            z3a z3aVar = lodVar.y;
            lodVar.y = this;
            if (z3aVar != null && z3aVar != this && z3aVar.k0 && z3aVar.j0 != null) {
                z3aVar.t0();
                bpd bpdVar2 = z3aVar.j0;
                wod wodVar3 = z3aVar.d0;
                bpdVar2.r();
                bpdVar2.p = wodVar3;
                if (wodVar3 != null) {
                    z = true;
                }
                bpdVar2.r = z;
                View view = z3aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        bpd bpdVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            lod lodVar = (lod) ood.a.get(this.c0.url);
            if (lodVar != null) {
                ArrayList arrayList = lodVar.x;
                arrayList.remove(this);
                if (lodVar.y == this) {
                    z3a p = ood.p(arrayList);
                    lodVar.y = p;
                    if (p != null && !p.k0 && p.b0 != null && (bpdVar = p.j0) != null && p.d0 != null) {
                        bpdVar.r();
                        p.s0();
                        p.b0.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3a.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        lod lodVar;
        if (this.j0 != null && this.k0) {
            String str = this.c0.url;
            if (ood.m(str)) {
                lodVar = (lod) ood.a.get(str);
            } else {
                lodVar = null;
            }
            if (lodVar == null || !lodVar.k) {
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
        eg2 eg2Var = this.a.E;
        if (eg2Var != null && eg2Var.rb != null) {
            try {
                eg2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            eg2Var.rb.v(eg2Var, eg2Var.k1, eg2Var.l1);
        }
    }

    @Override
    public final void h() {
        fpd d;
        mpd mpdVar;
        wod wodVar = this.d0;
        if (wodVar == null) {
            d = null;
        } else {
            d = wodVar.d();
        }
        if (d == null) {
            mpdVar = null;
        } else {
            mpdVar = d.g;
        }
        if (mpdVar != this.r0) {
            this.r0 = mpdVar;
            if (mpdVar == null) {
                this.s0 = null;
            } else {
                ArrayList arrayList = mpdVar.a;
                this.s0 = new w6c[arrayList.size()];
                int i = 0;
                while (true) {
                    w6c[] w6cVarArr = this.s0;
                    if (i >= w6cVarArr.length) {
                        break;
                    }
                    w6cVarArr[i] = new nw9(this, (kpd) arrayList.get(i));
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
        lod lodVar;
        boolean z;
        String str = this.c0.url;
        wod wodVar = this.d0;
        ConcurrentHashMap concurrentHashMap = ood.a;
        if (wodVar != null && wodVar.h > 0) {
            return wodVar.k;
        }
        mod modVar = null;
        if (ood.m(str)) {
            lodVar = (lod) ood.a.get(str);
        } else {
            lodVar = null;
        }
        if (lodVar != null) {
            modVar = (mod) ood.b.get(lodVar.a());
        }
        if (modVar != null) {
            synchronized (modVar) {
                if (!modVar.a.isEmpty() && ((int[]) modVar.a.get(0)).length > 2) {
                    if (((int[]) modVar.a.get(0))[2] != 0) {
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
        hy9 hy9Var = this.n0;
        cn.r(hy9Var);
        if (!this.m0) {
            if (!this.d0.e()) {
                cn.h3(hy9Var, 1500L);
                return;
            }
            this.m0 = true;
            this.l0 = SystemClock.uptimeMillis();
            if (l0() != this.o0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.l0 < 1500) {
            cn.h3(hy9Var, 200L);
        } else if (l0() != this.o0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return ood.c(this.c0.url, this.d0, v0());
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
        if (!g41.a) {
            return;
        }
        long j2 = -1;
        if (this.k0) {
            j = SystemClock.uptimeMillis() - this.l0;
        } else {
            j = -1;
        }
        bpd bpdVar = this.j0;
        if (bpdVar != null && bpdVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - bpdVar.s;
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
            str5 = j19.n(j, ", running ", " ms");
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
            str9 = j19.n(j2, ", touched ", " ms ago");
        }
        dg9.s(str9, sb);
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            wod wodVar = this.d0;
            if ((wodVar == null || wodVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = ood.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        t2a t2aVar = this.a;
        t2aVar.P();
        fi7 fi7Var = t2aVar.b;
        if (fi7Var != null) {
            fi7Var.M1 = true;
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
        this.q0 = ood.j(this.c0.url, this.d0, v0());
        t2a t2aVar = this.a;
        if (z2) {
            p0(i, str, str2, z);
            t2aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        fi7 fi7Var = t2aVar.b;
        if (fi7Var != null) {
            fi7Var.M1 = true;
        }
        eg2 eg2Var = t2aVar.E;
        xf2 xf2Var = t2aVar.F;
        View view = this.b0;
        if (view != null && eg2Var != null && xf2Var != null) {
            if (z2 && !j0() && (eg2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) eg2Var.getParent();
                if (eg2Var.getBottom() > view2.getPaddingTop() && eg2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                xf2Var.p1(eg2Var, z3, z3);
            } else {
                xf2Var.d2(eg2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        h8c h8cVar;
        fi7 fi7Var;
        boolean z = true;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        t2a t2aVar = this.a;
        eg2 eg2Var = t2aVar.E;
        if (eg2Var != null) {
            h8cVar = eg2Var.getResourcesProvider();
        } else {
            h8cVar = null;
        }
        this.f0 = hpd.e(h8cVar, t2aVar.D());
        this.d0.k(hpd.a(h8cVar, t2aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        lod lodVar = (lod) ood.a.get(this.c0.url);
        if (lodVar != null) {
            lodVar.w = this;
        }
        ood.u(this.d0);
        if (!this.t0 || (fi7Var = t2aVar.b) == null || !fi7Var.M1) {
            z = false;
        }
        this.t0 = false;
        if (!z && l0() == this.o0) {
            return;
        }
        cn.g3(new ad8((byte) 7, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.b0;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            gk0.l(view, str);
        }
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            cn.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            wod wodVar = this.d0;
            if (wodVar != null) {
                ood.r(wodVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
