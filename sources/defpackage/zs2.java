package defpackage;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
public final class zs2 extends lo9 {
    public final byte a;
    public final Object b;

    public zs2(Object obj, byte b) {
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
            case 2:
                mt2 mt2Var = (mt2) obj;
                if (i == 0) {
                    mt2Var.e = !mt2Var.d.canScrollVertically(-1);
                    mt2Var.d.canScrollVertically(1);
                    return;
                }
                return;
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
            case 23:
            case 26:
            default:
                return;
            case 4:
                if (i == 1) {
                    cn.x1(((g33) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
                q34 q34Var = (q34) obj;
                if (i == 0 && q34Var.n >= 0.0f && !q34Var.b.canScrollVertically(-1)) {
                    q34Var.n = -1.0f;
                    return;
                }
                return;
            case 11:
                o54 o54Var = (o54) obj;
                if (i == 1) {
                    z2 = true;
                }
                o54Var.g0 = z2;
                if (i != 0) {
                    o54Var.e0 = System.currentTimeMillis() - o54.j0;
                }
                o54Var.invalidate();
                return;
            case 16:
                if (i == 0) {
                    e85 e85Var = (e85) obj;
                    if (e85Var.l2) {
                        e85Var.l2 = false;
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((ia5) obj).g++;
                return;
            case 18:
                ed5 ed5Var = (ed5) obj;
                if (i == 0) {
                    int M = cn.M(16.0f) + ed5Var.x0().getBottom();
                    int i2 = (ed5Var.w > 0.5f ? 1 : (ed5Var.w == 0.5f ? 0 : -1));
                    un9 un9Var = ed5Var.c;
                    if (i2 > 0) {
                        un9Var.C0(0, ed5Var.r - M, null);
                        return;
                    }
                    if (un9Var.getLayoutManager() != null) {
                        view = ed5Var.c.getLayoutManager().m(0);
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        if (ed5Var.y0() + view.getTop() < 0.0f) {
                            ed5Var.c.C0(0, Math.round(ed5Var.y0() + view.getTop()), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 19:
                mo5 mo5Var = (mo5) obj;
                if (i == 0) {
                    float f = mo5Var.E0;
                    if (f >= 0.5f && f < 1.0f) {
                        int bottom = mo5.v1(mo5Var).getBottom();
                        go9 layoutManager = mo5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            mo5Var.Q.C0(0, m.getBottom() - bottom, null);
                            return;
                        }
                        return;
                    } else if (f < 0.5f) {
                        if (mo5Var.Q.getLayoutManager() != null) {
                            view2 = mo5Var.Q.getLayoutManager().m(0);
                        } else {
                            view2 = null;
                        }
                        if (view2 != null && view2.getTop() < 0) {
                            mo5Var.Q.C0(0, view2.getTop(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 20:
                ap5 ap5Var = (ap5) obj;
                if (i == 1) {
                    ap5Var.f.r.m();
                    cn.x1(ap5Var.f.r);
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    cn.x1(((fp5) obj).c);
                    return;
                }
                return;
            case 22:
                if (i == 1) {
                    cn.x1(((up5) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 24:
                d56 d56Var = (d56) obj;
                if (i == 1 && d56.g0(d56Var).Q) {
                    cn.x1(d56.h0(d56Var).getSearchField());
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    cn.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 27:
                we7 we7Var = (we7) obj;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                we7Var.i3 = z;
                if (i == 1) {
                    z2 = true;
                }
                we7Var.j3 = z2;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        u34 u34Var;
        int i3;
        u34 u34Var2;
        zn4 zn4Var;
        f04 f04Var;
        int i4;
        ox3 ox3Var;
        int M0;
        String str;
        TLRPC.User user;
        String str2;
        byte b = this.a;
        int i5 = -1;
        boolean z = false;
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                at2 at2Var = (at2) obj;
                at2Var.w.b(at2Var.d);
                return;
            case 1:
                ot2 ot2Var = (ot2) obj;
                if (ot2Var.z1.M1) {
                    cn.x1(ot2Var.x1.r);
                    return;
                }
                return;
            case 2:
                ot2 ot2Var2 = ((mt2) obj).f;
                int i8 = ot2.O1;
                ot2Var2.b.invalidate();
                return;
            case 3:
                it2 it2Var = (it2) obj;
                it2Var.n.F1.b(it2Var.d);
                return;
            case 4:
            case 21:
            case 22:
            case 24:
            case 25:
            default:
                return;
            case 5:
                ((n33) obj).V0();
                return;
            case 6:
                pl3 pl3Var = (pl3) obj;
                d11 d11Var = pl3Var.s1;
                if (d11Var != null) {
                    ty7 ty7Var = d11Var.c0;
                    if (ty7Var != null && ty7Var.getTop() == d11Var.e0) {
                        z = true;
                    }
                    pl3Var.u1 = !z;
                    d11Var.invalidate();
                    return;
                }
                return;
            case 7:
                to3 to3Var = (to3) obj;
                to3Var.invalidate();
                to3Var.c();
                ss5 ss5Var = to3Var.N;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    return;
                }
                return;
            case 8:
                k34 k34Var = (k34) obj;
                i34 i34Var = k34Var.c;
                b44 b44Var = k34Var.r;
                int i9 = b44.B1;
                b44Var.b.invalidate();
                if (b44Var.d && k34Var.b.M1 && (u34Var = k34Var.d) != null && u34Var.e != null) {
                    b44Var.C0();
                }
                if (k34Var.e.L0() + 7 >= i34Var.b() - 1) {
                    i34Var.F();
                    return;
                }
                return;
            case 9:
                q34 q34Var = (q34) obj;
                p34 p34Var = q34Var.c;
                f34 f34Var = q34Var.b;
                b44 b44Var2 = q34Var.s;
                int i10 = b44.B1;
                b44Var2.b.invalidate();
                if (q34Var.n < 0.0f) {
                    i3 = q34Var.d.H0();
                } else {
                    while (true) {
                        if (i7 < f34Var.getChildCount()) {
                            View childAt = f34Var.getChildAt(i7);
                            if (childAt.getY() + childAt.getHeight() > q34Var.n + f34Var.getPaddingTop()) {
                                f34Var.getClass();
                                i3 = RecyclerView.U(childAt);
                            } else {
                                i7++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 == -1) {
                        return;
                    }
                }
                int size = p34Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = p34Var.H.keyAt(size);
                        int valueAt = p34Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i5 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i5 >= 0) {
                    q34Var.e.j(i5, true);
                }
                if (b44Var2.d && f34Var.M1 && (u34Var2 = q34Var.f) != null && u34Var2.e != null) {
                    b44Var2.C0();
                    return;
                }
                return;
            case 10:
                m54 m54Var = (m54) obj;
                e54 e54Var = m54Var.o1;
                if (e54Var != null && m54Var.p1.M1 && e54Var.s) {
                    e54Var.s = false;
                    e54Var.invalidate();
                    return;
                }
                return;
            case 11:
                o54 o54Var = (o54) obj;
                if (i2 != 0) {
                    o54Var.e0 = System.currentTimeMillis() - o54.j0;
                    o54Var.invalidate();
                    return;
                }
                return;
            case 12:
                eo4 eo4Var = (eo4) obj;
                if (eo4Var.a.M1 && (zn4Var = eo4Var.O) != null && (f04Var = zn4Var.b) != null) {
                    if (f04Var.e) {
                        f04Var.m(true);
                        return;
                    } else {
                        f04Var.l();
                        return;
                    }
                }
                return;
            case 13:
                ap4 ap4Var = (ap4) obj;
                ap4Var.J.invalidate();
                ap4Var.invalidate();
                return;
            case 14:
                ((xp4) obj).B0();
                return;
            case 15:
                ((g65) obj).I0();
                return;
            case 16:
                e85 e85Var = (e85) obj;
                e85Var.g1();
                if (e85Var.m1.M1 && !e85Var.l2) {
                    cn.x1(e85Var.b);
                    return;
                }
                return;
            case 17:
                ((ia5) obj).h(i, i2);
                return;
            case 18:
                ((ed5) obj).s.invalidate();
                return;
            case 19:
                mo5 mo5Var = (mo5) obj;
                rk1 rk1Var = mo5Var.D0;
                if (rk1Var == null) {
                    rk1Var = (rk1) mo5Var.K0(mo5Var.d0);
                    mo5Var.D0 = rk1Var;
                }
                int measuredHeight = rk1Var.getMeasuredHeight() - mo5.u1(mo5Var).getMeasuredHeight();
                float top = mo5Var.D0.getTop() * (-1);
                float f = measuredHeight;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                mo5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(mo5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                mo5Var.D0.b.setAlpha(cn.V1(1.0f, 0.0f, min));
                mo5Var.D0.f.setAlpha(cn.V1(1.0f, 0.0f, min));
                mo5Var.D0.c.setAlpha(cn.V1(0.0f, 1.0f, min2));
                int i11 = (mo5Var.E0 > 1.0f ? 1 : (mo5Var.E0 == 1.0f ? 0 : -1));
                rk1 rk1Var2 = mo5Var.D0;
                if (i11 >= 0) {
                    rk1Var2.setTranslationY(top - f);
                    return;
                } else {
                    rk1Var2.setTranslationY(0.0f);
                    return;
                }
            case 20:
                ap5 ap5Var = (ap5) obj;
                int K0 = ap5Var.r.K0();
                View childAt2 = ap5Var.n.getChildAt(0);
                if (childAt2 != null) {
                    i4 = childAt2.getTop();
                } else {
                    i4 = 0;
                }
                ((ep0) ap5Var.e.c).a((K0 != 0 || i4 < ap5Var.n.getPaddingTop()) ? true : true, true);
                if (Build.VERSION.SDK_INT >= 31 && (ox3Var = ap5Var.t0) != null) {
                    ox3Var.f(i, i2);
                    ap5Var.n0();
                    return;
                }
                return;
            case 23:
                vs5 vs5Var = (vs5) obj;
                if (vs5Var.a.M1) {
                    cn.x1(vs5Var.fragmentView);
                    return;
                }
                return;
            case 26:
                bi6 bi6Var = (bi6) recyclerView.getLayoutManager();
                be7 be7Var = (be7) obj;
                rd7 rd7Var = be7Var.C;
                if (be7Var.x && !be7Var.w && bi6Var != null) {
                    if (be7Var.f.b() - bi6Var.M0() < 10) {
                        cn.r(rd7Var);
                        cn.g3(rd7Var);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                we7 we7Var = (we7) obj;
                go9 layoutManager = we7Var.getLayoutManager();
                xe7 xe7Var = we7Var.m3;
                qe7 qe7Var = xe7Var.d;
                if (layoutManager == qe7Var) {
                    M0 = qe7Var.M0();
                } else {
                    M0 = xe7Var.c.M0();
                }
                if (M0 != -1) {
                    i6 = M0;
                }
                if (i6 > 0) {
                    ne7 ne7Var = xe7Var.f;
                    if (M0 > ne7Var.Q0 - 5 && ne7Var.y0 == 0 && (str = ne7Var.w0) != null && str.length() != 0 && (user = ne7Var.A0) != null && (str2 = ne7Var.v0) != null) {
                        ne7Var.T(true, user, str2, ne7Var.w0);
                    }
                }
                we7Var.canScrollVertically(1);
                xe7Var.n(!we7Var.canScrollVertically(-1));
                xe7Var.b();
                return;
            case 28:
                mi7 mi7Var = (mi7) obj;
                yb1 yb1Var = mi7Var.b;
                ew ewVar = mi7Var.f;
                for (int i12 = 0; i12 < ewVar.getChildCount(); i12++) {
                    View childAt3 = ewVar.getChildAt(i12);
                    if (childAt3 instanceof dg2) {
                        ((dg2) childAt3).O3(yb1Var.getMeasuredWidth(), yb1Var.getBackgroundSizeY());
                    }
                }
                gi7 gi7Var = mi7Var.e;
                if (gi7Var != null) {
                    gi7Var.v();
                    return;
                }
                return;
            case 29:
                ((qj7) obj).N.invalidate();
                return;
        }
    }
}
