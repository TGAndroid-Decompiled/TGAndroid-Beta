package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class zq2 extends si9 {
    public final byte a;
    public final Object b;

    public zq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        View view;
        View view2;
        View m;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                er2 er2Var = (er2) obj;
                if (i == 0) {
                    er2Var.e = !er2Var.d.canScrollVertically(-1);
                    er2Var.d.canScrollVertically(1);
                    return;
                }
                return;
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            case 22:
            case 25:
            case 27:
            case 28:
            case 29:
            default:
                return;
            case 3:
                if (i == 1) {
                    bm.x1(((y03) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                qz3 qz3Var = (qz3) obj;
                if (i == 0 && qz3Var.n >= 0.0f && !qz3Var.b.canScrollVertically(-1)) {
                    qz3Var.n = -1.0f;
                    return;
                }
                return;
            case 10:
                n14 n14Var = (n14) obj;
                if (i == 1) {
                    z2 = true;
                }
                n14Var.d0 = z2;
                if (i != 0) {
                    n14Var.b0 = System.currentTimeMillis() - n14.g0;
                }
                n14Var.invalidate();
                return;
            case 15:
                if (i == 0) {
                    e35 e35Var = (e35) obj;
                    if (e35Var.i2) {
                        e35Var.i2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((x45) obj).g++;
                return;
            case 17:
                s75 s75Var = (s75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + s75Var.q0().getBottom();
                    int i2 = (s75Var.w > 0.5f ? 1 : (s75Var.w == 0.5f ? 0 : -1));
                    bi9 bi9Var = s75Var.c;
                    if (i2 > 0) {
                        bi9Var.C0(0, s75Var.r - M, null);
                        return;
                    }
                    if (bi9Var.getLayoutManager() != null) {
                        view = s75Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (s75Var.r0() + view.getTop() < 0.0f) {
                            s75Var.c.C0(0, Math.round(s75Var.r0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bj5 bj5Var = (bj5) obj;
                if (i == 0) {
                    float f = bj5Var.B0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = bj5.o1(bj5Var).getBottom();
                        ni9 layoutManager = bj5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            bj5Var.N.C0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (bj5Var.N.getLayoutManager() != null) {
                            view2 = bj5Var.N.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            bj5Var.N.C0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 19:
                pj5 pj5Var = (pj5) obj;
                if (i == 1) {
                    pj5Var.f.r.m();
                    bm.x1(pj5Var.f.r);
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    bm.x1(((uj5) obj).c);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    bm.x1(((kk5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 23:
                gz5 gz5Var = (gz5) obj;
                if (i == 1 && gz5.Z(gz5Var).N) {
                    bm.x1(gz5.a0(gz5Var).getSearchField());
                    return;
                }
                return;
            case 24:
                if (i == 1) {
                    bm.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 26:
                k97 k97Var = (k97) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                k97Var.f3 = z;
                if (i == 1) {
                    z2 = true;
                }
                k97Var.g3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        uz3 uz3Var;
        int i3;
        uz3 uz3Var2;
        fj4 fj4Var;
        nw3 nw3Var;
        int i4;
        wt3 wt3Var;
        int M0;
        String str;
        TLRPC.User user;
        String str2;
        byte b = this.a;
        int i5 = -1;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        boolean z2 = false;
        int i8 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                gr2 gr2Var = (gr2) obj;
                if (gr2Var.w1.J1) {
                    bm.x1(gr2Var.u1.r);
                    return;
                }
                return;
            case 1:
                gr2 gr2Var2 = ((er2) obj).f;
                int i9 = gr2.L1;
                gr2Var2.b.invalidate();
                return;
            case 2:
                ar2 ar2Var = (ar2) obj;
                ar2Var.n.C1.b(ar2Var.d);
                return;
            case 3:
            case 20:
            case 21:
            case 23:
            case 24:
            default:
                return;
            case 4:
                ((f13) obj).V0();
                return;
            case 5:
                wh3 wh3Var = (wh3) obj;
                mz0 mz0Var = wh3Var.p1;
                if (mz0Var != null) {
                    vs7 vs7Var = mz0Var.W;
                    if (vs7Var != null && vs7Var.getTop() == mz0Var.b0) {
                        z = true;
                    }
                    wh3Var.r1 = !z;
                    mz0Var.invalidate();
                    return;
                }
                return;
            case 6:
                cl3 cl3Var = (cl3) obj;
                cl3Var.invalidate();
                cl3Var.c();
                in5 in5Var = cl3Var.K;
                if (in5Var != null) {
                    in5Var.f(true);
                    return;
                }
                return;
            case 7:
                jz3 jz3Var = (jz3) obj;
                hz3 hz3Var = jz3Var.c;
                b04 b04Var = jz3Var.r;
                int i10 = b04.y1;
                b04Var.b.invalidate();
                if (b04Var.d && jz3Var.b.J1 && (uz3Var = jz3Var.d) != null && uz3Var.e != null) {
                    b04Var.C0();
                }
                if (jz3Var.e.L0() + 7 >= hz3Var.b() - 1) {
                    hz3Var.F();
                    return;
                }
                return;
            case 8:
                qz3 qz3Var = (qz3) obj;
                pz3 pz3Var = qz3Var.c;
                fz3 fz3Var = qz3Var.b;
                b04 b04Var2 = qz3Var.s;
                int i11 = b04.y1;
                b04Var2.b.invalidate();
                if (qz3Var.n < 0.0f) {
                    i3 = qz3Var.d.H0();
                } else {
                    while (true) {
                        if (i8 < fz3Var.getChildCount()) {
                            View childAt = fz3Var.getChildAt(i8);
                            if (childAt.getY() + childAt.getHeight() > qz3Var.n + fz3Var.getPaddingTop()) {
                                fz3Var.getClass();
                                i3 = RecyclerView.U(childAt);
                            } else {
                                i8++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 == -1) {
                        return;
                    }
                }
                int size = pz3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = pz3Var.E.keyAt(size);
                        int valueAt = pz3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    qz3Var.e.j(i5, true);
                }
                if (b04Var2.d && fz3Var.J1 && (uz3Var2 = qz3Var.f) != null && uz3Var2.e != null) {
                    b04Var2.C0();
                    return;
                }
                return;
            case 9:
                l14 l14Var = (l14) obj;
                d14 d14Var = l14Var.l1;
                if (d14Var != null && l14Var.m1.J1 && d14Var.s) {
                    d14Var.s = false;
                    d14Var.invalidate();
                    return;
                }
                return;
            case 10:
                n14 n14Var = (n14) obj;
                if (i2 != 0) {
                    n14Var.b0 = System.currentTimeMillis() - n14.g0;
                    n14Var.invalidate();
                    return;
                }
                return;
            case 11:
                kj4 kj4Var = (kj4) obj;
                if (kj4Var.a.J1 && (fj4Var = kj4Var.L) != null && (nw3Var = fj4Var.b) != null) {
                    if (nw3Var.e) {
                        nw3Var.m(true);
                        return;
                    } else {
                        nw3Var.l();
                        return;
                    }
                }
                return;
            case 12:
                ck4 ck4Var = (ck4) obj;
                ck4Var.G.invalidate();
                ck4Var.invalidate();
                return;
            case 13:
                ((yk4) obj).B0();
                return;
            case 14:
                ((i15) obj).H0();
                return;
            case 15:
                e35 e35Var = (e35) obj;
                e35Var.g1();
                if (e35Var.j1.J1 && !e35Var.i2) {
                    bm.x1(e35Var.b);
                    return;
                }
                return;
            case 16:
                ((x45) obj).h(i, i2);
                return;
            case 17:
                ((s75) obj).s.invalidate();
                return;
            case 18:
                bj5 bj5Var = (bj5) obj;
                yi1 yi1Var = bj5Var.A0;
                if (yi1Var == null) {
                    yi1Var = (yi1) bj5Var.D0(bj5Var.a0);
                    bj5Var.A0 = yi1Var;
                }
                int measuredHeight = yi1Var.getMeasuredHeight() - bj5.n1(bj5Var).getMeasuredHeight();
                float top = bj5Var.A0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                bj5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(bj5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                bj5Var.A0.b.setAlpha(bm.V1(1.0f, 0.0f, min));
                bj5Var.A0.f.setAlpha(bm.V1(1.0f, 0.0f, min));
                bj5Var.A0.c.setAlpha(bm.V1(0.0f, 1.0f, min2));
                int i12 = (bj5Var.B0 > 1.0f ? 1 : (bj5Var.B0 == 1.0f ? 0 : -1));
                yi1 yi1Var2 = bj5Var.A0;
                if (i12 >= 0) {
                    yi1Var2.setTranslationY(top - f);
                    return;
                } else {
                    yi1Var2.setTranslationY(0.0f);
                    return;
                }
            case 19:
                pj5 pj5Var = (pj5) obj;
                int K0 = pj5Var.r.K0();
                View childAt2 = pj5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((mn0) pj5Var.e.c).a((K0 != 0 || i4 < pj5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (wt3Var = pj5Var.q0) != null) {
                    wt3Var.f(i, i2);
                    pj5Var.g0();
                    return;
                }
                return;
            case 22:
                ln5 ln5Var = (ln5) obj;
                if (ln5Var.a.J1) {
                    bm.x1(ln5Var.fragmentView);
                    return;
                }
                return;
            case 25:
                cc6 cc6Var = (cc6) recyclerView.getLayoutManager();
                p87 p87Var = (p87) obj;
                g87 g87Var = p87Var.C;
                if (p87Var.x && !p87Var.w && cc6Var != null) {
                    if (p87Var.f.b() - cc6Var.M0() < 10) {
                        bm.r(g87Var);
                        bm.g3(g87Var);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                k97 k97Var = (k97) obj;
                ni9 layoutManager = k97Var.getLayoutManager();
                l97 l97Var = k97Var.j3;
                e97 e97Var = l97Var.d;
                if (layoutManager == e97Var) {
                    M0 = e97Var.M0();
                } else {
                    M0 = l97Var.c.M0();
                }
                if (M0 != -1) {
                    i7 = M0;
                }
                if (i7 > 0) {
                    b97 b97Var = l97Var.f;
                    if (M0 > b97Var.N0 - 5 && b97Var.v0 == 0 && (str = b97Var.t0) != null && str.length() != 0 && (user = b97Var.x0) != null && (str2 = b97Var.s0) != null) {
                        b97Var.T(true, user, str2, b97Var.t0);
                    }
                }
                k97Var.canScrollVertically(1);
                l97Var.n(!k97Var.canScrollVertically(-1));
                l97Var.b();
                return;
            case 27:
                bd7 bd7Var = (bd7) obj;
                ha1 ha1Var = bd7Var.b;
                cv cvVar = bd7Var.f;
                for (int i13 = 0; i13 < cvVar.getChildCount(); i13++) {
                    View childAt3 = cvVar.getChildAt(i13);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).N3(ha1Var.getMeasuredWidth(), ha1Var.getBackgroundSizeY());
                    }
                }
                vc7 vc7Var = bd7Var.e;
                if (vc7Var != null) {
                    vc7Var.v();
                    return;
                }
                return;
            case 28:
                ((fe7) obj).K.invalidate();
                return;
            case 29:
                pe7 pe7Var = (pe7) obj;
                int K02 = pe7Var.h.K0();
                if (K02 != -1) {
                    i6 = Math.abs(pe7Var.h.M0() - K02) + 1;
                }
                int b2 = recyclerView.getAdapter().b();
                if (i6 > 0 && !pe7Var.W && !pe7Var.F && !pe7Var.y.isEmpty() && K02 + i6 >= b2 - 5 && pe7Var.E) {
                    pe7Var.h0();
                    return;
                }
                return;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
