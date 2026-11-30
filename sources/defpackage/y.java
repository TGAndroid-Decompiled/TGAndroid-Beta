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
public final class y extends kb9 {
    public final byte a;
    public final Object b;

    public y(yf1 yf1Var) {
        this.a = (byte) 13;
        this.b = yf1Var;
        Typeface typeface = hl.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        int i2;
        ba9 ba9Var2;
        ba9 ba9Var3;
        int top;
        int i3;
        ba9 ba9Var4;
        ba9 ba9Var5;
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
                i20 i20Var = (i20) obj;
                p10 p10Var = i20Var.r1;
                if (i == 0) {
                    int M = hl.M(13.0f);
                    int i4 = i20Var.t2;
                    int i5 = i20Var.t0;
                    if (((i4 - i5) - M) + i5 < a.getCurrentActionBarHeight() && p10Var.canScrollVertically(1) && (ba9Var = (ba9) p10Var.L(i20Var.o2 ? 1 : 0)) != null) {
                        View view = ba9Var.a;
                        if (view.getTop() > hl.M(7.0f)) {
                            p10Var.z0(0, view.getTop() - hl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    hl.u1(i20Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 13:
                yf1 yf1Var = (yf1) obj;
                if (i == 1) {
                    yf1Var.T = true;
                    yf1Var.W = true;
                    return;
                } else if (i == 0) {
                    yf1Var.T = false;
                    yf1Var.W = false;
                    yf1Var.P0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == 1) {
                    hl.u1(((cv1) obj).m1);
                    return;
                }
                return;
            case 17:
                r22 r22Var = (r22) obj;
                fu fuVar = r22Var.n;
                s12 s12Var = r22Var.b;
                if (i == 0) {
                    int M2 = hl.M(13.0f);
                    r7 r7Var = s12Var.X2;
                    if (r7Var != null) {
                        i2 = hl.M(r7Var.getAlpha() * 26.0f);
                    } else {
                        i2 = 0;
                    }
                    int i6 = M2 + i2;
                    int i7 = s12Var.t0;
                    if (((s12Var.Y3[0] - i7) - i6) + i7 < a.getCurrentActionBarHeight() && (ba9Var2 = (ba9) fuVar.L(0)) != null) {
                        View view2 = ba9Var2.a;
                        if (view2.getTop() > hl.M(7.0f)) {
                            fuVar.z0(0, view2.getTop() - hl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 19:
                z32 z32Var = (z32) obj;
                s12 s12Var2 = z32Var.b;
                n32 n32Var = z32Var.r;
                if (i == 0) {
                    int M3 = hl.M(13.0f);
                    int i8 = s12Var2.t0;
                    if (((s12Var2.Y3[0] - i8) - M3) + i8 < a.getCurrentActionBarHeight() && (ba9Var3 = (ba9) n32Var.L(0)) != null && (top = (ba9Var3.a.getTop() - hl.m) - hl.M(56.0f)) > 0) {
                        n32Var.z0(0, top, null);
                    }
                }
                if (i == 1 && z32Var.c0 && n32Var.getAdapter() == z32Var.E) {
                    hl.u1(s12Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                z32Var.V = z;
                return;
            case 20:
                a42 a42Var = (a42) obj;
                ra9 ra9Var = a42Var.r;
                s12 s12Var3 = a42Var.b;
                if (i == 0) {
                    int M4 = hl.M(13.0f);
                    r7 r7Var2 = s12Var3.X2;
                    if (r7Var2 != null) {
                        i3 = hl.M(r7Var2.getAlpha() * 26.0f);
                    } else {
                        i3 = 0;
                    }
                    int i9 = M4 + i3;
                    int i10 = s12Var3.t0;
                    if (((s12Var3.Y3[0] - i10) - i9) + i10 < a.getCurrentActionBarHeight() && (ba9Var4 = (ba9) ra9Var.L(0)) != null) {
                        View view3 = ba9Var4.a;
                        if (view3.getTop() > hl.M(7.0f)) {
                            ra9Var.z0(0, view3.getTop() - hl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                h72 h72Var = (h72) obj;
                nsb nsbVar = h72Var.s;
                if (i == 0) {
                    int M5 = hl.M(13.0f);
                    s12 s12Var4 = h72Var.b;
                    int i11 = s12Var4.t0;
                    if (((s12Var4.Y3[0] - i11) - M5) + i11 < a.getCurrentActionBarHeight() && (ba9Var5 = (ba9) nsbVar.L(1)) != null && (top2 = (ba9Var5.a.getTop() - hl.m) - hl.M(65.0f)) > 0) {
                        nsbVar.z0(0, top2, null);
                    }
                    int i12 = h72Var.X0;
                    if (i12 >= 0) {
                        h72Var.k0(i12);
                        h72Var.X0 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 24:
                if (i == 1) {
                    hl.u1(((zd2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 27:
                if (i == 1) {
                    hl.u1(((lg2) obj).getParentActivity().getCurrentFocus());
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
        ti4 ti4Var;
        oi5 oi5Var;
        ub9 U;
        byte b = this.a;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b1) obj).k1(true);
                return;
            case 1:
                ((ff2) obj).run();
                return;
            case 2:
                hs hsVar = (hs) obj;
                if (!hsVar.J && !hsVar.r && hsVar.d.M0() > hsVar.F - 2) {
                    hsVar.a0();
                    return;
                }
                return;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    hl.u1(oVar.i0.c0);
                    return;
                }
                return;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    sw swVar = oVar2.L;
                    if (swVar != null) {
                        swVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    sw swVar2 = oVar2.L;
                    if (swVar2 == null || swVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                i20 i20Var = (i20) obj;
                e76 e76Var = i20Var.s1;
                i20Var.V0();
                i20Var.U0();
                if (!i20Var.p1) {
                    int K0 = e76Var.K0();
                    if (i20Var.o2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(e76Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (qia.K0) {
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
                dm0 dm0Var = (dm0) obj;
                if (!dm0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(dm0Var.w)) {
                        dm0Var.e.d();
                    } else {
                        db dbVar = dm0Var.f;
                        if (dbVar != null) {
                            dbVar.d();
                        }
                    }
                }
                if (dm0Var.a.J1) {
                    hl.u1(dm0Var.fragmentView);
                    return;
                }
                return;
            case 7:
                tx1 tx1Var = (tx1) obj;
                View m = tx1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                tx1Var.h = f2;
                tx1Var.b();
                return;
            case 8:
                zs0 zs0Var = (zs0) obj;
                oz ozVar = zs0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    zs0Var.removeCallbacks(ozVar);
                    zs0Var.post(ozVar);
                    return;
                }
                return;
            case 9:
                ((rqa) obj).invalidate();
                return;
            case 10:
                ((h41) obj).l0();
                return;
            case 11:
                a71 a71Var = (a71) obj;
                if (a71Var.b.canScrollVertically(-1) || a71.Z(a71Var).y()) {
                    z = true;
                }
                fm0 fm0Var = a71Var.T;
                if (fm0Var != null) {
                    fm0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((l81) obj).t0();
                return;
            case 13:
                yf1 yf1Var = (yf1) obj;
                yf1Var.w.invalidate();
                if (i2 != 0 && yf1Var.T && !yf1Var.R && yf1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = yf1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    yf1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    yf1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    yf1Var.S.playTogether(ObjectAnimator.ofFloat(yf1Var.N, "alpha", 1.0f));
                    yf1Var.S.addListener(new lb1(this, (byte) 1));
                    yf1Var.S.start();
                }
                yf1Var.K0(true);
                yf1Var.g1();
                return;
            case 14:
                pg1 pg1Var = (pg1) obj;
                long j = pg1Var.S;
                while (true) {
                    if (i4 < pg1Var.c.getChildCount()) {
                        if (!(pg1Var.c.getChildAt(i4) instanceof ul4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                kt0.g(pg1.z0(pg1Var)).d(j).a();
                kt0.g(pg1.A0(pg1Var)).e(j).a();
                return;
            case 15:
            case 24:
            default:
                return;
            case 16:
                c22 c22Var = (c22) obj;
                c22Var.b.I1(c22Var, i2);
                return;
            case 17:
                r22 r22Var = (r22) obj;
                if (r22Var.n.getChildCount() > 0) {
                    r22Var.b.I1(r22Var, i2);
                    return;
                }
                return;
            case 18:
                g32 g32Var = (g32) obj;
                g32Var.b.I1(g32Var, i2);
                g32Var.S();
                return;
            case 19:
                z32 z32Var = (z32) obj;
                v22 v22Var = z32Var.F;
                z32Var.b.I1(z32Var, i2);
                z32Var.Z();
                xa9 adapter = z32Var.r.getAdapter();
                y32 y32Var = z32Var.E;
                if (adapter == y32Var) {
                    int K02 = v22Var.K0();
                    int M0 = v22Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        y32 y32Var2 = y32Var.Y.E;
                        if (!y32Var2.T && !y32Var2.W && (ti4Var = y32Var.E) != null) {
                            y32Var.Z(y32Var.y, y32Var.F, y32Var.G, ti4Var, y32Var.K, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                a42 a42Var = (a42) obj;
                a42Var.b.I1(a42Var, i2);
                a42Var.w.setTranslationY(Math.max(0, a42Var.getCurrentItemTop()));
                return;
            case 21:
                h72 h72Var = (h72) obj;
                v22 v22Var2 = h72Var.x;
                h72Var.b.I1(h72Var, i2);
                z62 z62Var = h72Var.y;
                if (z62Var != null && z62Var.s) {
                    vib delegate = z62Var.getDelegate();
                    if (delegate instanceof kl8) {
                        nsb nsbVar = h72Var.s;
                        View G = nsbVar.G((kl8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = nsbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (z62Var.getDirection() == 0) {
                                z62Var.setTranslationY((view.getY() - hl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                z62Var.setTranslationY(view.getY());
                            }
                            if (b4 < v22Var2.K0() || b4 > v22Var2.M0()) {
                                z62Var.f();
                            }
                        } else {
                            z62Var.f();
                        }
                    } else {
                        z62Var.f();
                    }
                }
                if (i2 != 0 && (oi5Var = h72Var.E) != null) {
                    oi5Var.a();
                    return;
                }
                return;
            case 22:
                m72 m72Var = (m72) obj;
                m72Var.b.I1(m72Var, i2);
                m72Var.Q();
                return;
            case 23:
                d82 d82Var = (d82) obj;
                d82Var.b.I1(d82Var, i2);
                return;
            case 25:
                ((ge2) obj).c(true);
                return;
            case 26:
                ye2 ye2Var = (ye2) obj;
                if (ye2Var.w1.L0() + 10 >= ye2Var.q1.b()) {
                    ye2Var.L0();
                    return;
                }
                return;
            case 27:
                return;
            case 28:
                so2 so2Var = (so2) obj;
                so2Var.w.b(so2Var.d);
                return;
            case 29:
                hp2 hp2Var = (hp2) obj;
                if (hp2Var.A1.J1) {
                    hl.u1(hp2Var.y1.r);
                    return;
                }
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
