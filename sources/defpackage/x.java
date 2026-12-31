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
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class x extends hc9 {
    public final byte a;
    public final Object b;

    public x(vg1 vg1Var) {
        this.a = (byte) 14;
        this.b = vg1Var;
        Typeface typeface = pm.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        bb9 bb9Var;
        bb9 bb9Var2;
        bb9 bb9Var3;
        int top;
        bb9 bb9Var4;
        bb9 bb9Var5;
        int top2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    pm.x1(((zc) obj).a);
                    return;
                }
                return;
            case 5:
                if (i == 0) {
                    ((k) obj).P.T0.U();
                    return;
                }
                return;
            case 6:
                e40 e40Var = (e40) obj;
                m30 m30Var = e40Var.q1;
                if (i == 0) {
                    int M = pm.M(13.0f);
                    int i2 = e40Var.s2;
                    int i3 = e40Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && m30Var.canScrollVertically(1) && (bb9Var = (bb9) m30Var.N(e40Var.n2 ? 1 : 0)) != null) {
                        View view = bb9Var.a;
                        if (view.getTop() > pm.M(7.0f)) {
                            m30Var.C0(0, view.getTop() - pm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    pm.x1(e40Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 14:
                vg1 vg1Var = (vg1) obj;
                if (i == 1) {
                    vg1Var.W = true;
                    vg1Var.Z = true;
                    return;
                } else if (i == 0) {
                    vg1Var.W = false;
                    vg1Var.Z = false;
                    vg1Var.Y0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                if (i == 1) {
                    pm.x1(((wu1) obj).q1);
                    return;
                }
                return;
            case 19:
                q22 q22Var = (q22) obj;
                pv pvVar = q22Var.M;
                s12 s12Var = q22Var.d;
                if (i == 0) {
                    int p0 = s12Var.p0();
                    int i4 = s12Var.s;
                    if (((s12Var.i3.b[0] - i4) - p0) + i4 < s12Var.N0() && (bb9Var2 = (bb9) pvVar.N(0)) != null) {
                        View view2 = bb9Var2.a;
                        if (view2.getTop() > pm.M(7.0f)) {
                            pvVar.C0(0, view2.getTop() - pm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                y32 y32Var = (y32) obj;
                m32 m32Var = y32Var.N;
                s12 s12Var2 = y32Var.d;
                if (i == 0) {
                    int p02 = s12Var2.p0();
                    int i5 = s12Var2.s;
                    if (((s12Var2.i3.b[0] - i5) - p02) + i5 < s12Var2.N0() && (bb9Var3 = (bb9) m32Var.N(0)) != null && (top = (bb9Var3.a.getTop() - s12Var2.W.c) - s12Var2.N0()) > 0) {
                        m32Var.C0(0, top, null);
                    }
                }
                if (i == 1 && y32Var.q0 && m32Var.getAdapter() == y32Var.S) {
                    s12Var2.j(s12Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                y32Var.m0 = z;
                return;
            case 22:
                z32 z32Var = (z32) obj;
                rb9 rb9Var = z32Var.N;
                s12 s12Var3 = z32Var.d;
                if (i == 0) {
                    int p03 = s12Var3.p0();
                    int i6 = s12Var3.s;
                    if (((s12Var3.i3.b[0] - i6) - p03) + i6 < s12Var3.N0() && (bb9Var4 = (bb9) rb9Var.N(0)) != null) {
                        View view3 = bb9Var4.a;
                        if (view3.getTop() > pm.M(7.0f)) {
                            rb9Var.C0(0, view3.getTop() - pm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                i72 i72Var = (i72) obj;
                pve pveVar = i72Var.O;
                s12 s12Var4 = i72Var.d;
                if (i == 0) {
                    int p04 = s12Var4.p0();
                    int i7 = s12Var4.s;
                    if (((s12Var4.i3.b[0] - i7) - p04) + i7 < s12Var4.N0() && (bb9Var5 = (bb9) pveVar.N(1)) != null && (top2 = (bb9Var5.a.getTop() - s12Var4.W.c) - pm.M(65.0f)) > 0) {
                        pveVar.C0(0, top2, null);
                    }
                    int i8 = i72Var.l1;
                    if (i8 >= 0) {
                        i72Var.y0(i8);
                        i72Var.l1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    pm.x1(((ce2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 29:
                if (i == 1) {
                    pm.x1(((ig2) obj).getParentActivity().getCurrentFocus());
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
        yj4 yj4Var;
        xj5 xj5Var;
        rc9 W;
        byte b = this.a;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a1) obj).f1(true);
                return;
            case 1:
                ((cf2) obj).run();
                return;
            case 2:
                ((zc) obj).a();
                return;
            case 3:
                tt ttVar = (tt) obj;
                if (!ttVar.M && !ttVar.r && ttVar.d.M0() > ttVar.I - 2) {
                    ttVar.i0();
                    return;
                }
                return;
            case 4:
                l lVar = (l) obj;
                if (lVar.m0.x.M1) {
                    pm.x1(lVar.l0.f0);
                    return;
                }
                return;
            case 5:
                l lVar2 = ((k) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    lVar2.T0.F();
                    wx wxVar = lVar2.O;
                    if (wxVar != null) {
                        wxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = lVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    lVar2.d0();
                    wx wxVar2 = lVar2.O;
                    if (wxVar2 == null || wxVar2.J) {
                        lVar2.V(lVar2.N0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                e40 e40Var = (e40) obj;
                l86 l86Var = e40Var.r1;
                e40Var.Q0();
                e40Var.P0();
                if (!e40Var.o1) {
                    int K0 = l86Var.K0();
                    if (e40Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(l86Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (oia.K0) {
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
            case 7:
                xn0 xn0Var = (xn0) obj;
                if (!xn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(xn0Var.w)) {
                        xn0Var.e.d();
                    } else {
                        gb gbVar = xn0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (xn0Var.a.M1) {
                    pm.x1(xn0Var.fragmentView);
                    return;
                }
                return;
            case 8:
                sx1 sx1Var = (sx1) obj;
                View m = sx1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                sx1Var.h = f2;
                sx1Var.b();
                return;
            case 9:
                fu0 fu0Var = (fu0) obj;
                ct0 ct0Var = fu0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    fu0Var.removeCallbacks(ct0Var);
                    fu0Var.post(ct0Var);
                    return;
                }
                return;
            case 10:
                ((cqa) obj).invalidate();
                return;
            case 11:
                ((m51) obj).t0();
                return;
            case 12:
                h81 h81Var = (h81) obj;
                if (h81Var.b.canScrollVertically(-1) || h81.f0(h81Var).M()) {
                    z = true;
                }
                zn0 zn0Var = h81Var.W;
                if (zn0Var != null) {
                    zn0Var.a(z, true);
                    return;
                }
                return;
            case 13:
                ((q91) obj).B0();
                return;
            case 14:
                vg1 vg1Var = (vg1) obj;
                vg1Var.w.invalidate();
                if (i2 != 0 && vg1Var.W && !vg1Var.U && vg1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = vg1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    vg1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    vg1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    vg1Var.V.playTogether(ObjectAnimator.ofFloat(vg1Var.Q, "alpha", 1.0f));
                    vg1Var.V.addListener(new hz0(this, (byte) 4));
                    vg1Var.V.start();
                }
                vg1Var.T0(true);
                vg1Var.p1();
                return;
            case 15:
                mh1 mh1Var = (mh1) obj;
                long j = mh1Var.V;
                while (true) {
                    if (i4 < mh1Var.c.getChildCount()) {
                        if (!(mh1Var.c.getChildAt(i4) instanceof zm4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                qu0.g(mh1.I0(mh1Var)).d(j).a();
                qu0.g(mh1.J0(mh1Var)).e(j).a();
                return;
            case 16:
            case 26:
            case 29:
            default:
                return;
            case 17:
                s12 s12Var = (s12) obj;
                g12 g12Var = s12Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && s12Var.V0 && s12Var.x0(recyclerView) && s12Var.H3 == null) {
                    int currentItemTop = g12Var.getCurrentItemTop();
                    int n0 = s12Var.n0(g12Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - n0);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                c22 c22Var = (c22) obj;
                c22Var.d.q1(c22Var, i2);
                return;
            case 19:
                q22 q22Var = (q22) obj;
                if (q22Var.M.getChildCount() > 0) {
                    q22Var.d.q1(q22Var, i2);
                    return;
                }
                return;
            case 20:
                f32 f32Var = (f32) obj;
                f32Var.d.q1(f32Var, i2);
                f32Var.g0();
                return;
            case 21:
                y32 y32Var = (y32) obj;
                u22 u22Var = y32Var.T;
                y32Var.d.q1(y32Var, i2);
                y32Var.m0();
                vb9 adapter = y32Var.N.getAdapter();
                x32 x32Var = y32Var.S;
                if (adapter == x32Var) {
                    int K02 = u22Var.K0();
                    int M0 = u22Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        x32 x32Var2 = x32Var.b0.S;
                        if (!x32Var2.W && !x32Var2.Z && (yj4Var = x32Var.H) != null) {
                            x32Var.Z(x32Var.y, x32Var.I, x32Var.J, yj4Var, x32Var.N, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                z32 z32Var = (z32) obj;
                z32Var.d.q1(z32Var, i2);
                z32Var.P.setTranslationY(Math.max(0, z32Var.getCurrentItemTop()));
                return;
            case 23:
                i72 i72Var = (i72) obj;
                u22 u22Var2 = i72Var.Q;
                i72Var.d.q1(i72Var, i2);
                a72 a72Var = i72Var.R;
                if (a72Var != null && a72Var.s) {
                    zhb delegate = a72Var.getDelegate();
                    if (delegate instanceof in8) {
                        pve pveVar = i72Var.O;
                        View I = pveVar.I((in8) delegate);
                        if (I == null) {
                            W = null;
                        } else {
                            W = pveVar.W(I);
                        }
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (a72Var.getDirection() == 0) {
                                a72Var.setTranslationY((view.getY() - pm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                a72Var.setTranslationY(view.getY());
                            }
                            if (b4 < u22Var2.K0() || b4 > u22Var2.M0()) {
                                a72Var.f();
                            }
                        } else {
                            a72Var.f();
                        }
                    } else {
                        a72Var.f();
                    }
                }
                if (i2 != 0 && (xj5Var = i72Var.S) != null) {
                    xj5Var.a();
                    return;
                }
                return;
            case 24:
                n72 n72Var = (n72) obj;
                n72Var.d.q1(n72Var, i2);
                n72Var.e0();
                return;
            case 25:
                c82 c82Var = (c82) obj;
                c82Var.d.q1(c82Var, i2);
                return;
            case 27:
                ((ie2) obj).c(true);
                return;
            case 28:
                we2 we2Var = (we2) obj;
                if (we2Var.v1.L0() + 10 >= we2Var.p1.b()) {
                    we2Var.F0();
                    return;
                }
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
