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
public final class y extends ue9 {
    public final byte a;
    public final Object b;

    public y(dh1 dh1Var) {
        this.a = (byte) 13;
        this.b = dh1Var;
        Typeface typeface = ul.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        md9 md9Var2;
        md9 md9Var3;
        int top;
        md9 md9Var4;
        md9 md9Var5;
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
                l30 l30Var = (l30) obj;
                t20 t20Var = l30Var.n1;
                if (i == 0) {
                    int M = ul.M(13.0f);
                    int i2 = l30Var.p2;
                    int i3 = l30Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && t20Var.canScrollVertically(1) && (md9Var = (md9) t20Var.L(l30Var.k2 ? 1 : 0)) != null) {
                        View view = md9Var.a;
                        if (view.getTop() > ul.M(7.0f)) {
                            t20Var.A0(0, view.getTop() - ul.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ul.v1(l30Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                dh1 dh1Var = (dh1) obj;
                if (i == 1) {
                    dh1Var.T = true;
                    dh1Var.W = true;
                    return;
                } else if (i == 0) {
                    dh1Var.T = false;
                    dh1Var.W = false;
                    dh1Var.Q0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    ul.v1(((gw1) obj).m1);
                    return;
                }
                return;
            case 18:
                z32 z32Var = (z32) obj;
                xu xuVar = z32Var.J;
                b32 b32Var = z32Var.d;
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i4 = b32Var.s;
                    if (((b32Var.f3.b[0] - i4) - q0) + i4 < b32Var.N0() && (md9Var2 = (md9) xuVar.L(0)) != null) {
                        View view2 = md9Var2.a;
                        if (view2.getTop() > ul.M(7.0f)) {
                            xuVar.A0(0, view2.getTop() - ul.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                h52 h52Var = (h52) obj;
                v42 v42Var = h52Var.K;
                b32 b32Var2 = h52Var.d;
                if (i == 0) {
                    int q02 = b32Var2.q0();
                    int i5 = b32Var2.s;
                    if (((b32Var2.f3.b[0] - i5) - q02) + i5 < b32Var2.N0() && (md9Var3 = (md9) v42Var.L(0)) != null && (top = (md9Var3.a.getTop() - b32Var2.T.c) - b32Var2.N0()) > 0) {
                        v42Var.A0(0, top, null);
                    }
                }
                if (i == 1 && h52Var.n0 && v42Var.getAdapter() == h52Var.P) {
                    b32Var2.j(b32Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                h52Var.j0 = z;
                return;
            case 21:
                i52 i52Var = (i52) obj;
                ce9 ce9Var = i52Var.K;
                b32 b32Var3 = i52Var.d;
                if (i == 0) {
                    int q03 = b32Var3.q0();
                    int i6 = b32Var3.s;
                    if (((b32Var3.f3.b[0] - i6) - q03) + i6 < b32Var3.N0() && (md9Var4 = (md9) ce9Var.L(0)) != null) {
                        View view3 = md9Var4.a;
                        if (view3.getTop() > ul.M(7.0f)) {
                            ce9Var.A0(0, view3.getTop() - ul.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                t82 t82Var = (t82) obj;
                iwb iwbVar = t82Var.L;
                b32 b32Var4 = t82Var.d;
                if (i == 0) {
                    int q04 = b32Var4.q0();
                    int i7 = b32Var4.s;
                    if (((b32Var4.f3.b[0] - i7) - q04) + i7 < b32Var4.N0() && (md9Var5 = (md9) iwbVar.L(1)) != null && (top2 = (md9Var5.a.getTop() - b32Var4.T.c) - ul.M(65.0f)) > 0) {
                        iwbVar.A0(0, top2, null);
                    }
                    int i8 = t82Var.i1;
                    if (i8 >= 0) {
                        t82Var.y0(i8);
                        t82Var.i1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    ul.v1(((lf2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    ul.v1(((wh2) obj).getParentActivity().getCurrentFocus());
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
        xk4 xk4Var;
        vk5 vk5Var;
        ef9 U;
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
                ((qg2) obj).run();
                return;
            case 2:
                zs zsVar = (zs) obj;
                if (!zsVar.J && !zsVar.r && zsVar.d.M0() > zsVar.F - 2) {
                    zsVar.b0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    ul.v1(oVar.i0.c0);
                    return;
                }
                return;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    kx kxVar = oVar2.L;
                    if (kxVar != null) {
                        kxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    kx kxVar2 = oVar2.L;
                    if (kxVar2 == null || kxVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                l30 l30Var = (l30) obj;
                l96 l96Var = l30Var.o1;
                l30Var.P0();
                l30Var.O0();
                if (!l30Var.l1) {
                    int K0 = l96Var.K0();
                    if (l30Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(l96Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (fma.J0) {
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
                gn0 gn0Var = (gn0) obj;
                if (!gn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(gn0Var.w)) {
                        gn0Var.e.d();
                    } else {
                        fb fbVar = gn0Var.f;
                        if (fbVar != null) {
                            fbVar.d();
                        }
                    }
                }
                if (gn0Var.a.J1) {
                    ul.v1(gn0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                xy1 xy1Var = (xy1) obj;
                View m = xy1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                xy1Var.h = f2;
                xy1Var.b();
                return;
            case 8:
                du0 du0Var = (du0) obj;
                ys0 ys0Var = du0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    du0Var.removeCallbacks(ys0Var);
                    du0Var.post(ys0Var);
                    return;
                }
                return;
            case 9:
                ((kua) obj).invalidate();
                return;
            case 10:
                ((k51) obj).m0();
                return;
            case 11:
                d81 d81Var = (d81) obj;
                if (d81Var.b.canScrollVertically(-1) || d81.a0(d81Var).M()) {
                    z = true;
                }
                in0 in0Var = d81Var.T;
                if (in0Var != null) {
                    in0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((p91) obj).u0();
                return;
            case 13:
                dh1 dh1Var = (dh1) obj;
                dh1Var.w.invalidate();
                if (i2 != 0 && dh1Var.T && !dh1Var.R && dh1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = dh1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    dh1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    dh1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    dh1Var.S.playTogether(ObjectAnimator.ofFloat(dh1Var.N, "alpha", 1.0f));
                    dh1Var.S.addListener(new f91(this, (byte) 3));
                    dh1Var.S.start();
                }
                dh1Var.L0(true);
                dh1Var.h1();
                return;
            case 14:
                uh1 uh1Var = (uh1) obj;
                long j = uh1Var.S;
                while (true) {
                    if (i4 < uh1Var.c.getChildCount()) {
                        if (!(uh1Var.c.getChildAt(i4) instanceof wn4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                ou0.g(uh1.A0(uh1Var)).d(j).a();
                ou0.g(uh1.B0(uh1Var)).e(j).a();
                return;
            case 15:
            case 25:
            default:
                return;
            case 16:
                b32 b32Var = (b32) obj;
                p22 p22Var = b32Var.H1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && b32Var.S0 && b32Var.y0(recyclerView) && b32Var.E3 == null) {
                    int currentItemTop = p22Var.getCurrentItemTop();
                    int o0 = b32Var.o0(p22Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.G0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                l32 l32Var = (l32) obj;
                l32Var.d.q1(l32Var, i2);
                return;
            case 18:
                z32 z32Var = (z32) obj;
                if (z32Var.J.getChildCount() > 0) {
                    z32Var.d.q1(z32Var, i2);
                    return;
                }
                return;
            case 19:
                o42 o42Var = (o42) obj;
                o42Var.d.q1(o42Var, i2);
                o42Var.g0();
                return;
            case 20:
                h52 h52Var = (h52) obj;
                d42 d42Var = h52Var.Q;
                h52Var.d.q1(h52Var, i2);
                h52Var.m0();
                ie9 adapter = h52Var.K.getAdapter();
                g52 g52Var = h52Var.P;
                if (adapter == g52Var) {
                    int K02 = d42Var.K0();
                    int M0 = d42Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        g52 g52Var2 = g52Var.Y.P;
                        if (!g52Var2.T && !g52Var2.W && (xk4Var = g52Var.E) != null) {
                            g52Var.Z(g52Var.y, g52Var.F, g52Var.G, xk4Var, g52Var.K, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                i52 i52Var = (i52) obj;
                i52Var.d.q1(i52Var, i2);
                i52Var.M.setTranslationY(Math.max(0, i52Var.getCurrentItemTop()));
                return;
            case 22:
                t82 t82Var = (t82) obj;
                d42 d42Var2 = t82Var.N;
                t82Var.d.q1(t82Var, i2);
                l82 l82Var = t82Var.O;
                if (l82Var != null && l82Var.s) {
                    pmb delegate = l82Var.getDelegate();
                    if (delegate instanceof to8) {
                        iwb iwbVar = t82Var.L;
                        View G = iwbVar.G((to8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = iwbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (l82Var.getDirection() == 0) {
                                l82Var.setTranslationY((view.getY() - ul.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                l82Var.setTranslationY(view.getY());
                            }
                            if (b4 < d42Var2.K0() || b4 > d42Var2.M0()) {
                                l82Var.f();
                            }
                        } else {
                            l82Var.f();
                        }
                    } else {
                        l82Var.f();
                    }
                }
                if (i2 != 0 && (vk5Var = t82Var.P) != null) {
                    vk5Var.a();
                    return;
                }
                return;
            case 23:
                y82 y82Var = (y82) obj;
                y82Var.d.q1(y82Var, i2);
                y82Var.e0();
                return;
            case 24:
                p92 p92Var = (p92) obj;
                p92Var.d.q1(p92Var, i2);
                return;
            case 26:
                ((rf2) obj).c(true);
                return;
            case 27:
                jg2 jg2Var = (jg2) obj;
                if (jg2Var.s1.L0() + 10 >= jg2Var.m1.b()) {
                    jg2Var.F0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                dq2 dq2Var = (dq2) obj;
                dq2Var.w.b(dq2Var.d);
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
