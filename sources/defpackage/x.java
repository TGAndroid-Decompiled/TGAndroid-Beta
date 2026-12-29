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
public final class x extends sh9 {
    public final byte a;
    public final Object b;

    public x(kh1 kh1Var) {
        this.a = (byte) 14;
        this.b = kh1Var;
        Typeface typeface = nm.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        mg9 mg9Var;
        mg9 mg9Var2;
        mg9 mg9Var3;
        int top;
        mg9 mg9Var4;
        mg9 mg9Var5;
        int top2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    nm.x1(((xc) obj).a);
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
                j40 j40Var = (j40) obj;
                r30 r30Var = j40Var.q1;
                if (i == 0) {
                    int M = nm.M(13.0f);
                    int i2 = j40Var.s2;
                    int i3 = j40Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && r30Var.canScrollVertically(1) && (mg9Var = (mg9) r30Var.N(j40Var.n2 ? 1 : 0)) != null) {
                        View view = mg9Var.a;
                        if (view.getTop() > nm.M(7.0f)) {
                            r30Var.C0(0, view.getTop() - nm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    nm.x1(j40Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 14:
                kh1 kh1Var = (kh1) obj;
                if (i == 1) {
                    kh1Var.W = true;
                    kh1Var.Z = true;
                    return;
                } else if (i == 0) {
                    kh1Var.W = false;
                    kh1Var.Z = false;
                    kh1Var.Y0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                if (i == 1) {
                    nm.x1(((yv1) obj).q1);
                    return;
                }
                return;
            case 19:
                u32 u32Var = (u32) obj;
                ov ovVar = u32Var.M;
                w22 w22Var = u32Var.d;
                if (i == 0) {
                    int q0 = w22Var.q0();
                    int i4 = w22Var.s;
                    if (((w22Var.i3.b[0] - i4) - q0) + i4 < w22Var.N0() && (mg9Var2 = (mg9) ovVar.N(0)) != null) {
                        View view2 = mg9Var2.a;
                        if (view2.getTop() > nm.M(7.0f)) {
                            ovVar.C0(0, view2.getTop() - nm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                c52 c52Var = (c52) obj;
                q42 q42Var = c52Var.N;
                w22 w22Var2 = c52Var.d;
                if (i == 0) {
                    int q02 = w22Var2.q0();
                    int i5 = w22Var2.s;
                    if (((w22Var2.i3.b[0] - i5) - q02) + i5 < w22Var2.N0() && (mg9Var3 = (mg9) q42Var.N(0)) != null && (top = (mg9Var3.a.getTop() - w22Var2.W.c) - w22Var2.N0()) > 0) {
                        q42Var.C0(0, top, null);
                    }
                }
                if (i == 1 && c52Var.q0 && q42Var.getAdapter() == c52Var.S) {
                    w22Var2.j(w22Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                c52Var.m0 = z;
                return;
            case 22:
                d52 d52Var = (d52) obj;
                ch9 ch9Var = d52Var.N;
                w22 w22Var3 = d52Var.d;
                if (i == 0) {
                    int q03 = w22Var3.q0();
                    int i6 = w22Var3.s;
                    if (((w22Var3.i3.b[0] - i6) - q03) + i6 < w22Var3.N0() && (mg9Var4 = (mg9) ch9Var.N(0)) != null) {
                        View view3 = mg9Var4.a;
                        if (view3.getTop() > nm.M(7.0f)) {
                            ch9Var.C0(0, view3.getTop() - nm.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                p82 p82Var = (p82) obj;
                ome omeVar = p82Var.O;
                w22 w22Var4 = p82Var.d;
                if (i == 0) {
                    int q04 = w22Var4.q0();
                    int i7 = w22Var4.s;
                    if (((w22Var4.i3.b[0] - i7) - q04) + i7 < w22Var4.N0() && (mg9Var5 = (mg9) omeVar.N(1)) != null && (top2 = (mg9Var5.a.getTop() - w22Var4.W.c) - nm.M(65.0f)) > 0) {
                        omeVar.C0(0, top2, null);
                    }
                    int i8 = p82Var.l1;
                    if (i8 >= 0) {
                        p82Var.z0(i8);
                        p82Var.l1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    nm.x1(((mf2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 29:
                if (i == 1) {
                    nm.x1(((vh2) obj).getParentActivity().getCurrentFocus());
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
        lm4 lm4Var;
        bn5 bn5Var;
        ci9 W;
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
                ((pg2) obj).run();
                return;
            case 2:
                ((xc) obj).a();
                return;
            case 3:
                st stVar = (st) obj;
                if (!stVar.M && !stVar.r && stVar.d.M0() > stVar.I - 2) {
                    stVar.j0();
                    return;
                }
                return;
            case 4:
                l lVar = (l) obj;
                if (lVar.m0.x.M1) {
                    nm.x1(lVar.l0.f0);
                    return;
                }
                return;
            case 5:
                l lVar2 = ((k) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    lVar2.T0.F();
                    ay ayVar = lVar2.O;
                    if (ayVar != null) {
                        ayVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = lVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    lVar2.d0();
                    ay ayVar2 = lVar2.O;
                    if (ayVar2 == null || ayVar2.J) {
                        lVar2.V(lVar2.N0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                j40 j40Var = (j40) obj;
                xb6 xb6Var = j40Var.r1;
                j40Var.Q0();
                j40Var.P0();
                if (!j40Var.o1) {
                    int K0 = xb6Var.K0();
                    if (j40Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(xb6Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (apa.K0) {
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
                do0 do0Var = (do0) obj;
                if (!do0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(do0Var.w)) {
                        do0Var.e.d();
                    } else {
                        eb ebVar = do0Var.f;
                        if (ebVar != null) {
                            ebVar.d();
                        }
                    }
                }
                if (do0Var.a.M1) {
                    nm.x1(do0Var.fragmentView);
                    return;
                }
                return;
            case 8:
                ty1 ty1Var = (ty1) obj;
                View m = ty1Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                ty1Var.h = f2;
                ty1Var.b();
                return;
            case 9:
                qu0 qu0Var = (qu0) obj;
                nt0 nt0Var = qu0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    qu0Var.removeCallbacks(nt0Var);
                    qu0Var.post(nt0Var);
                    return;
                }
                return;
            case 10:
                ((uwa) obj).invalidate();
                return;
            case 11:
                ((y51) obj).u0();
                return;
            case 12:
                t81 t81Var = (t81) obj;
                if (t81Var.b.canScrollVertically(-1) || t81.i0(t81Var).N()) {
                    z = true;
                }
                fo0 fo0Var = t81Var.W;
                if (fo0Var != null) {
                    fo0Var.a(z, true);
                    return;
                }
                return;
            case 13:
                ((ea1) obj).C0();
                return;
            case 14:
                kh1 kh1Var = (kh1) obj;
                kh1Var.w.invalidate();
                if (i2 != 0 && kh1Var.W && !kh1Var.U && kh1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = kh1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    kh1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    kh1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    kh1Var.V.playTogether(ObjectAnimator.ofFloat(kh1Var.Q, "alpha", 1.0f));
                    kh1Var.V.addListener(new sz0(this, (byte) 4));
                    kh1Var.V.start();
                }
                kh1Var.T0(true);
                kh1Var.p1();
                return;
            case 15:
                bi1 bi1Var = (bi1) obj;
                long j = bi1Var.V;
                while (true) {
                    if (i4 < bi1Var.c.getChildCount()) {
                        if (!(bi1Var.c.getChildAt(i4) instanceof lp4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                bv0.g(bi1.I0(bi1Var)).d(j).a();
                bv0.g(bi1.J0(bi1Var)).e(j).a();
                return;
            case 16:
            case 26:
            case 29:
            default:
                return;
            case 17:
                w22 w22Var = (w22) obj;
                k22 k22Var = w22Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && w22Var.V0 && w22Var.y0(recyclerView) && w22Var.H3 == null) {
                    int currentItemTop = k22Var.getCurrentItemTop();
                    int o0 = w22Var.o0(k22Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                g32 g32Var = (g32) obj;
                g32Var.d.q1(g32Var, i2);
                return;
            case 19:
                u32 u32Var = (u32) obj;
                if (u32Var.M.getChildCount() > 0) {
                    u32Var.d.q1(u32Var, i2);
                    return;
                }
                return;
            case 20:
                j42 j42Var = (j42) obj;
                j42Var.d.q1(j42Var, i2);
                j42Var.h0();
                return;
            case 21:
                c52 c52Var = (c52) obj;
                y32 y32Var = c52Var.T;
                c52Var.d.q1(c52Var, i2);
                c52Var.n0();
                gh9 adapter = c52Var.N.getAdapter();
                b52 b52Var = c52Var.S;
                if (adapter == b52Var) {
                    int K02 = y32Var.K0();
                    int M0 = y32Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        b52 b52Var2 = b52Var.b0.S;
                        if (!b52Var2.W && !b52Var2.Z && (lm4Var = b52Var.H) != null) {
                            b52Var.Z(b52Var.y, b52Var.I, b52Var.J, lm4Var, b52Var.N, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                d52 d52Var = (d52) obj;
                d52Var.d.q1(d52Var, i2);
                d52Var.P.setTranslationY(Math.max(0, d52Var.getCurrentItemTop()));
                return;
            case 23:
                p82 p82Var = (p82) obj;
                y32 y32Var2 = p82Var.Q;
                p82Var.d.q1(p82Var, i2);
                g82 g82Var = p82Var.R;
                if (g82Var != null && g82Var.s) {
                    kpb delegate = g82Var.getDelegate();
                    if (delegate instanceof ds8) {
                        ome omeVar = p82Var.O;
                        View I = omeVar.I((ds8) delegate);
                        if (I == null) {
                            W = null;
                        } else {
                            W = omeVar.W(I);
                        }
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (g82Var.getDirection() == 0) {
                                g82Var.setTranslationY((view.getY() - nm.M(166.0f)) + view.getMeasuredHeight());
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
                if (i2 != 0 && (bn5Var = p82Var.S) != null) {
                    bn5Var.a();
                    return;
                }
                return;
            case 24:
                u82 u82Var = (u82) obj;
                u82Var.d.q1(u82Var, i2);
                u82Var.f0();
                return;
            case 25:
                j92 j92Var = (j92) obj;
                j92Var.d.q1(j92Var, i2);
                return;
            case 27:
                ((sf2) obj).c(true);
                return;
            case 28:
                ig2 ig2Var = (ig2) obj;
                if (ig2Var.v1.L0() + 10 >= ig2Var.p1.b()) {
                    ig2Var.G0();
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
