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
public final class y extends yf9 {
    public final byte a;
    public final Object b;

    public y(hh1 hh1Var) {
        this.a = (byte) 13;
        this.b = hh1Var;
        Typeface typeface = bm.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        re9 re9Var2;
        re9 re9Var3;
        int top;
        re9 re9Var4;
        re9 re9Var5;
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
                q30 q30Var = (q30) obj;
                y20 y20Var = q30Var.n1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i2 = q30Var.p2;
                    int i3 = q30Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && y20Var.canScrollVertically(1) && (re9Var = (re9) y20Var.L(q30Var.k2 ? 1 : 0)) != null) {
                        View view = re9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            y20Var.A0(0, view.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    bm.w1(q30Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                hh1 hh1Var = (hh1) obj;
                if (i == 1) {
                    hh1Var.T = true;
                    hh1Var.W = true;
                    return;
                } else if (i == 0) {
                    hh1Var.T = false;
                    hh1Var.W = false;
                    hh1Var.Q0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    bm.w1(((kw1) obj).m1);
                    return;
                }
                return;
            case 18:
                d42 d42Var = (d42) obj;
                cv cvVar = d42Var.J;
                f32 f32Var = d42Var.d;
                if (i == 0) {
                    int q0 = f32Var.q0();
                    int i4 = f32Var.s;
                    if (((f32Var.f3.b[0] - i4) - q0) + i4 < f32Var.N0() && (re9Var2 = (re9) cvVar.L(0)) != null) {
                        View view2 = re9Var2.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            cvVar.A0(0, view2.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                l52 l52Var = (l52) obj;
                z42 z42Var = l52Var.K;
                f32 f32Var2 = l52Var.d;
                if (i == 0) {
                    int q02 = f32Var2.q0();
                    int i5 = f32Var2.s;
                    if (((f32Var2.f3.b[0] - i5) - q02) + i5 < f32Var2.N0() && (re9Var3 = (re9) z42Var.L(0)) != null && (top = (re9Var3.a.getTop() - f32Var2.T.c) - f32Var2.N0()) > 0) {
                        z42Var.A0(0, top, null);
                    }
                }
                if (i == 1 && l52Var.n0 && z42Var.getAdapter() == l52Var.P) {
                    f32Var2.j(f32Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                l52Var.j0 = z;
                return;
            case 21:
                m52 m52Var = (m52) obj;
                hf9 hf9Var = m52Var.K;
                f32 f32Var3 = m52Var.d;
                if (i == 0) {
                    int q03 = f32Var3.q0();
                    int i6 = f32Var3.s;
                    if (((f32Var3.f3.b[0] - i6) - q03) + i6 < f32Var3.N0() && (re9Var4 = (re9) hf9Var.L(0)) != null) {
                        View view3 = re9Var4.a;
                        if (view3.getTop() > bm.M(7.0f)) {
                            hf9Var.A0(0, view3.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                x82 x82Var = (x82) obj;
                dxb dxbVar = x82Var.L;
                f32 f32Var4 = x82Var.d;
                if (i == 0) {
                    int q04 = f32Var4.q0();
                    int i7 = f32Var4.s;
                    if (((f32Var4.f3.b[0] - i7) - q04) + i7 < f32Var4.N0() && (re9Var5 = (re9) dxbVar.L(1)) != null && (top2 = (re9Var5.a.getTop() - f32Var4.T.c) - bm.M(65.0f)) > 0) {
                        dxbVar.A0(0, top2, null);
                    }
                    int i8 = x82Var.i1;
                    if (i8 >= 0) {
                        x82Var.y0(i8);
                        x82Var.i1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    bm.w1(((pf2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    bm.w1(((ai2) obj).getParentActivity().getCurrentFocus());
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
        zl5 zl5Var;
        ig9 U;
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
                ((ug2) obj).run();
                return;
            case 2:
                ft ftVar = (ft) obj;
                if (!ftVar.J && !ftVar.r && ftVar.d.M0() > ftVar.F - 2) {
                    ftVar.b0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    bm.w1(oVar.i0.c0);
                    return;
                }
                return;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    px pxVar = oVar2.L;
                    if (pxVar != null) {
                        pxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    px pxVar2 = oVar2.L;
                    if (pxVar2 == null || pxVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                q30 q30Var = (q30) obj;
                ra6 ra6Var = q30Var.o1;
                q30Var.P0();
                q30Var.O0();
                if (!q30Var.l1) {
                    int K0 = ra6Var.K0();
                    if (q30Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(ra6Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (bna.J0) {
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
                ln0 ln0Var = (ln0) obj;
                if (!ln0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(ln0Var.w)) {
                        ln0Var.e.d();
                    } else {
                        gb gbVar = ln0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (ln0Var.a.J1) {
                    bm.w1(ln0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                cz1 cz1Var = (cz1) obj;
                View m = cz1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                cz1Var.h = f2;
                cz1Var.b();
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
                ((hva) obj).invalidate();
                return;
            case 10:
                ((p51) obj).m0();
                return;
            case 11:
                i81 i81Var = (i81) obj;
                if (i81Var.b.canScrollVertically(-1) || i81.a0(i81Var).M()) {
                    z = true;
                }
                nn0 nn0Var = i81Var.T;
                if (nn0Var != null) {
                    nn0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((v91) obj).u0();
                return;
            case 13:
                hh1 hh1Var = (hh1) obj;
                hh1Var.w.invalidate();
                if (i2 != 0 && hh1Var.T && !hh1Var.R && hh1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = hh1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    hh1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    hh1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    hh1Var.S.playTogether(ObjectAnimator.ofFloat(hh1Var.N, "alpha", 1.0f));
                    hh1Var.S.addListener(new l91(this, (byte) 3));
                    hh1Var.S.start();
                }
                hh1Var.L0(true);
                hh1Var.h1();
                return;
            case 14:
                yh1 yh1Var = (yh1) obj;
                long j = yh1Var.S;
                while (true) {
                    if (i4 < yh1Var.c.getChildCount()) {
                        if (!(yh1Var.c.getChildAt(i4) instanceof bo4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                tu0.g(yh1.A0(yh1Var)).d(j).a();
                tu0.g(yh1.B0(yh1Var)).e(j).a();
                return;
            case 15:
            case 25:
            default:
                return;
            case 16:
                f32 f32Var = (f32) obj;
                t22 t22Var = f32Var.H1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && f32Var.S0 && f32Var.y0(recyclerView) && f32Var.E3 == null) {
                    int currentItemTop = t22Var.getCurrentItemTop();
                    int o0 = f32Var.o0(t22Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.G0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                p32 p32Var = (p32) obj;
                p32Var.d.q1(p32Var, i2);
                return;
            case 18:
                d42 d42Var = (d42) obj;
                if (d42Var.J.getChildCount() > 0) {
                    d42Var.d.q1(d42Var, i2);
                    return;
                }
                return;
            case 19:
                s42 s42Var = (s42) obj;
                s42Var.d.q1(s42Var, i2);
                s42Var.g0();
                return;
            case 20:
                l52 l52Var = (l52) obj;
                h42 h42Var = l52Var.Q;
                l52Var.d.q1(l52Var, i2);
                l52Var.m0();
                mf9 adapter = l52Var.K.getAdapter();
                k52 k52Var = l52Var.P;
                if (adapter == k52Var) {
                    int K02 = h42Var.K0();
                    int M0 = h42Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        k52 k52Var2 = k52Var.Y.P;
                        if (!k52Var2.T && !k52Var2.W && (bl4Var = k52Var.E) != null) {
                            k52Var.Z(k52Var.y, k52Var.F, k52Var.G, bl4Var, k52Var.K, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                m52 m52Var = (m52) obj;
                m52Var.d.q1(m52Var, i2);
                m52Var.M.setTranslationY(Math.max(0, m52Var.getCurrentItemTop()));
                return;
            case 22:
                x82 x82Var = (x82) obj;
                h42 h42Var2 = x82Var.N;
                x82Var.d.q1(x82Var, i2);
                p82 p82Var = x82Var.O;
                if (p82Var != null && p82Var.s) {
                    lnb delegate = p82Var.getDelegate();
                    if (delegate instanceof aq8) {
                        dxb dxbVar = x82Var.L;
                        View G = dxbVar.G((aq8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = dxbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (p82Var.getDirection() == 0) {
                                p82Var.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                p82Var.setTranslationY(view.getY());
                            }
                            if (b4 < h42Var2.K0() || b4 > h42Var2.M0()) {
                                p82Var.f();
                            }
                        } else {
                            p82Var.f();
                        }
                    } else {
                        p82Var.f();
                    }
                }
                if (i2 != 0 && (zl5Var = x82Var.P) != null) {
                    zl5Var.a();
                    return;
                }
                return;
            case 23:
                c92 c92Var = (c92) obj;
                c92Var.d.q1(c92Var, i2);
                c92Var.e0();
                return;
            case 24:
                t92 t92Var = (t92) obj;
                t92Var.d.q1(t92Var, i2);
                return;
            case 26:
                ((vf2) obj).c(true);
                return;
            case 27:
                ng2 ng2Var = (ng2) obj;
                if (ng2Var.s1.L0() + 10 >= ng2Var.m1.b()) {
                    ng2Var.F0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                iq2 iq2Var = (iq2) obj;
                iq2Var.w.b(iq2Var.d);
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
