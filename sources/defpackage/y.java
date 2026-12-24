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
public final class y extends si9 {
    public final byte a;
    public final Object b;

    public y(fh1 fh1Var) {
        this.a = (byte) 13;
        this.b = fh1Var;
        Typeface typeface = bm.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lh9 lh9Var;
        lh9 lh9Var2;
        lh9 lh9Var3;
        int top;
        lh9 lh9Var4;
        lh9 lh9Var5;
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
                    int M = bm.M(13.0f);
                    int i2 = p30Var.p2;
                    int i3 = p30Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && x20Var.canScrollVertically(1) && (lh9Var = (lh9) x20Var.N(p30Var.k2 ? 1 : 0)) != null) {
                        View view = lh9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            x20Var.C0(0, view.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    bm.x1(p30Var.getCurrentFocus());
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
                    bm.x1(((zv1) obj).n1);
                    return;
                }
                return;
            case 18:
                t32 t32Var = (t32) obj;
                cv cvVar = t32Var.J;
                u22 u22Var = t32Var.d;
                if (i == 0) {
                    int q0 = u22Var.q0();
                    int i4 = u22Var.s;
                    if (((u22Var.f3.b[0] - i4) - q0) + i4 < u22Var.N0() && (lh9Var2 = (lh9) cvVar.N(0)) != null) {
                        View view2 = lh9Var2.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            cvVar.C0(0, view2.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                b52 b52Var = (b52) obj;
                p42 p42Var = b52Var.K;
                u22 u22Var2 = b52Var.d;
                if (i == 0) {
                    int q02 = u22Var2.q0();
                    int i5 = u22Var2.s;
                    if (((u22Var2.f3.b[0] - i5) - q02) + i5 < u22Var2.N0() && (lh9Var3 = (lh9) p42Var.N(0)) != null && (top = (lh9Var3.a.getTop() - u22Var2.T.c) - u22Var2.N0()) > 0) {
                        p42Var.C0(0, top, null);
                    }
                }
                if (i == 1 && b52Var.n0 && p42Var.getAdapter() == b52Var.P) {
                    u22Var2.j(u22Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                b52Var.j0 = z;
                return;
            case 21:
                c52 c52Var = (c52) obj;
                bi9 bi9Var = c52Var.K;
                u22 u22Var3 = c52Var.d;
                if (i == 0) {
                    int q03 = u22Var3.q0();
                    int i6 = u22Var3.s;
                    if (((u22Var3.f3.b[0] - i6) - q03) + i6 < u22Var3.N0() && (lh9Var4 = (lh9) bi9Var.N(0)) != null) {
                        View view3 = lh9Var4.a;
                        if (view3.getTop() > bm.M(7.0f)) {
                            bi9Var.C0(0, view3.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                q82 q82Var = (q82) obj;
                f1c f1cVar = q82Var.L;
                u22 u22Var4 = q82Var.d;
                if (i == 0) {
                    int q04 = u22Var4.q0();
                    int i7 = u22Var4.s;
                    if (((u22Var4.f3.b[0] - i7) - q04) + i7 < u22Var4.N0() && (lh9Var5 = (lh9) f1cVar.N(1)) != null && (top2 = (lh9Var5.a.getTop() - u22Var4.T.c) - bm.M(65.0f)) > 0) {
                        f1cVar.C0(0, top2, null);
                    }
                    int i8 = q82Var.i1;
                    if (i8 >= 0) {
                        q82Var.z0(i8);
                        q82Var.i1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    bm.x1(((xf2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    bm.x1(((ji2) obj).getParentActivity().getCurrentFocus());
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
        ml4 ml4Var;
        jn5 jn5Var;
        cj9 W;
        byte b = this.a;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b1) obj).f1(true);
                return;
            case 1:
                ((ch2) obj).run();
                return;
            case 2:
                gt gtVar = (gt) obj;
                if (!gtVar.J && !gtVar.r && gtVar.d.M0() > gtVar.F - 2) {
                    gtVar.b0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    bm.x1(oVar.i0.c0);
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
                p30 p30Var = (p30) obj;
                cc6 cc6Var = p30Var.o1;
                p30Var.Q0();
                p30Var.P0();
                if (!p30Var.l1) {
                    int K0 = cc6Var.K0();
                    if (p30Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(cc6Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.y();
                    if (hqa.L0) {
                        if (K0 < 10) {
                            MediaController.y().N();
                            return;
                        }
                        return;
                    } else if (K0 + i3 > b2 - 10) {
                        MediaController.y().N();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                kn0 kn0Var = (kn0) obj;
                if (!kn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(kn0Var.w)) {
                        kn0Var.e.d();
                    } else {
                        gb gbVar = kn0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (kn0Var.a.J1) {
                    bm.x1(kn0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                ry1 ry1Var = (ry1) obj;
                View m = ry1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                ry1Var.h = f2;
                ry1Var.b();
                return;
            case 8:
                eu0 eu0Var = (eu0) obj;
                ys0 ys0Var = eu0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    eu0Var.removeCallbacks(ys0Var);
                    eu0Var.post(ys0Var);
                    return;
                }
                return;
            case 9:
                ((oya) obj).invalidate();
                return;
            case 10:
                ((m51) obj).m0();
                return;
            case 11:
                i81 i81Var = (i81) obj;
                if (i81Var.b.canScrollVertically(-1) || i81.a0(i81Var).L()) {
                    z = true;
                }
                mn0 mn0Var = i81Var.T;
                if (mn0Var != null) {
                    mn0Var.a(z, true);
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
                fh1Var.h1();
                return;
            case 14:
                wh1 wh1Var = (wh1) obj;
                long j = wh1Var.S;
                while (true) {
                    if (i4 < wh1Var.c.getChildCount()) {
                        if (!(wh1Var.c.getChildAt(i4) instanceof po4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                pu0.g(wh1.B0(wh1Var)).d(j).a();
                pu0.g(wh1.C0(wh1Var)).e(j).a();
                return;
            case 15:
            case 25:
            default:
                return;
            case 16:
                u22 u22Var = (u22) obj;
                i22 i22Var = u22Var.H1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && u22Var.S0 && u22Var.y0(recyclerView) && u22Var.E3 == null) {
                    int currentItemTop = i22Var.getCurrentItemTop();
                    int n0 = u22Var.n0(i22Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - n0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                e32 e32Var = (e32) obj;
                e32Var.d.q1(e32Var, i2);
                return;
            case 18:
                t32 t32Var = (t32) obj;
                if (t32Var.J.getChildCount() > 0) {
                    t32Var.d.q1(t32Var, i2);
                    return;
                }
                return;
            case 19:
                i42 i42Var = (i42) obj;
                i42Var.d.q1(i42Var, i2);
                i42Var.g0();
                return;
            case 20:
                b52 b52Var = (b52) obj;
                x32 x32Var = b52Var.Q;
                b52Var.d.q1(b52Var, i2);
                b52Var.m0();
                gi9 adapter = b52Var.K.getAdapter();
                a52 a52Var = b52Var.P;
                if (adapter == a52Var) {
                    int K02 = x32Var.K0();
                    int M0 = x32Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        a52 a52Var2 = a52Var.Y.P;
                        if (!a52Var2.T && !a52Var2.W && (ml4Var = a52Var.E) != null) {
                            a52Var.Z(a52Var.y, a52Var.F, a52Var.G, ml4Var, a52Var.K, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                c52 c52Var = (c52) obj;
                c52Var.d.q1(c52Var, i2);
                c52Var.M.setTranslationY(Math.max(0, c52Var.getCurrentItemTop()));
                return;
            case 22:
                q82 q82Var = (q82) obj;
                x32 x32Var2 = q82Var.N;
                q82Var.d.q1(q82Var, i2);
                h82 h82Var = q82Var.O;
                if (h82Var != null && h82Var.s) {
                    lrb delegate = h82Var.getDelegate();
                    if (delegate instanceof ms8) {
                        f1c f1cVar = q82Var.L;
                        View I = f1cVar.I((ms8) delegate);
                        if (I == null) {
                            W = null;
                        } else {
                            W = f1cVar.W(I);
                        }
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (h82Var.getDirection() == 0) {
                                h82Var.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                h82Var.setTranslationY(view.getY());
                            }
                            if (b4 < x32Var2.K0() || b4 > x32Var2.M0()) {
                                h82Var.f();
                            }
                        } else {
                            h82Var.f();
                        }
                    } else {
                        h82Var.f();
                    }
                }
                if (i2 != 0 && (jn5Var = q82Var.P) != null) {
                    jn5Var.a();
                    return;
                }
                return;
            case 23:
                v82 v82Var = (v82) obj;
                v82Var.d.q1(v82Var, i2);
                v82Var.e0();
                return;
            case 24:
                m92 m92Var = (m92) obj;
                m92Var.d.q1(m92Var, i2);
                return;
            case 26:
                ((dg2) obj).c(true);
                return;
            case 27:
                vg2 vg2Var = (vg2) obj;
                if (vg2Var.s1.L0() + 10 >= vg2Var.m1.b()) {
                    vg2Var.G0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                rq2 rq2Var = (rq2) obj;
                rq2Var.w.b(rq2Var.d);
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
