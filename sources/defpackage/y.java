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
public final class y extends na9 {
    public final byte a;
    public final Object b;

    public y(wg1 wg1Var) {
        this.a = (byte) 14;
        this.b = wg1Var;
        Typeface typeface = hm.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        e99 e99Var;
        int i2;
        e99 e99Var2;
        e99 e99Var3;
        int top;
        int i3;
        e99 e99Var4;
        e99 e99Var5;
        int top2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    hm.t1(((xc) obj).a);
                    return;
                }
                return;
            case 5:
                if (i == 0) {
                    ((m) obj).M.Q0.U();
                    return;
                }
                return;
            case 6:
                i30 i30Var = (i30) obj;
                p20 p20Var = i30Var.r1;
                if (i == 0) {
                    int L = hm.L(13.0f);
                    int i4 = i30Var.t2;
                    int i5 = i30Var.t0;
                    if (((i4 - i5) - L) + i5 < a.getCurrentActionBarHeight() && p20Var.canScrollVertically(1) && (e99Var = (e99) p20Var.L(i30Var.o2 ? 1 : 0)) != null) {
                        View view = e99Var.a;
                        if (view.getTop() > hm.L(7.0f)) {
                            p20Var.y0(0, view.getTop() - hm.L(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    hm.t1(i30Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 14:
                wg1 wg1Var = (wg1) obj;
                if (i == 1) {
                    wg1Var.T = true;
                    wg1Var.W = true;
                    return;
                } else if (i == 0) {
                    wg1Var.T = false;
                    wg1Var.W = false;
                    wg1Var.Q0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                if (i == 1) {
                    hm.t1(((zv1) obj).m1);
                    return;
                }
                return;
            case 18:
                n32 n32Var = (n32) obj;
                fv fvVar = n32Var.n;
                o22 o22Var = n32Var.b;
                if (i == 0) {
                    int L2 = hm.L(13.0f);
                    r7 r7Var = o22Var.X2;
                    if (r7Var != null) {
                        i2 = hm.L(r7Var.getAlpha() * 26.0f);
                    } else {
                        i2 = 0;
                    }
                    int i6 = L2 + i2;
                    int i7 = o22Var.t0;
                    if (((o22Var.Y3[0] - i7) - i6) + i7 < a.getCurrentActionBarHeight() && (e99Var2 = (e99) fvVar.L(0)) != null) {
                        View view2 = e99Var2.a;
                        if (view2.getTop() > hm.L(7.0f)) {
                            fvVar.y0(0, view2.getTop() - hm.L(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                v42 v42Var = (v42) obj;
                o22 o22Var2 = v42Var.b;
                j42 j42Var = v42Var.r;
                if (i == 0) {
                    int L3 = hm.L(13.0f);
                    int i8 = o22Var2.t0;
                    if (((o22Var2.Y3[0] - i8) - L3) + i8 < a.getCurrentActionBarHeight() && (e99Var3 = (e99) j42Var.L(0)) != null && (top = (e99Var3.a.getTop() - hm.m) - hm.L(56.0f)) > 0) {
                        j42Var.y0(0, top, null);
                    }
                }
                if (i == 1 && v42Var.c0 && j42Var.getAdapter() == v42Var.E) {
                    hm.t1(o22Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                v42Var.V = z;
                return;
            case 21:
                w42 w42Var = (w42) obj;
                u99 u99Var = w42Var.r;
                o22 o22Var3 = w42Var.b;
                if (i == 0) {
                    int L4 = hm.L(13.0f);
                    r7 r7Var2 = o22Var3.X2;
                    if (r7Var2 != null) {
                        i3 = hm.L(r7Var2.getAlpha() * 26.0f);
                    } else {
                        i3 = 0;
                    }
                    int i9 = L4 + i3;
                    int i10 = o22Var3.t0;
                    if (((o22Var3.Y3[0] - i10) - i9) + i10 < a.getCurrentActionBarHeight() && (e99Var4 = (e99) u99Var.L(0)) != null) {
                        View view3 = e99Var4.a;
                        if (view3.getTop() > hm.L(7.0f)) {
                            u99Var.y0(0, view3.getTop() - hm.L(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                d82 d82Var = (d82) obj;
                srb srbVar = d82Var.s;
                if (i == 0) {
                    int L5 = hm.L(13.0f);
                    o22 o22Var4 = d82Var.b;
                    int i11 = o22Var4.t0;
                    if (((o22Var4.Y3[0] - i11) - L5) + i11 < a.getCurrentActionBarHeight() && (e99Var5 = (e99) srbVar.L(1)) != null && (top2 = (e99Var5.a.getTop() - hm.m) - hm.L(65.0f)) > 0) {
                        srbVar.y0(0, top2, null);
                    }
                    int i12 = d82Var.X0;
                    if (i12 >= 0) {
                        d82Var.k0(i12);
                        d82Var.X0 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    hm.t1(((we2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 28:
                if (i == 1) {
                    hm.t1(((hh2) obj).getParentActivity().getCurrentFocus());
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
        vi4 vi4Var;
        fi5 fi5Var;
        xa9 U;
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
                ((bg2) obj).run();
                return;
            case 2:
                ((xc) obj).a();
                return;
            case 3:
                ht htVar = (ht) obj;
                if (!htVar.J && !htVar.r && htVar.d.M0() > htVar.F - 2) {
                    htVar.b0();
                    return;
                }
                return;
            case 4:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    hm.t1(oVar.i0.c0);
                    return;
                }
                return;
            case 5:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    sx sxVar = oVar2.L;
                    if (sxVar != null) {
                        sxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    sx sxVar2 = oVar2.L;
                    if (sxVar2 == null || sxVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                i30 i30Var = (i30) obj;
                v66 v66Var = i30Var.s1;
                i30Var.V0();
                i30Var.U0();
                if (!i30Var.p1) {
                    int K0 = v66Var.K0();
                    if (i30Var.o2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(v66Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (rha.K0) {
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
            case 7:
                dn0 dn0Var = (dn0) obj;
                if (!dn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(dn0Var.w)) {
                        dn0Var.e.d();
                    } else {
                        db dbVar = dn0Var.f;
                        if (dbVar != null) {
                            dbVar.d();
                        }
                    }
                }
                if (dn0Var.a.J1) {
                    hm.t1(dn0Var.fragmentView);
                    return;
                }
                return;
            case 8:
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
            case 9:
                zt0 zt0Var = (zt0) obj;
                vs0 vs0Var = zt0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    zt0Var.removeCallbacks(vs0Var);
                    zt0Var.post(vs0Var);
                    return;
                }
                return;
            case 10:
                ((rpa) obj).invalidate();
                return;
            case 11:
                ((g51) obj).m0();
                return;
            case 12:
                z71 z71Var = (z71) obj;
                if (z71Var.b.canScrollVertically(-1) || z71.a0(z71Var).z()) {
                    z = true;
                }
                fn0 fn0Var = z71Var.T;
                if (fn0Var != null) {
                    fn0Var.a(z, true);
                    return;
                }
                return;
            case 13:
                ((m91) obj).u0();
                return;
            case 14:
                wg1 wg1Var = (wg1) obj;
                wg1Var.w.invalidate();
                if (i2 != 0 && wg1Var.T && !wg1Var.R && wg1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = wg1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    wg1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    wg1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    wg1Var.S.playTogether(ObjectAnimator.ofFloat(wg1Var.N, "alpha", 1.0f));
                    wg1Var.S.addListener(new c91(this, (byte) 3));
                    wg1Var.S.start();
                }
                wg1Var.L0(true);
                wg1Var.h1();
                return;
            case 15:
                nh1 nh1Var = (nh1) obj;
                long j = nh1Var.S;
                while (true) {
                    if (i4 < nh1Var.c.getChildCount()) {
                        if (!(nh1Var.c.getChildAt(i4) instanceof xl4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                ku0.g(nh1.A0(nh1Var)).d(j).a();
                ku0.g(nh1.B0(nh1Var)).e(j).a();
                return;
            case 16:
            case 25:
            default:
                return;
            case 17:
                y22 y22Var = (y22) obj;
                y22Var.b.I1(y22Var, i2);
                return;
            case 18:
                n32 n32Var = (n32) obj;
                if (n32Var.n.getChildCount() > 0) {
                    n32Var.b.I1(n32Var, i2);
                    return;
                }
                return;
            case 19:
                c42 c42Var = (c42) obj;
                c42Var.b.I1(c42Var, i2);
                c42Var.S();
                return;
            case 20:
                v42 v42Var = (v42) obj;
                r32 r32Var = v42Var.F;
                v42Var.b.I1(v42Var, i2);
                v42Var.Z();
                aa9 adapter = v42Var.r.getAdapter();
                u42 u42Var = v42Var.E;
                if (adapter == u42Var) {
                    int K02 = r32Var.K0();
                    int M0 = r32Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        u42 u42Var2 = u42Var.Y.E;
                        if (!u42Var2.T && !u42Var2.W && (vi4Var = u42Var.E) != null) {
                            u42Var.Z(u42Var.y, u42Var.F, u42Var.G, vi4Var, u42Var.K, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                w42 w42Var = (w42) obj;
                w42Var.b.I1(w42Var, i2);
                w42Var.w.setTranslationY(Math.max(0, w42Var.getCurrentItemTop()));
                return;
            case 22:
                d82 d82Var = (d82) obj;
                r32 r32Var2 = d82Var.x;
                d82Var.b.I1(d82Var, i2);
                v72 v72Var = d82Var.y;
                if (v72Var != null && v72Var.s) {
                    yhb delegate = v72Var.getDelegate();
                    if (delegate instanceof lk8) {
                        srb srbVar = d82Var.s;
                        View G = srbVar.G((lk8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = srbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (v72Var.getDirection() == 0) {
                                v72Var.setTranslationY((view.getY() - hm.L(166.0f)) + view.getMeasuredHeight());
                            } else {
                                v72Var.setTranslationY(view.getY());
                            }
                            if (b4 < r32Var2.K0() || b4 > r32Var2.M0()) {
                                v72Var.f();
                            }
                        } else {
                            v72Var.f();
                        }
                    } else {
                        v72Var.f();
                    }
                }
                if (i2 != 0 && (fi5Var = d82Var.E) != null) {
                    fi5Var.a();
                    return;
                }
                return;
            case 23:
                i82 i82Var = (i82) obj;
                i82Var.b.I1(i82Var, i2);
                i82Var.Q();
                return;
            case 24:
                z82 z82Var = (z82) obj;
                z82Var.b.I1(z82Var, i2);
                return;
            case 26:
                ((cf2) obj).c(true);
                return;
            case 27:
                uf2 uf2Var = (uf2) obj;
                if (uf2Var.w1.L0() + 10 >= uf2Var.q1.b()) {
                    uf2Var.L0();
                    return;
                }
                return;
            case 28:
                return;
            case 29:
                op2 op2Var = (op2) obj;
                op2Var.w.b(op2Var.d);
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
