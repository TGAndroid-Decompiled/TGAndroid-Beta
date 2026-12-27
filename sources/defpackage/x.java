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
public final class x extends fp9 {
    public final byte a;
    public final Object b;

    public x(ui1 ui1Var) {
        this.a = (byte) 14;
        this.b = ui1Var;
        Typeface typeface = an.a;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yn9 yn9Var;
        yn9 yn9Var2;
        yn9 yn9Var3;
        int top;
        yn9 yn9Var4;
        yn9 yn9Var5;
        int top2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    an.x1(((bd) obj).a);
                    return;
                }
                return;
            case 5:
                if (i == 0) {
                    ((m) obj).P.T0.U();
                    return;
                }
                return;
            case 6:
                y40 y40Var = (y40) obj;
                g40 g40Var = y40Var.q1;
                if (i == 0) {
                    int M = an.M(13.0f);
                    int i2 = y40Var.s2;
                    int i3 = y40Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && g40Var.canScrollVertically(1) && (yn9Var = (yn9) g40Var.N(y40Var.n2 ? 1 : 0)) != null) {
                        View view = yn9Var.a;
                        if (view.getTop() > an.M(7.0f)) {
                            g40Var.C0(0, view.getTop() - an.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    an.x1(y40Var.getCurrentFocus());
                    return;
                } else {
                    return;
                }
            case 14:
                ui1 ui1Var = (ui1) obj;
                if (i == 1) {
                    ui1Var.W = true;
                    ui1Var.Z = true;
                    return;
                } else if (i == 0) {
                    ui1Var.W = false;
                    ui1Var.Z = false;
                    ui1Var.Y0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                if (i == 1) {
                    an.x1(((rx1) obj).q1);
                    return;
                }
                return;
            case 19:
                r52 r52Var = (r52) obj;
                cw cwVar = r52Var.M;
                t42 t42Var = r52Var.d;
                if (i == 0) {
                    int q0 = t42Var.q0();
                    int i4 = t42Var.s;
                    if (((t42Var.i3.b[0] - i4) - q0) + i4 < t42Var.N0() && (yn9Var2 = (yn9) cwVar.N(0)) != null) {
                        View view2 = yn9Var2.a;
                        if (view2.getTop() > an.M(7.0f)) {
                            cwVar.C0(0, view2.getTop() - an.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                z62 z62Var = (z62) obj;
                n62 n62Var = z62Var.N;
                t42 t42Var2 = z62Var.d;
                if (i == 0) {
                    int q02 = t42Var2.q0();
                    int i5 = t42Var2.s;
                    if (((t42Var2.i3.b[0] - i5) - q02) + i5 < t42Var2.N0() && (yn9Var3 = (yn9) n62Var.N(0)) != null && (top = (yn9Var3.a.getTop() - t42Var2.W.c) - t42Var2.N0()) > 0) {
                        n62Var.C0(0, top, null);
                    }
                }
                if (i == 1 && z62Var.q0 && n62Var.getAdapter() == z62Var.S) {
                    t42Var2.j(t42Var2.getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                z62Var.m0 = z;
                return;
            case 22:
                a72 a72Var = (a72) obj;
                oo9 oo9Var = a72Var.N;
                t42 t42Var3 = a72Var.d;
                if (i == 0) {
                    int q03 = t42Var3.q0();
                    int i6 = t42Var3.s;
                    if (((t42Var3.i3.b[0] - i6) - q03) + i6 < t42Var3.N0() && (yn9Var4 = (yn9) oo9Var.N(0)) != null) {
                        View view3 = yn9Var4.a;
                        if (view3.getTop() > an.M(7.0f)) {
                            oo9Var.C0(0, view3.getTop() - an.M(7.0f), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                oa2 oa2Var = (oa2) obj;
                esd esdVar = oa2Var.O;
                t42 t42Var4 = oa2Var.d;
                if (i == 0) {
                    int q04 = t42Var4.q0();
                    int i7 = t42Var4.s;
                    if (((t42Var4.i3.b[0] - i7) - q04) + i7 < t42Var4.N0() && (yn9Var5 = (yn9) esdVar.N(1)) != null && (top2 = (yn9Var5.a.getTop() - t42Var4.W.c) - an.M(65.0f)) > 0) {
                        esdVar.C0(0, top2, null);
                    }
                    int i8 = oa2Var.l1;
                    if (i8 >= 0) {
                        oa2Var.z0(i8);
                        oa2Var.l1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (i == 1) {
                    an.x1(((uh2) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 29:
                if (i == 1) {
                    an.x1(((hk2) obj).getParentActivity().getCurrentFocus());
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
        eq4 eq4Var;
        os5 os5Var;
        pp9 W;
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
                ((aj2) obj).run();
                return;
            case 2:
                ((bd) obj).a();
                return;
            case 3:
                gu guVar = (gu) obj;
                if (!guVar.M && !guVar.r && guVar.d.M0() > guVar.I - 2) {
                    guVar.j0();
                    return;
                }
                return;
            case 4:
                o oVar = (o) obj;
                if (oVar.m0.x.M1) {
                    an.x1(oVar.l0.f0);
                    return;
                }
                return;
            case 5:
                o oVar2 = ((m) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.T0.F();
                    qy qyVar = oVar2.O;
                    if (qyVar != null) {
                        qyVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    qy qyVar2 = oVar2.O;
                    if (qyVar2 == null || qyVar2.J) {
                        oVar2.V(oVar2.N0 - i2);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                y40 y40Var = (y40) obj;
                xh6 xh6Var = y40Var.r1;
                y40Var.Q0();
                y40Var.P0();
                if (!y40Var.o1) {
                    int K0 = xh6Var.K0();
                    if (y40Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    if (K0 != -1) {
                        i3 = Math.abs(xh6Var.M0() - K0) + 1;
                    }
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (pxa.K0) {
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
                zo0 zo0Var = (zo0) obj;
                if (!zo0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(zo0Var.w)) {
                        zo0Var.e.d();
                    } else {
                        gb gbVar = zo0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (zo0Var.a.M1) {
                    an.x1(zo0Var.fragmentView);
                    return;
                }
                return;
            case 8:
                n02 n02Var = (n02) obj;
                View m = n02Var.c.getLayoutManager().m(0);
                float f2 = 0.0f;
                if (m != null) {
                    f = m.getY();
                } else {
                    f = 0.0f;
                }
                if (f >= 0.0f) {
                    f2 = f;
                }
                n02Var.h = f2;
                n02Var.b();
                return;
            case 9:
                qv0 qv0Var = (qv0) obj;
                lu0 lu0Var = qv0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    qv0Var.removeCallbacks(lu0Var);
                    qv0Var.post(lu0Var);
                    return;
                }
                return;
            case 10:
                ((b6b) obj).invalidate();
                return;
            case 11:
                ((a71) obj).u0();
                return;
            case 12:
                x91 x91Var = (x91) obj;
                if (x91Var.b.canScrollVertically(-1) || x91.i0(x91Var).M()) {
                    z = true;
                }
                bp0 bp0Var = x91Var.W;
                if (bp0Var != null) {
                    bp0Var.a(z, true);
                    return;
                }
                return;
            case 13:
                ((ib1) obj).C0();
                return;
            case 14:
                ui1 ui1Var = (ui1) obj;
                ui1Var.w.invalidate();
                if (i2 != 0 && ui1Var.W && !ui1Var.U && ui1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = ui1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    ui1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    ui1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    ui1Var.V.playTogether(ObjectAnimator.ofFloat(ui1Var.Q, "alpha", 1.0f));
                    ui1Var.V.addListener(new k01(this, (byte) 5));
                    ui1Var.V.start();
                }
                ui1Var.T0(true);
                ui1Var.p1();
                return;
            case 15:
                lj1 lj1Var = (lj1) obj;
                long j = lj1Var.V;
                while (true) {
                    if (i4 < lj1Var.c.getChildCount()) {
                        if (!(lj1Var.c.getChildAt(i4) instanceof it4)) {
                            i4++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                        return;
                    }
                }
                bw0.g(lj1.I0(lj1Var)).d(j).a();
                bw0.g(lj1.J0(lj1Var)).e(j).a();
                return;
            case 16:
            case 26:
            case 29:
            default:
                return;
            case 17:
                t42 t42Var = (t42) obj;
                h42 h42Var = t42Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && t42Var.V0 && t42Var.y0(recyclerView) && t42Var.H3 == null) {
                    int currentItemTop = h42Var.getCurrentItemTop();
                    int o0 = t42Var.o0(h42Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                d52 d52Var = (d52) obj;
                d52Var.d.q1(d52Var, i2);
                return;
            case 19:
                r52 r52Var = (r52) obj;
                if (r52Var.M.getChildCount() > 0) {
                    r52Var.d.q1(r52Var, i2);
                    return;
                }
                return;
            case 20:
                g62 g62Var = (g62) obj;
                g62Var.d.q1(g62Var, i2);
                g62Var.h0();
                return;
            case 21:
                z62 z62Var = (z62) obj;
                v52 v52Var = z62Var.T;
                z62Var.d.q1(z62Var, i2);
                z62Var.n0();
                to9 adapter = z62Var.N.getAdapter();
                y62 y62Var = z62Var.S;
                if (adapter == y62Var) {
                    int K02 = v52Var.K0();
                    int M0 = v52Var.M0();
                    int abs = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs > 0 && M0 >= b3 - 10) {
                        y62 y62Var2 = y62Var.b0.S;
                        if (!y62Var2.W && !y62Var2.Z && (eq4Var = y62Var.H) != null) {
                            y62Var.Z(y62Var.y, y62Var.I, y62Var.J, eq4Var, y62Var.N, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                a72 a72Var = (a72) obj;
                a72Var.d.q1(a72Var, i2);
                a72Var.P.setTranslationY(Math.max(0, a72Var.getCurrentItemTop()));
                return;
            case 23:
                oa2 oa2Var = (oa2) obj;
                v52 v52Var2 = oa2Var.Q;
                oa2Var.d.q1(oa2Var, i2);
                fa2 fa2Var = oa2Var.R;
                if (fa2Var != null && fa2Var.s) {
                    azb delegate = fa2Var.getDelegate();
                    if (delegate instanceof vy8) {
                        esd esdVar = oa2Var.O;
                        View I = esdVar.I((vy8) delegate);
                        if (I == null) {
                            W = null;
                        } else {
                            W = esdVar.W(I);
                        }
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (fa2Var.getDirection() == 0) {
                                fa2Var.setTranslationY((view.getY() - an.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                fa2Var.setTranslationY(view.getY());
                            }
                            if (b4 < v52Var2.K0() || b4 > v52Var2.M0()) {
                                fa2Var.f();
                            }
                        } else {
                            fa2Var.f();
                        }
                    } else {
                        fa2Var.f();
                    }
                }
                if (i2 != 0 && (os5Var = oa2Var.S) != null) {
                    os5Var.a();
                    return;
                }
                return;
            case 24:
                ta2 ta2Var = (ta2) obj;
                ta2Var.d.q1(ta2Var, i2);
                ta2Var.f0();
                return;
            case 25:
                jb2 jb2Var = (jb2) obj;
                jb2Var.d.q1(jb2Var, i2);
                return;
            case 27:
                ((ai2) obj).c(true);
                return;
            case 28:
                ti2 ti2Var = (ti2) obj;
                if (ti2Var.v1.L0() + 10 >= ti2Var.p1.b()) {
                    ti2Var.G0();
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
