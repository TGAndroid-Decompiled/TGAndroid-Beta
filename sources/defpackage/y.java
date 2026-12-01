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
public final class y extends pc9 {
    public final byte a;
    public final Object b;

    public y(kg1 kg1Var) {
        this.a = (byte) 13;
        this.b = kg1Var;
        Typeface typeface = gl.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        eb9 eb9Var;
        eb9 eb9Var2;
        eb9 eb9Var3;
        int top;
        eb9 eb9Var4;
        eb9 eb9Var5;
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
                s20 s20Var = (s20) obj;
                a20 a20Var = s20Var.n1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = s20Var.p2;
                    int i3 = s20Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && a20Var.canScrollVertically(1) && (eb9Var = (eb9) a20Var.L(s20Var.k2 ? 1 : 0)) != null) {
                        View view = eb9Var.a;
                        if (view.getTop() > gl.M(7.0f)) {
                            a20Var.A0(0, view.getTop() - gl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    gl.u1(s20Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                kg1 kg1Var = (kg1) obj;
                if (i == 1) {
                    kg1Var.T = true;
                    kg1Var.W = true;
                    return;
                } else if (i == 0) {
                    kg1Var.T = false;
                    kg1Var.W = false;
                    kg1Var.Q0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    gl.u1(((ov1) obj).m1);
                    return;
                }
                return;
            case 18:
                h32 h32Var = (h32) obj;
                eu euVar = h32Var.J;
                j22 j22Var = h32Var.d;
                if (i == 0) {
                    int q0 = j22Var.q0();
                    int i4 = j22Var.s;
                    if (((j22Var.f3.b[0] - i4) - q0) + i4 < j22Var.N0() && (eb9Var2 = (eb9) euVar.L(0)) != null) {
                        View view2 = eb9Var2.a;
                        if (view2.getTop() > gl.M(7.0f)) {
                            euVar.A0(0, view2.getTop() - gl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                p42 p42Var = (p42) obj;
                d42 d42Var = p42Var.K;
                j22 j22Var2 = p42Var.d;
                if (i == 0) {
                    int q02 = j22Var2.q0();
                    int i5 = j22Var2.s;
                    if (((j22Var2.f3.b[0] - i5) - q02) + i5 < j22Var2.N0() && (eb9Var3 = (eb9) d42Var.L(0)) != null && (top = (eb9Var3.a.getTop() - j22Var2.T.c) - j22Var2.N0()) > 0) {
                        d42Var.A0(0, top, null);
                    }
                }
                if (i == 1 && p42Var.n0 && d42Var.getAdapter() == p42Var.P) {
                    j22Var2.j(j22Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                p42Var.j0 = z;
                return;
            case 21:
                q42 q42Var = (q42) obj;
                ub9 ub9Var = q42Var.K;
                j22 j22Var3 = q42Var.d;
                if (i == 0) {
                    int q03 = j22Var3.q0();
                    int i6 = j22Var3.s;
                    if (((j22Var3.f3.b[0] - i6) - q03) + i6 < j22Var3.N0() && (eb9Var4 = (eb9) ub9Var.L(0)) != null) {
                        View view3 = eb9Var4.a;
                        if (view3.getTop() > gl.M(7.0f)) {
                            ub9Var.A0(0, view3.getTop() - gl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                b82 b82Var = (b82) obj;
                utb utbVar = b82Var.L;
                j22 j22Var4 = b82Var.d;
                if (i == 0) {
                    int q04 = j22Var4.q0();
                    int i7 = j22Var4.s;
                    if (((j22Var4.f3.b[0] - i7) - q04) + i7 < j22Var4.N0() && (eb9Var5 = (eb9) utbVar.L(1)) != null && (top2 = (eb9Var5.a.getTop() - j22Var4.T.c) - gl.M(65.0f)) > 0) {
                        utbVar.A0(0, top2, null);
                    }
                    int i8 = b82Var.i1;
                    if (i8 >= 0) {
                        b82Var.y0(i8);
                        b82Var.i1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    gl.u1(((te2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    gl.u1(((eh2) obj).getParentActivity().getCurrentFocus());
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
        qj4 qj4Var;
        lj5 lj5Var;
        zc9 U;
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
                ((yf2) obj).run();
                return;
            case 2:
                gs gsVar = (gs) obj;
                if (!gsVar.J && !gsVar.r && gsVar.d.M0() > gsVar.F - 2) {
                    gsVar.b0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    gl.u1(oVar.i0.c0);
                    return;
                }
                return;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    rw rwVar = oVar2.L;
                    if (rwVar != null) {
                        rwVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    rw rwVar2 = oVar2.L;
                    if (rwVar2 == null || rwVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                s20 s20Var = (s20) obj;
                a86 a86Var = s20Var.o1;
                s20Var.P0();
                s20Var.O0();
                if (!s20Var.l1) {
                    int K0 = a86Var.K0();
                    if (s20Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(a86Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (wja.K0) {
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
                om0 om0Var = (om0) obj;
                if (!om0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(om0Var.w)) {
                        om0Var.e.d();
                    } else {
                        cb cbVar = om0Var.f;
                        if (cbVar != null) {
                            cbVar.d();
                        }
                    }
                }
                if (om0Var.a.J1) {
                    gl.u1(om0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                fy1 fy1Var = (fy1) obj;
                View m = fy1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                fy1Var.h = f2;
                fy1Var.b();
                return;
            case 8:
                lt0 lt0Var = (lt0) obj;
                gs0 gs0Var = lt0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    lt0Var.removeCallbacks(gs0Var);
                    lt0Var.post(gs0Var);
                    return;
                }
                return;
            case 9:
                ((wra) obj).invalidate();
                return;
            case 10:
                ((s41) obj).m0();
                return;
            case 11:
                l71 l71Var = (l71) obj;
                if (l71Var.b.canScrollVertically(-1) || l71.a0(l71Var).N()) {
                    z = true;
                }
                qm0 qm0Var = l71Var.T;
                if (qm0Var != null) {
                    qm0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((x81) obj).u0();
                return;
            case 13:
                kg1 kg1Var = (kg1) obj;
                kg1Var.w.invalidate();
                if (i2 != 0 && kg1Var.T && !kg1Var.R && kg1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = kg1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    kg1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    kg1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    kg1Var.S.playTogether(ObjectAnimator.ofFloat(kg1Var.N, "alpha", 1.0f));
                    kg1Var.S.addListener(new n81(this, (byte) 3));
                    kg1Var.S.start();
                }
                kg1Var.L0(true);
                kg1Var.h1();
                return;
            case 14:
                bh1 bh1Var = (bh1) obj;
                long j = bh1Var.S;
                while (true) {
                    if (i4 < bh1Var.c.getChildCount()) {
                        if (!(bh1Var.c.getChildAt(i4) instanceof rm4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                wt0.g(bh1.A0(bh1Var)).d(j).a();
                wt0.g(bh1.B0(bh1Var)).e(j).a();
                return;
            case 15:
            case 25:
            default:
                return;
            case 16:
                j22 j22Var = (j22) obj;
                x12 x12Var = j22Var.H1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && j22Var.S0 && j22Var.y0(recyclerView) && j22Var.E3 == null) {
                    int currentItemTop = x12Var.getCurrentItemTop();
                    int o0 = j22Var.o0(x12Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.G0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                t22 t22Var = (t22) obj;
                t22Var.d.q1(t22Var, i2);
                return;
            case 18:
                h32 h32Var = (h32) obj;
                if (h32Var.J.getChildCount() > 0) {
                    h32Var.d.q1(h32Var, i2);
                    return;
                }
                return;
            case 19:
                w32 w32Var = (w32) obj;
                w32Var.d.q1(w32Var, i2);
                w32Var.g0();
                return;
            case 20:
                p42 p42Var = (p42) obj;
                l32 l32Var = p42Var.Q;
                p42Var.d.q1(p42Var, i2);
                p42Var.m0();
                cc9 adapter = p42Var.K.getAdapter();
                o42 o42Var = p42Var.P;
                if (adapter == o42Var) {
                    int K02 = l32Var.K0();
                    int M0 = l32Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        o42 o42Var2 = o42Var.Y.P;
                        if (!o42Var2.T && !o42Var2.W && (qj4Var = o42Var.E) != null) {
                            o42Var.Z(o42Var.y, o42Var.F, o42Var.G, qj4Var, o42Var.K, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                q42 q42Var = (q42) obj;
                q42Var.d.q1(q42Var, i2);
                q42Var.M.setTranslationY(Math.max(0, q42Var.getCurrentItemTop()));
                return;
            case 22:
                b82 b82Var = (b82) obj;
                l32 l32Var2 = b82Var.N;
                b82Var.d.q1(b82Var, i2);
                t72 t72Var = b82Var.O;
                if (t72Var != null && t72Var.s) {
                    bkb delegate = t72Var.getDelegate();
                    if (delegate instanceof pm8) {
                        utb utbVar = b82Var.L;
                        View G = utbVar.G((pm8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = utbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (t72Var.getDirection() == 0) {
                                t72Var.setTranslationY((view.getY() - gl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                t72Var.setTranslationY(view.getY());
                            }
                            if (b4 < l32Var2.K0() || b4 > l32Var2.M0()) {
                                t72Var.f();
                            }
                        } else {
                            t72Var.f();
                        }
                    } else {
                        t72Var.f();
                    }
                }
                if (i2 != 0 && (lj5Var = b82Var.P) != null) {
                    lj5Var.a();
                    return;
                }
                return;
            case 23:
                g82 g82Var = (g82) obj;
                g82Var.d.q1(g82Var, i2);
                g82Var.e0();
                return;
            case 24:
                x82 x82Var = (x82) obj;
                x82Var.d.q1(x82Var, i2);
                return;
            case 26:
                ((ze2) obj).c(true);
                return;
            case 27:
                rf2 rf2Var = (rf2) obj;
                if (rf2Var.s1.L0() + 10 >= rf2Var.m1.b()) {
                    rf2Var.F0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                lp2 lp2Var = (lp2) obj;
                lp2Var.w.b(lp2Var.d);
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
