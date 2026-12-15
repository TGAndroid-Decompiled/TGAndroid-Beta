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
public final class y extends rg9 {
    public final byte a;
    public final Object b;

    public y(ih1 ih1Var) {
        this.a = (byte) 13;
        this.b = ih1Var;
        Typeface typeface = bm.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        kf9 kf9Var;
        kf9 kf9Var2;
        kf9 kf9Var3;
        int top;
        kf9 kf9Var4;
        kf9 kf9Var5;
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
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && x20Var.canScrollVertically(1) && (kf9Var = (kf9) x20Var.M(p30Var.k2 ? 1 : 0)) != null) {
                        View view = kf9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            x20Var.B0(0, view.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    bm.w1(p30Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                ih1 ih1Var = (ih1) obj;
                if (i == 1) {
                    ih1Var.T = true;
                    ih1Var.W = true;
                    return;
                } else if (i == 0) {
                    ih1Var.T = false;
                    ih1Var.W = false;
                    ih1Var.R0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    bm.w1(((gw1) obj).m1);
                    return;
                }
                return;
            case 18:
                z32 z32Var = (z32) obj;
                cv cvVar = z32Var.J;
                b32 b32Var = z32Var.d;
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i4 = b32Var.s;
                    if (((b32Var.f3.b[0] - i4) - q0) + i4 < b32Var.N0() && (kf9Var2 = (kf9) cvVar.M(0)) != null) {
                        View view2 = kf9Var2.a;
                        if (view2.getTop() > bm.M(7.0f)) {
                            cvVar.B0(0, view2.getTop() - bm.M(7.0f), null);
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
                    if (((b32Var2.f3.b[0] - i5) - q02) + i5 < b32Var2.N0() && (kf9Var3 = (kf9) v42Var.M(0)) != null && (top = (kf9Var3.a.getTop() - b32Var2.T.c) - b32Var2.N0()) > 0) {
                        v42Var.B0(0, top, null);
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
                ag9 ag9Var = i52Var.K;
                b32 b32Var3 = i52Var.d;
                if (i == 0) {
                    int q03 = b32Var3.q0();
                    int i6 = b32Var3.s;
                    if (((b32Var3.f3.b[0] - i6) - q03) + i6 < b32Var3.N0() && (kf9Var4 = (kf9) ag9Var.M(0)) != null) {
                        View view3 = kf9Var4.a;
                        if (view3.getTop() > bm.M(7.0f)) {
                            ag9Var.B0(0, view3.getTop() - bm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                v82 v82Var = (v82) obj;
                lyb lybVar = v82Var.L;
                b32 b32Var4 = v82Var.d;
                if (i == 0) {
                    int q04 = b32Var4.q0();
                    int i7 = b32Var4.s;
                    if (((b32Var4.f3.b[0] - i7) - q04) + i7 < b32Var4.N0() && (kf9Var5 = (kf9) lybVar.M(1)) != null && (top2 = (kf9Var5.a.getTop() - b32Var4.T.c) - bm.M(65.0f)) > 0) {
                        lybVar.B0(0, top2, null);
                    }
                    int i8 = v82Var.i1;
                    if (i8 >= 0) {
                        v82Var.z0(i8);
                        v82Var.i1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    bm.w1(((xf2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    bm.w1(((ji2) obj).getParentActivity().getCurrentFocus());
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
        nl4 nl4Var;
        tm5 tm5Var;
        bh9 V;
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
                ((ch2) obj).run();
                return;
            case 2:
                gt gtVar = (gt) obj;
                if (!gtVar.J && !gtVar.r && gtVar.d.M0() > gtVar.F - 2) {
                    gtVar.c0();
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
                p30 p30Var = (p30) obj;
                lb6 lb6Var = p30Var.o1;
                p30Var.P0();
                p30Var.O0();
                if (!p30Var.l1) {
                    int K0 = lb6Var.K0();
                    if (p30Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(lb6Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.y();
                    if (doa.K0) {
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
                mn0 mn0Var = (mn0) obj;
                if (!mn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(mn0Var.w)) {
                        mn0Var.e.d();
                    } else {
                        gb gbVar = mn0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (mn0Var.a.J1) {
                    bm.w1(mn0Var.fragmentView);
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
                ((jwa) obj).invalidate();
                return;
            case 10:
                ((p51) obj).n0();
                return;
            case 11:
                l81 l81Var = (l81) obj;
                if (l81Var.b.canScrollVertically(-1) || l81.b0(l81Var).M()) {
                    z = true;
                }
                on0 on0Var = l81Var.T;
                if (on0Var != null) {
                    on0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((y91) obj).v0();
                return;
            case 13:
                ih1 ih1Var = (ih1) obj;
                ih1Var.w.invalidate();
                if (i2 != 0 && ih1Var.T && !ih1Var.R && ih1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = ih1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    ih1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    ih1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    ih1Var.S.playTogether(ObjectAnimator.ofFloat(ih1Var.N, "alpha", 1.0f));
                    ih1Var.S.addListener(new o91(this, (byte) 3));
                    ih1Var.S.start();
                }
                ih1Var.M0(true);
                ih1Var.i1();
                return;
            case 14:
                zh1 zh1Var = (zh1) obj;
                long j = zh1Var.S;
                while (true) {
                    if (i4 < zh1Var.c.getChildCount()) {
                        if (!(zh1Var.c.getChildAt(i4) instanceof oo4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                tu0.g(zh1.B0(zh1Var)).d(j).a();
                tu0.g(zh1.C0(zh1Var)).e(j).a();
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
                        recyclerView.H0();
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
                o42Var.h0();
                return;
            case 20:
                h52 h52Var = (h52) obj;
                d42 d42Var = h52Var.Q;
                h52Var.d.q1(h52Var, i2);
                h52Var.n0();
                fg9 adapter = h52Var.K.getAdapter();
                g52 g52Var = h52Var.P;
                if (adapter == g52Var) {
                    int K02 = d42Var.K0();
                    int M0 = d42Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        g52 g52Var2 = g52Var.Y.P;
                        if (!g52Var2.T && !g52Var2.W && (nl4Var = g52Var.E) != null) {
                            g52Var.Z(g52Var.y, g52Var.F, g52Var.G, nl4Var, g52Var.K, false);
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
                    sob delegate = m82Var.getDelegate();
                    if (delegate instanceof qq8) {
                        lyb lybVar = v82Var.L;
                        View H = lybVar.H((qq8) delegate);
                        if (H == null) {
                            V = null;
                        } else {
                            V = lybVar.V(H);
                        }
                        if (V != null) {
                            View view = V.a;
                            int b4 = V.b();
                            if (m82Var.getDirection() == 0) {
                                m82Var.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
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
                if (i2 != 0 && (tm5Var = v82Var.P) != null) {
                    tm5Var.a();
                    return;
                }
                return;
            case 23:
                a92 a92Var = (a92) obj;
                a92Var.d.q1(a92Var, i2);
                a92Var.f0();
                return;
            case 24:
                r92 r92Var = (r92) obj;
                r92Var.d.q1(r92Var, i2);
                return;
            case 26:
                ((dg2) obj).c(true);
                return;
            case 27:
                vg2 vg2Var = (vg2) obj;
                if (vg2Var.s1.L0() + 10 >= vg2Var.m1.b()) {
                    vg2Var.F0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                tq2 tq2Var = (tq2) obj;
                tq2Var.w.b(tq2Var.d);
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
