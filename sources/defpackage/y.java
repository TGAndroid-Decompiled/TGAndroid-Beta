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
public final class y extends da9 {
    public final byte a;
    public final Object b;

    public y(yf1 yf1Var) {
        this.a = (byte) 13;
        this.b = yf1Var;
        Typeface typeface = gl.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        int i2;
        v89 v89Var2;
        v89 v89Var3;
        int top;
        int i3;
        v89 v89Var4;
        v89 v89Var5;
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
                    int M = gl.M(13.0f);
                    int i4 = i20Var.t2;
                    int i5 = i20Var.t0;
                    if (((i4 - i5) - M) + i5 < a.getCurrentActionBarHeight() && p10Var.canScrollVertically(1) && (v89Var = (v89) p10Var.L(i20Var.o2 ? 1 : 0)) != null) {
                        View view = v89Var.a;
                        if (view.getTop() > gl.M(7.0f)) {
                            p10Var.z0(0, view.getTop() - gl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    gl.u1(i20Var.getCurrentFocus());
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
                    gl.u1(((cv1) obj).m1);
                    return;
                }
                return;
            case 17:
                r22 r22Var = (r22) obj;
                fu fuVar = r22Var.n;
                s12 s12Var = r22Var.b;
                if (i == 0) {
                    int M2 = gl.M(13.0f);
                    r7 r7Var = s12Var.X2;
                    if (r7Var != null) {
                        i2 = gl.M(r7Var.getAlpha() * 26.0f);
                    } else {
                        i2 = 0;
                    }
                    int i6 = M2 + i2;
                    int i7 = s12Var.t0;
                    if (((s12Var.Y3[0] - i7) - i6) + i7 < a.getCurrentActionBarHeight() && (v89Var2 = (v89) fuVar.L(0)) != null) {
                        View view2 = v89Var2.a;
                        if (view2.getTop() > gl.M(7.0f)) {
                            fuVar.z0(0, view2.getTop() - gl.M(7.0f), null);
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
                    int M3 = gl.M(13.0f);
                    int i8 = s12Var2.t0;
                    if (((s12Var2.Y3[0] - i8) - M3) + i8 < a.getCurrentActionBarHeight() && (v89Var3 = (v89) n32Var.L(0)) != null && (top = (v89Var3.a.getTop() - gl.m) - gl.M(56.0f)) > 0) {
                        n32Var.z0(0, top, null);
                    }
                }
                if (i == 1 && z32Var.c0 && n32Var.getAdapter() == z32Var.E) {
                    gl.u1(s12Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                z32Var.V = z;
                return;
            case 20:
                a42 a42Var = (a42) obj;
                l99 l99Var = a42Var.r;
                s12 s12Var3 = a42Var.b;
                if (i == 0) {
                    int M4 = gl.M(13.0f);
                    r7 r7Var2 = s12Var3.X2;
                    if (r7Var2 != null) {
                        i3 = gl.M(r7Var2.getAlpha() * 26.0f);
                    } else {
                        i3 = 0;
                    }
                    int i9 = M4 + i3;
                    int i10 = s12Var3.t0;
                    if (((s12Var3.Y3[0] - i10) - i9) + i10 < a.getCurrentActionBarHeight() && (v89Var4 = (v89) l99Var.L(0)) != null) {
                        View view3 = v89Var4.a;
                        if (view3.getTop() > gl.M(7.0f)) {
                            l99Var.z0(0, view3.getTop() - gl.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                g72 g72Var = (g72) obj;
                frb frbVar = g72Var.s;
                if (i == 0) {
                    int M5 = gl.M(13.0f);
                    s12 s12Var4 = g72Var.b;
                    int i11 = s12Var4.t0;
                    if (((s12Var4.Y3[0] - i11) - M5) + i11 < a.getCurrentActionBarHeight() && (v89Var5 = (v89) frbVar.L(1)) != null && (top2 = (v89Var5.a.getTop() - gl.m) - gl.M(65.0f)) > 0) {
                        frbVar.z0(0, top2, null);
                    }
                    int i12 = g72Var.X0;
                    if (i12 >= 0) {
                        g72Var.j0(i12);
                        g72Var.X0 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 24:
                if (i == 1) {
                    gl.u1(((yd2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 27:
                if (i == 1) {
                    gl.u1(((kg2) obj).getParentActivity().getCurrentFocus());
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
        mi4 mi4Var;
        kh5 kh5Var;
        na9 U;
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
                ((ef2) obj).run();
                return;
            case 2:
                hs hsVar = (hs) obj;
                if (!hsVar.J && !hsVar.r && hsVar.d.M0() > hsVar.F - 2) {
                    hsVar.Z();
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
                a66 a66Var = i20Var.s1;
                i20Var.V0();
                i20Var.U0();
                if (!i20Var.p1) {
                    int K0 = a66Var.K0();
                    if (i20Var.o2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(a66Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (kha.K0) {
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
                        cb cbVar = dm0Var.f;
                        if (cbVar != null) {
                            cbVar.d();
                        }
                    }
                }
                if (dm0Var.a.J1) {
                    gl.u1(dm0Var.fragmentView);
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
                ((jpa) obj).invalidate();
                return;
            case 10:
                ((h41) obj).k0();
                return;
            case 11:
                a71 a71Var = (a71) obj;
                if (a71Var.b.canScrollVertically(-1) || a71.Y(a71Var).z()) {
                    z = true;
                }
                fm0 fm0Var = a71Var.T;
                if (fm0Var != null) {
                    fm0Var.a(z, true);
                    return;
                }
                return;
            case 12:
                ((l81) obj).s0();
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
                        if (!(pg1Var.c.getChildAt(i4) instanceof pl4)) {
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
                z32Var.Y();
                r99 adapter = z32Var.r.getAdapter();
                y32 y32Var = z32Var.E;
                if (adapter == y32Var) {
                    int K02 = v22Var.K0();
                    int M0 = v22Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        y32 y32Var2 = y32Var.Y.E;
                        if (!y32Var2.T && !y32Var2.W && (mi4Var = y32Var.E) != null) {
                            y32Var.Z(y32Var.y, y32Var.F, y32Var.G, mi4Var, y32Var.K, false);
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
                g72 g72Var = (g72) obj;
                v22 v22Var2 = g72Var.x;
                g72Var.b.I1(g72Var, i2);
                y62 y62Var = g72Var.y;
                if (y62Var != null && y62Var.s) {
                    ohb delegate = y62Var.getDelegate();
                    if (delegate instanceof bk8) {
                        frb frbVar = g72Var.s;
                        View G = frbVar.G((bk8) delegate);
                        if (G == null) {
                            U = null;
                        } else {
                            U = frbVar.U(G);
                        }
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (y62Var.getDirection() == 0) {
                                y62Var.setTranslationY((view.getY() - gl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                y62Var.setTranslationY(view.getY());
                            }
                            if (b4 < v22Var2.K0() || b4 > v22Var2.M0()) {
                                y62Var.f();
                            }
                        } else {
                            y62Var.f();
                        }
                    } else {
                        y62Var.f();
                    }
                }
                if (i2 != 0 && (kh5Var = g72Var.E) != null) {
                    kh5Var.a();
                    return;
                }
                return;
            case 22:
                l72 l72Var = (l72) obj;
                l72Var.b.I1(l72Var, i2);
                l72Var.Q();
                return;
            case 23:
                c82 c82Var = (c82) obj;
                c82Var.b.I1(c82Var, i2);
                return;
            case 25:
                ((fe2) obj).c(true);
                return;
            case 26:
                xe2 xe2Var = (xe2) obj;
                if (xe2Var.w1.L0() + 10 >= xe2Var.q1.b()) {
                    xe2Var.L0();
                    return;
                }
                return;
            case 27:
                return;
            case 28:
                ro2 ro2Var = (ro2) obj;
                ro2Var.w.b(ro2Var.d);
                return;
            case 29:
                gp2 gp2Var = (gp2) obj;
                if (gp2Var.A1.J1) {
                    gl.u1(gp2Var.y1.r);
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
