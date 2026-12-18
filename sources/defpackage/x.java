package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class x extends sn9 {
    public final byte a;
    public final Object b;

    public x(ci1 ci1Var) {
        this.a = (byte) 13;
        this.b = ci1Var;
        Typeface typeface = cm.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        lm9 lm9Var2;
        lm9 lm9Var3;
        int top;
        lm9 lm9Var4;
        lm9 lm9Var5;
        int top2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 4:
                if (i == 0) {
                    ((m) obj).P.T0.U();
                    return;
                }
                return;
            case 5:
                z30 z30Var = (z30) obj;
                h30 h30Var = z30Var.q1;
                if (i == 0) {
                    int M = cm.M(13.0f);
                    int i2 = z30Var.s2;
                    int i3 = z30Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && h30Var.canScrollVertically(1) && (lm9Var = (lm9) h30Var.N(z30Var.n2 ? 1 : 0)) != null) {
                        View view = lm9Var.a;
                        if (view.getTop() > cm.M(7.0f)) {
                            h30Var.C0(0, view.getTop() - cm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    cm.w1(z30Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                ci1 ci1Var = (ci1) obj;
                if (i == 1) {
                    ci1Var.W = true;
                    ci1Var.Z = true;
                    return;
                } else if (i == 0) {
                    ci1Var.W = false;
                    ci1Var.Z = false;
                    ci1Var.Y0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    cm.w1(((zw1) obj).p1);
                    return;
                }
                return;
            case 18:
                b52 b52Var = (b52) obj;
                ev evVar = b52Var.M;
                d42 d42Var = b52Var.d;
                if (i == 0) {
                    int p0 = d42Var.p0();
                    int i4 = d42Var.s;
                    if (((d42Var.i3.b[0] - i4) - p0) + i4 < d42Var.N0() && (lm9Var2 = (lm9) evVar.N(0)) != null) {
                        View view2 = lm9Var2.a;
                        if (view2.getTop() > cm.M(7.0f)) {
                            evVar.C0(0, view2.getTop() - cm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                j62 j62Var = (j62) obj;
                x52 x52Var = j62Var.N;
                d42 d42Var2 = j62Var.d;
                if (i == 0) {
                    int p02 = d42Var2.p0();
                    int i5 = d42Var2.s;
                    if (((d42Var2.i3.b[0] - i5) - p02) + i5 < d42Var2.N0() && (lm9Var3 = (lm9) x52Var.N(0)) != null && (top = (lm9Var3.a.getTop() - d42Var2.W.c) - d42Var2.N0()) > 0) {
                        x52Var.C0(0, top, null);
                    }
                }
                if (i == 1 && j62Var.q0 && x52Var.getAdapter() == j62Var.S) {
                    d42Var2.j(d42Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                j62Var.m0 = z;
                return;
            case 21:
                k62 k62Var = (k62) obj;
                bn9 bn9Var = k62Var.N;
                d42 d42Var3 = k62Var.d;
                if (i == 0) {
                    int p03 = d42Var3.p0();
                    int i6 = d42Var3.s;
                    if (((d42Var3.i3.b[0] - i6) - p03) + i6 < d42Var3.N0() && (lm9Var4 = (lm9) bn9Var.N(0)) != null) {
                        View view3 = lm9Var4.a;
                        if (view3.getTop() > cm.M(7.0f)) {
                            bn9Var.C0(0, view3.getTop() - cm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                y92 y92Var = (y92) obj;
                a7c a7cVar = y92Var.O;
                d42 d42Var4 = y92Var.d;
                if (i == 0) {
                    int p04 = d42Var4.p0();
                    int i7 = d42Var4.s;
                    if (((d42Var4.i3.b[0] - i7) - p04) + i7 < d42Var4.N0() && (lm9Var5 = (lm9) a7cVar.N(1)) != null && (top2 = (lm9Var5.a.getTop() - d42Var4.W.c) - cm.M(65.0f)) > 0) {
                        a7cVar.C0(0, top2, null);
                    }
                    int i8 = y92Var.l1;
                    if (i8 >= 0) {
                        y92Var.y0(i8);
                        y92Var.l1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    cm.w1(((ah2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    cm.w1(((mj2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        hp4 hp4Var;
        qr5 qr5Var;
        co9 W;
        byte b = this.a;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a1) obj).e1(true);
                return;
            case 1:
                ((fi2) obj).run();
                return;
            case 2:
                ht htVar = (ht) obj;
                if (!htVar.M && !htVar.r && htVar.d.M0() > htVar.I - 2) {
                    htVar.i0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.m0.x.M1) {
                    cm.w1(oVar.l0.f0);
                    return;
                }
                return;
            case 4:
                o oVar2 = ((m) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.T0.F();
                    rx rxVar = oVar2.O;
                    if (rxVar != null) {
                        rxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    rx rxVar2 = oVar2.O;
                    if (rxVar2 == null || rxVar2.J) {
                        oVar2.V(oVar2.N0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                z30 z30Var = (z30) obj;
                ug6 ug6Var = z30Var.r1;
                z30Var.P0();
                z30Var.O0();
                if (!z30Var.o1) {
                    int K0 = ug6Var.K0();
                    if (z30Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(ug6Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (hwa.K0) {
                        if (K0 < 10) {
                            MediaController.x().N();
                            return;
                        }
                        return;
                    } else if (K0 + i3 > b2 - 10) {
                        MediaController.x().N();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                do0 do0Var = (do0) obj;
                if (!do0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(do0Var.w)) {
                        do0Var.e.d();
                    } else {
                        gb gbVar = do0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (do0Var.a.M1) {
                    cm.w1(do0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                wz1 wz1Var = (wz1) obj;
                View m = wz1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                wz1Var.h = f2;
                wz1Var.b();
                return;
            case 8:
                wu0 wu0Var = (wu0) obj;
                rt0 rt0Var = wu0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    wu0Var.removeCallbacks(rt0Var);
                    wu0Var.post(rt0Var);
                    return;
                }
                return;
            case 9:
                ((l4b) obj).invalidate();
                return;
            case 10:
                ((g61) obj).t0();
                return;
            case 11:
                c91 c91Var = (c91) obj;
                if (c91Var.b.canScrollVertically(-1) || c91.h0(c91Var).K()) {
                    z = true;
                }
                fo0 fo0Var = c91Var.W;
                if (fo0Var != null) {
                    fo0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((pa1) obj).C0();
                return;
            case 13:
                ci1 ci1Var = (ci1) obj;
                ci1Var.w.invalidate();
                if (i2 != 0 && ci1Var.W && !ci1Var.U && ci1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = ci1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    ci1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    ci1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    ci1Var.V.playTogether(ObjectAnimator.ofFloat(ci1Var.Q, "alpha", 1.0f));
                    ci1Var.V.addListener(new fa1(this, (byte) 3));
                    ci1Var.V.start();
                }
                ci1Var.T0(true);
                ci1Var.p1();
                return;
            case 14:
                ti1 ti1Var = (ti1) obj;
                long j = ti1Var.V;
                while (true) {
                    if (i4 < ti1Var.c.getChildCount()) {
                        if (!(ti1Var.c.getChildAt(i4) instanceof js4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                hv0.g(ti1.I0(ti1Var)).d(j).a();
                hv0.g(ti1.J0(ti1Var)).e(j).a();
                return;
            case 15:
            case 25:
            default:
                return;
            case 16:
                d42 d42Var = (d42) obj;
                r32 r32Var = d42Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && d42Var.V0 && d42Var.x0(recyclerView) && d42Var.H3 == null) {
                    int currentItemTop = r32Var.getCurrentItemTop();
                    int n0 = d42Var.n0(r32Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - n0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                n42 n42Var = (n42) obj;
                n42Var.d.q1(n42Var, i2);
                return;
            case 18:
                b52 b52Var = (b52) obj;
                if (b52Var.M.getChildCount() > 0) {
                    b52Var.d.q1(b52Var, i2);
                    return;
                }
                return;
            case 19:
                q52 q52Var = (q52) obj;
                q52Var.d.q1(q52Var, i2);
                q52Var.g0();
                return;
            case 20:
                j62 j62Var = (j62) obj;
                f52 f52Var = j62Var.T;
                j62Var.d.q1(j62Var, i2);
                j62Var.m0();
                gn9 adapter = j62Var.N.getAdapter();
                i62 i62Var = j62Var.S;
                if (adapter == i62Var) {
                    int K02 = f52Var.K0();
                    int M0 = f52Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        i62 i62Var2 = i62Var.b0.S;
                        if (!i62Var2.W && !i62Var2.Z && (hp4Var = i62Var.H) != null) {
                            i62Var.Z(i62Var.y, i62Var.I, i62Var.J, hp4Var, i62Var.N, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                k62 k62Var = (k62) obj;
                k62Var.d.q1(k62Var, i2);
                k62Var.P.setTranslationY(Math.max(0, k62Var.getCurrentItemTop()));
                return;
            case 22:
                y92 y92Var = (y92) obj;
                f52 f52Var2 = y92Var.Q;
                y92Var.d.q1(y92Var, i2);
                p92 p92Var = y92Var.R;
                if (p92Var != null && p92Var.s) {
                    exb delegate = p92Var.getDelegate();
                    if (delegate instanceof nx8) {
                        a7c a7cVar = y92Var.O;
                        View I = a7cVar.I((nx8) delegate);
                        if (I == null) {
                            W = null;
                        } else {
                            W = a7cVar.W(I);
                        }
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (p92Var.getDirection() == 0) {
                                p92Var.setTranslationY((view.getY() - cm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                p92Var.setTranslationY(view.getY());
                            }
                            if (b4 < f52Var2.K0() || b4 > f52Var2.M0()) {
                                p92Var.f();
                            }
                        } else {
                            p92Var.f();
                        }
                    } else {
                        p92Var.f();
                    }
                }
                if (i2 != 0 && (qr5Var = y92Var.S) != null) {
                    qr5Var.a();
                    return;
                }
                return;
            case 23:
                da2 da2Var = (da2) obj;
                da2Var.d.q1(da2Var, i2);
                da2Var.e0();
                return;
            case 24:
                ua2 ua2Var = (ua2) obj;
                ua2Var.d.q1(ua2Var, i2);
                return;
            case 26:
                ((gh2) obj).c(true);
                return;
            case 27:
                yh2 yh2Var = (yh2) obj;
                if (yh2Var.v1.L0() + 10 >= yh2Var.p1.b()) {
                    yh2Var.F0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                yr2 yr2Var = (yr2) obj;
                yr2Var.w.b(yr2Var.d);
                return;
        }
    }

    public x(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(RecyclerView recyclerView, int i, int i2) {
    }
}
