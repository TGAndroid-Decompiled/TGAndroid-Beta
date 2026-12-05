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
public final class y extends ke9 {
    public final byte a;
    public final Object b;

    public y(xg1 xg1Var) {
        this.a = (byte) 13;
        this.b = xg1Var;
        Typeface typeface = pl.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        dd9 dd9Var;
        dd9 dd9Var2;
        dd9 dd9Var3;
        int top;
        dd9 dd9Var4;
        dd9 dd9Var5;
        int top2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 4:
                if (i == 0) {
                    ((m) obj).M.Q0.U();
                    return;
                }
                return;
            case 5:
                g30 g30Var = (g30) obj;
                o20 o20Var = g30Var.n1;
                if (i == 0) {
                    int M = pl.M(13.0f);
                    int i2 = g30Var.p2;
                    int i3 = g30Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && o20Var.canScrollVertically(1) && (dd9Var = (dd9) o20Var.L(g30Var.k2 ? 1 : 0)) != null) {
                        View view = dd9Var.a;
                        if (view.getTop() > pl.M(7.0f)) {
                            o20Var.A0(0, view.getTop() - pl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    pl.v1(g30Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                xg1 xg1Var = (xg1) obj;
                if (i == 1) {
                    xg1Var.T = true;
                    xg1Var.W = true;
                    return;
                } else if (i == 0) {
                    xg1Var.T = false;
                    xg1Var.W = false;
                    xg1Var.Q0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    pl.v1(((bw1) obj).m1);
                    return;
                }
                return;
            case 18:
                u32 u32Var = (u32) obj;
                su suVar = u32Var.J;
                w22 w22Var = u32Var.d;
                if (i == 0) {
                    int q0 = w22Var.q0();
                    int i4 = w22Var.s;
                    if (((w22Var.f3.b[0] - i4) - q0) + i4 < w22Var.N0() && (dd9Var2 = (dd9) suVar.L(0)) != null) {
                        View view2 = dd9Var2.a;
                        if (view2.getTop() > pl.M(7.0f)) {
                            suVar.A0(0, view2.getTop() - pl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                c52 c52Var = (c52) obj;
                q42 q42Var = c52Var.K;
                w22 w22Var2 = c52Var.d;
                if (i == 0) {
                    int q02 = w22Var2.q0();
                    int i5 = w22Var2.s;
                    if (((w22Var2.f3.b[0] - i5) - q02) + i5 < w22Var2.N0() && (dd9Var3 = (dd9) q42Var.L(0)) != null && (top = (dd9Var3.a.getTop() - w22Var2.T.c) - w22Var2.N0()) > 0) {
                        q42Var.A0(0, top, null);
                    }
                }
                if (i == 1 && c52Var.n0 && q42Var.getAdapter() == c52Var.P) {
                    w22Var2.j(w22Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                c52Var.j0 = z;
                return;
            case 21:
                d52 d52Var = (d52) obj;
                td9 td9Var = d52Var.K;
                w22 w22Var3 = d52Var.d;
                if (i == 0) {
                    int q03 = w22Var3.q0();
                    int i6 = w22Var3.s;
                    if (((w22Var3.f3.b[0] - i6) - q03) + i6 < w22Var3.N0() && (dd9Var4 = (dd9) td9Var.L(0)) != null) {
                        View view3 = dd9Var4.a;
                        if (view3.getTop() > pl.M(7.0f)) {
                            td9Var.A0(0, view3.getTop() - pl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                o82 o82Var = (o82) obj;
                bwb bwbVar = o82Var.L;
                w22 w22Var4 = o82Var.d;
                if (i == 0) {
                    int q04 = w22Var4.q0();
                    int i7 = w22Var4.s;
                    if (((w22Var4.f3.b[0] - i7) - q04) + i7 < w22Var4.N0() && (dd9Var5 = (dd9) bwbVar.L(1)) != null && (top2 = (dd9Var5.a.getTop() - w22Var4.T.c) - pl.M(65.0f)) > 0) {
                        bwbVar.A0(0, top2, null);
                    }
                    int i8 = o82Var.i1;
                    if (i8 >= 0) {
                        o82Var.y0(i8);
                        o82Var.i1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    pl.v1(((gf2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    pl.v1(((rh2) obj).getParentActivity().getCurrentFocus());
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
        vk4 vk4Var;
        pk5 pk5Var;
        ue9 U;
        byte b = this.a;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b1) obj).e1(true);
                return;
            case 1:
                ((lg2) obj).run();
                return;
            case 2:
                us usVar = (us) obj;
                if (!usVar.J && !usVar.r && usVar.d.M0() > usVar.F - 2) {
                    usVar.b0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    pl.v1(oVar.i0.c0);
                    return;
                }
                return;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    fx fxVar = oVar2.L;
                    if (fxVar != null) {
                        fxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    fx fxVar2 = oVar2.L;
                    if (fxVar2 == null || fxVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                g30 g30Var = (g30) obj;
                g96 g96Var = g30Var.o1;
                g30Var.P0();
                g30Var.O0();
                if (!g30Var.l1) {
                    int K0 = g96Var.K0();
                    if (g30Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(g96Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (tla.J0) {
                        if (K0 < 10) {
                            MediaController.z().S();
                            return;
                        }
                        return;
                    } else if (K0 + i3 > b2 - 10) {
                        MediaController.z().S();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                bn0 bn0Var = (bn0) obj;
                if (!bn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(bn0Var.w)) {
                        bn0Var.e.d();
                    } else {
                        db dbVar = bn0Var.f;
                        if (dbVar != null) {
                            dbVar.d();
                        }
                    }
                }
                if (bn0Var.a.J1) {
                    pl.v1(bn0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                sy1 sy1Var = (sy1) obj;
                View m = sy1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                sy1Var.h = f2;
                sy1Var.b();
                return;
            case 8:
                yt0 yt0Var = (yt0) obj;
                ts0 ts0Var = yt0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    yt0Var.removeCallbacks(ts0Var);
                    yt0Var.post(ts0Var);
                    return;
                }
                return;
            case 9:
                ((bua) obj).invalidate();
                return;
            case 10:
                ((f51) obj).m0();
                return;
            case 11:
                y71 y71Var = (y71) obj;
                if (y71Var.b.canScrollVertically(-1) || y71.a0(y71Var).M()) {
                    z = true;
                }
                dn0 dn0Var = y71Var.T;
                if (dn0Var != null) {
                    dn0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((k91) obj).u0();
                return;
            case 13:
                xg1 xg1Var = (xg1) obj;
                xg1Var.w.invalidate();
                if (i2 != 0 && xg1Var.T && !xg1Var.R && xg1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = xg1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    xg1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    xg1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    xg1Var.S.playTogether(ObjectAnimator.ofFloat(xg1Var.N, "alpha", 1.0f));
                    xg1Var.S.addListener(new a91(this, (byte) 3));
                    xg1Var.S.start();
                }
                xg1Var.L0(true);
                xg1Var.h1();
                return;
            case 14:
                oh1 oh1Var = (oh1) obj;
                long j = oh1Var.S;
                while (true) {
                    if (i4 < oh1Var.c.getChildCount()) {
                        if (!(oh1Var.c.getChildAt(i4) instanceof vn4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                ju0.g(oh1.A0(oh1Var)).d(j).a();
                ju0.g(oh1.B0(oh1Var)).e(j).a();
                return;
            case 15:
            case 25:
            default:
                return;
            case 16:
                w22 w22Var = (w22) obj;
                k22 k22Var = w22Var.H1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && w22Var.S0 && w22Var.y0(recyclerView) && w22Var.E3 == null) {
                    int currentItemTop = k22Var.getCurrentItemTop();
                    int o0 = w22Var.o0(k22Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.G0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                g32 g32Var = (g32) obj;
                g32Var.d.q1(g32Var, i2);
                return;
            case 18:
                u32 u32Var = (u32) obj;
                if (u32Var.J.getChildCount() > 0) {
                    u32Var.d.q1(u32Var, i2);
                    return;
                }
                return;
            case 19:
                j42 j42Var = (j42) obj;
                j42Var.d.q1(j42Var, i2);
                j42Var.g0();
                return;
            case 20:
                c52 c52Var = (c52) obj;
                y32 y32Var = c52Var.Q;
                c52Var.d.q1(c52Var, i2);
                c52Var.m0();
                yd9 adapter = c52Var.K.getAdapter();
                b52 b52Var = c52Var.P;
                if (adapter == b52Var) {
                    int K02 = y32Var.K0();
                    int M0 = y32Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        b52 b52Var2 = b52Var.Y.P;
                        if (!b52Var2.T && !b52Var2.W && (vk4Var = b52Var.E) != null) {
                            b52Var.Z(b52Var.y, b52Var.F, b52Var.G, vk4Var, b52Var.K, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                d52 d52Var = (d52) obj;
                d52Var.d.q1(d52Var, i2);
                d52Var.M.setTranslationY(Math.max(0, d52Var.getCurrentItemTop()));
                return;
            case 22:
                o82 o82Var = (o82) obj;
                y32 y32Var2 = o82Var.N;
                o82Var.d.q1(o82Var, i2);
                g82 g82Var = o82Var.O;
                if (g82Var != null && g82Var.s) {
                    hmb delegate = g82Var.getDelegate();
                    if (delegate instanceof mo8) {
                        bwb bwbVar = o82Var.L;
                        View G = bwbVar.G((mo8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = bwbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (g82Var.getDirection() == 0) {
                                g82Var.setTranslationY((view.getY() - pl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                g82Var.setTranslationY(view.getY());
                            }
                            if (b4 < y32Var2.K0() || b4 > y32Var2.M0()) {
                                g82Var.f();
                            }
                        } else {
                            g82Var.f();
                        }
                    } else {
                        g82Var.f();
                    }
                }
                if (i2 != 0 && (pk5Var = o82Var.P) != null) {
                    pk5Var.a();
                    return;
                }
                return;
            case 23:
                t82 t82Var = (t82) obj;
                t82Var.d.q1(t82Var, i2);
                t82Var.e0();
                return;
            case 24:
                k92 k92Var = (k92) obj;
                k92Var.d.q1(k92Var, i2);
                return;
            case 26:
                ((mf2) obj).c(true);
                return;
            case 27:
                eg2 eg2Var = (eg2) obj;
                if (eg2Var.s1.L0() + 10 >= eg2Var.m1.b()) {
                    eg2Var.F0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                zp2 zp2Var = (zp2) obj;
                zp2Var.w.b(zp2Var.d);
                return;
        }
    }

    public y(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(RecyclerView recyclerView, int i, int i2) {
    }
}
