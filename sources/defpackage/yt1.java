package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class yt1 extends lo9 {
    public boolean b;
    public final wx1 d;
    public float a = 0.0f;
    public final int c = cn.M(100.0f);

    public yt1(wx1 wx1Var) {
        this.d = wx1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        wx1 wx1Var = this.d;
        if (i == 0) {
            dg2 dg2Var = wx1Var.I2;
            if (dg2Var != null) {
                wx1Var.Cc(dg2Var, -1, wx1Var.J2, wx1Var.K2);
                wx1Var.I2 = null;
            }
            wx1Var.C3 = false;
            wx1Var.D3 = false;
            wx1Var.E3 = false;
            wx1Var.F3 = false;
            wx1Var.K7(true);
            wx1Var.L7(true);
            if (xwa.o() == 0) {
                int i2 = wx1.Xd;
                v28.e().k(v28.m1, 512);
            }
            v28.e().k(v28.o1, new Object[0]);
            wx1Var.E0.setOverScrollMode(0);
            wx1Var.C9.U();
            wx1Var.Vd(false);
            wx1Var.ab = false;
            return;
        }
        ss5 ss5Var = wx1Var.R1;
        if (ss5Var != null && ss5Var.c0) {
            ss5Var.f(true);
        }
        kp kpVar = wx1Var.p3;
        if (kpVar != null && kpVar.getVisibility() == 0 && wx1Var.d8()) {
            cn.x1(wx1Var.getParentActivity().getCurrentFocus());
        }
        wx1Var.gb();
        if (i == 2) {
            wx1Var.V4 = true;
            wx1Var.E3 = true;
        } else if (i == 1) {
            wx1Var.I2 = null;
            wx1Var.V4 = true;
            wx1Var.C3 = true;
            wx1Var.D3 = true;
            wx1Var.F3 = true;
            wx1Var.E3 = true;
        }
        if (xwa.o() == 0) {
            int i3 = wx1.Xd;
            v28.e().k(v28.l1, 512);
        }
        v28.e().k(v28.n1, new Object[0]);
        hi2 hi2Var = wx1Var.Ga;
        if (hi2Var != null && hi2Var.d()) {
            wx1Var.Ga.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        wx1 wx1Var = this.d;
        wx1Var.E0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = wx1Var.G0.K0();
        ma7 ma7Var = null;
        if (((i2 != 0 && wx1Var.ab && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && wx1Var.f5 != 0) {
            if (this.b && !wx1Var.g5) {
                if (!wx1Var.E0.Z1 && K0 != -1) {
                    int M0 = wx1Var.G0.M0();
                    qh7 qh7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = wx1Var.G0.m(M0);
                            if (lje.c(m)) {
                                qh7Var = lje.a(m);
                            }
                            if (qh7Var != null && wx1Var.f5 == qh7Var.i1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && qh7Var != null && qh7Var.i1() < wx1Var.f5) {
                        wx1Var.f5 = 0;
                    }
                }
            } else {
                wx1Var.f5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            wx1Var.g5 = false;
            if (!wx1Var.V4 && i2 != 0) {
                wx1Var.V4 = true;
            }
        }
        if (i2 != 0) {
            wx1Var.M7(true);
            if (wx1Var.C3 && !wx1Var.y3) {
                if (wx1Var.j8 != Integer.MAX_VALUE) {
                    wx1Var.lb();
                    wx1Var.Vd(false);
                }
                wx1Var.tc(true);
            }
        }
        if (wx1Var.X7() && i2 != 0 && wx1Var.D3 && !wx1Var.y3) {
            if (wx1Var.j8 != Integer.MAX_VALUE) {
                wx1Var.lb();
                wx1Var.Vd(false);
            }
            wx1Var.uc(true);
        }
        wx1Var.s5(true);
        if (K0 != -1) {
            wx1Var.H0.b();
            if (K0 == 0 && wx1Var.a7[0]) {
                if (i2 >= 0) {
                    wx1Var.L9 = false;
                    wx1Var.sd();
                }
            } else {
                ma7[] ma7VarArr = wx1Var.C1.e;
                if (1 < ma7VarArr.length) {
                    ma7Var = ma7VarArr[1];
                }
                if (ma7Var != null && ((ep0) ma7Var.c).f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i3 = this.c;
                if (i2 > 0) {
                    if (!z3) {
                        float f = this.a + i2;
                        this.a = f;
                        if (f > i3) {
                            this.a = 0.0f;
                            wx1Var.L9 = true;
                            wx1Var.sd();
                            wx1Var.D1 = true;
                        }
                    }
                } else if (wx1Var.D1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        wx1Var.L9 = false;
                        wx1Var.sd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        wx1Var.V7();
        wx1Var.C9.F();
        ArrayList arrayList = wx1Var.fb.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((v24) arrayList.get(i4)).c) {
                ((v24) arrayList.get(i4)).b -= i2;
            }
        }
        ll9 ll9Var = ll9.B;
        if (ll9Var != null) {
            ll9Var.r -= i2;
            if (i2 != 0) {
                ll9Var.u = true;
            }
        }
        wx1Var.A5(false);
        ss5 ss5Var = wx1Var.Q1;
        if (ss5Var != null) {
            if (ss5Var.c0) {
                ss5Var.f(true);
            } else if (!wx1Var.ed) {
                wx1Var.dd = System.currentTimeMillis();
                cn.r(new zr1(wx1Var, (byte) 7));
                cn.h3(new zr1(wx1Var, (byte) 7), 2000L);
            }
        }
        tv1 tv1Var = wx1Var.U1;
        if (tv1Var != null && tv1Var.c0) {
            tv1Var.f(true);
        }
        ss5 ss5Var2 = wx1Var.S1;
        if (ss5Var2 != null && ss5Var2.c0) {
            ss5Var2.f(true);
        } else {
            cn.r(new zr1(wx1Var, (byte) 8));
            cn.h3(new zr1(wx1Var, (byte) 8), 2000L);
        }
        ss5 ss5Var3 = wx1Var.T1;
        if (ss5Var3 != null) {
            ss5Var3.f(true);
        }
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            ju1Var.P0();
        }
        beb bebVar = wx1Var.Fd;
        if (bebVar != null) {
            bebVar.invalidate();
        }
        gy1 gy1Var = wx1Var.Zc;
        if (gy1Var != null && gy1Var.b > 0) {
            int childCount = gy1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = gy1Var.a.getChildAt(i5);
                if (childAt instanceof dg2) {
                    z2 = gy1Var.a(((dg2) childAt).getMessageObject());
                } else if (childAt instanceof do1) {
                    z2 = gy1Var.a(((do1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            gy1Var.b(0, 0L);
        }
    }
}
