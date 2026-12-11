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
public final class y extends pf9 {
    public final byte a;
    public final Object b;

    public y(fh1 fh1Var) {
        this.a = (byte) 13;
        this.b = fh1Var;
        Typeface typeface = am.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        ie9 ie9Var2;
        ie9 ie9Var3;
        int top;
        ie9 ie9Var4;
        ie9 ie9Var5;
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
                p30 p30Var = (p30) obj;
                x20 x20Var = p30Var.n1;
                if (i == 0) {
                    int M = am.M(13.0f);
                    int i2 = p30Var.p2;
                    int i3 = p30Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && x20Var.canScrollVertically(1) && (ie9Var = (ie9) x20Var.L(p30Var.k2 ? 1 : 0)) != null) {
                        View view = ie9Var.a;
                        if (view.getTop() > am.M(7.0f)) {
                            x20Var.A0(0, view.getTop() - am.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    am.w1(p30Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                fh1 fh1Var = (fh1) obj;
                if (i == 1) {
                    fh1Var.T = true;
                    fh1Var.W = true;
                    return;
                } else if (i == 0) {
                    fh1Var.T = false;
                    fh1Var.W = false;
                    fh1Var.R0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    am.w1(((hw1) obj).m1);
                    return;
                }
                return;
            case 18:
                z32 z32Var = (z32) obj;
                bv bvVar = z32Var.J;
                b32 b32Var = z32Var.d;
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i4 = b32Var.s;
                    if (((b32Var.f3.b[0] - i4) - q0) + i4 < b32Var.N0() && (ie9Var2 = (ie9) bvVar.L(0)) != null) {
                        View view2 = ie9Var2.a;
                        if (view2.getTop() > am.M(7.0f)) {
                            bvVar.A0(0, view2.getTop() - am.M(7.0f), null);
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
                    if (((b32Var2.f3.b[0] - i5) - q02) + i5 < b32Var2.N0() && (ie9Var3 = (ie9) v42Var.L(0)) != null && (top = (ie9Var3.a.getTop() - b32Var2.T.c) - b32Var2.N0()) > 0) {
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
                ye9 ye9Var = i52Var.K;
                b32 b32Var3 = i52Var.d;
                if (i == 0) {
                    int q03 = b32Var3.q0();
                    int i6 = b32Var3.s;
                    if (((b32Var3.f3.b[0] - i6) - q03) + i6 < b32Var3.N0() && (ie9Var4 = (ie9) ye9Var.L(0)) != null) {
                        View view3 = ie9Var4.a;
                        if (view3.getTop() > am.M(7.0f)) {
                            ye9Var.A0(0, view3.getTop() - am.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                v82 v82Var = (v82) obj;
                zwb zwbVar = v82Var.L;
                b32 b32Var4 = v82Var.d;
                if (i == 0) {
                    int q04 = b32Var4.q0();
                    int i7 = b32Var4.s;
                    if (((b32Var4.f3.b[0] - i7) - q04) + i7 < b32Var4.N0() && (ie9Var5 = (ie9) zwbVar.L(1)) != null && (top2 = (ie9Var5.a.getTop() - b32Var4.T.c) - am.M(65.0f)) > 0) {
                        zwbVar.A0(0, top2, null);
                    }
                    int i8 = v82Var.i1;
                    if (i8 >= 0) {
                        v82Var.y0(i8);
                        v82Var.i1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    am.w1(((of2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    am.w1(((zh2) obj).getParentActivity().getCurrentFocus());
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
        bl4 bl4Var;
        yl5 yl5Var;
        zf9 U;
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
                ((tg2) obj).run();
                return;
            case 2:
                ft ftVar = (ft) obj;
                if (!ftVar.J && !ftVar.r && ftVar.d.M0() > ftVar.F - 2) {
                    ftVar.c0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    am.w1(oVar.i0.c0);
                    return;
                }
                return;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    ox oxVar = oVar2.L;
                    if (oxVar != null) {
                        oxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    ox oxVar2 = oVar2.L;
                    if (oxVar2 == null || oxVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                p30 p30Var = (p30) obj;
                pa6 pa6Var = p30Var.o1;
                p30Var.P0();
                p30Var.O0();
                if (!p30Var.l1) {
                    int K0 = pa6Var.K0();
                    if (p30Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(pa6Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.y();
                    if (uma.J0) {
                        if (K0 < 10) {
                            MediaController.y().O();
                            return;
                        }
                        return;
                    } else if (K0 + i3 > b2 - 10) {
                        MediaController.y().O();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                mn0 mn0Var = (mn0) obj;
                if (!mn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(mn0Var.w)) {
                        mn0Var.e.d();
                    } else {
                        fb fbVar = mn0Var.f;
                        if (fbVar != null) {
                            fbVar.d();
                        }
                    }
                }
                if (mn0Var.a.J1) {
                    am.w1(mn0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                yy1 yy1Var = (yy1) obj;
                View m = yy1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                yy1Var.h = f2;
                yy1Var.b();
                return;
            case 8:
                iu0 iu0Var = (iu0) obj;
                ct0 ct0Var = iu0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    iu0Var.removeCallbacks(ct0Var);
                    iu0Var.post(ct0Var);
                    return;
                }
                return;
            case 9:
                ((bva) obj).invalidate();
                return;
            case 10:
                ((p51) obj).n0();
                return;
            case 11:
                i81 i81Var = (i81) obj;
                if (i81Var.b.canScrollVertically(-1) || i81.b0(i81Var).M()) {
                    z = true;
                }
                on0 on0Var = i81Var.T;
                if (on0Var != null) {
                    on0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((v91) obj).v0();
                return;
            case 13:
                fh1 fh1Var = (fh1) obj;
                fh1Var.w.invalidate();
                if (i2 != 0 && fh1Var.T && !fh1Var.R && fh1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = fh1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    fh1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    fh1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    fh1Var.S.playTogether(ObjectAnimator.ofFloat(fh1Var.N, "alpha", 1.0f));
                    fh1Var.S.addListener(new l91(this, (byte) 3));
                    fh1Var.S.start();
                }
                fh1Var.M0(true);
                fh1Var.i1();
                return;
            case 14:
                wh1 wh1Var = (wh1) obj;
                long j = wh1Var.S;
                while (true) {
                    if (i4 < wh1Var.c.getChildCount()) {
                        if (!(wh1Var.c.getChildAt(i4) instanceof ao4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                tu0.g(wh1.B0(wh1Var)).d(j).a();
                tu0.g(wh1.C0(wh1Var)).e(j).a();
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
                df9 adapter = h52Var.K.getAdapter();
                g52 g52Var = h52Var.P;
                if (adapter == g52Var) {
                    int K02 = d42Var.K0();
                    int M0 = d42Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        g52 g52Var2 = g52Var.Y.P;
                        if (!g52Var2.T && !g52Var2.W && (bl4Var = g52Var.E) != null) {
                            g52Var.Z(g52Var.y, g52Var.F, g52Var.G, bl4Var, g52Var.K, false);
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
                v82 v82Var = (v82) obj;
                d42 d42Var2 = v82Var.N;
                v82Var.d.q1(v82Var, i2);
                m82 m82Var = v82Var.O;
                if (m82Var != null && m82Var.s) {
                    hnb delegate = m82Var.getDelegate();
                    if (delegate instanceof qp8) {
                        zwb zwbVar = v82Var.L;
                        View G = zwbVar.G((qp8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = zwbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (m82Var.getDirection() == 0) {
                                m82Var.setTranslationY((view.getY() - am.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                m82Var.setTranslationY(view.getY());
                            }
                            if (b4 < d42Var2.K0() || b4 > d42Var2.M0()) {
                                m82Var.f();
                            }
                        } else {
                            m82Var.f();
                        }
                    } else {
                        m82Var.f();
                    }
                }
                if (i2 != 0 && (yl5Var = v82Var.P) != null) {
                    yl5Var.a();
                    return;
                }
                return;
            case 23:
                a92 a92Var = (a92) obj;
                a92Var.d.q1(a92Var, i2);
                a92Var.e0();
                return;
            case 24:
                r92 r92Var = (r92) obj;
                r92Var.d.q1(r92Var, i2);
                return;
            case 26:
                ((uf2) obj).c(true);
                return;
            case 27:
                mg2 mg2Var = (mg2) obj;
                if (mg2Var.s1.L0() + 10 >= mg2Var.m1.b()) {
                    mg2Var.F0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                hq2 hq2Var = (hq2) obj;
                hq2Var.w.b(hq2Var.d);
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
