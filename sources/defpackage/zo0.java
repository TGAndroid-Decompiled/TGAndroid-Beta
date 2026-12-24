package defpackage;

import android.view.View;
public final class zo0 implements bk, qya, fa2, v64 {
    public final hp0 a;

    public zo0(hp0 hp0Var) {
        this.a = hp0Var;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        hp0 hp0Var = this.a;
        hp0Var.d2 = i * 1000;
        hp0Var.b1(false, true);
    }

    @Override
    public final void l(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        hp0 hp0Var = this.a;
        int i3 = hp0Var.Y1;
        int i4 = wo0.w;
        if (i3 == 2) {
            hp0Var.e2 = i;
        } else {
            hp0Var.f2 = i;
        }
        hp0Var.h2.a.c(hp0Var.W0(), true);
        if (hp0Var.Y1 == 3) {
            hp0Var.b1(true, true);
        } else {
            hp0Var.b1(false, false);
        }
        rn0 rn0Var = hp0Var.X1;
        int W0 = hp0Var.W0();
        for (int i5 = 0; i5 < rn0Var.f.getChildCount(); i5++) {
            View childAt = rn0Var.f.getChildAt(i5);
            if (childAt instanceof hrb) {
                jo joVar = ((hrb) childAt).r;
                if (W0 <= 0) {
                    G = "";
                } else {
                    G = wi6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                }
                joVar.a();
                joVar.c(G, true, true);
            }
            if (childAt instanceof ga2) {
                ga2 ga2Var = (ga2) childAt;
                int F = rn0Var.F(ga2Var.getChat());
                boolean V = bf2.V(ga2Var.x);
                if (ga2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = wi6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751346;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = wi6.M0(i2, null);
                    }
                    ga2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    ga2Var.setSubtitle(wi6.G(W0, str, new Object[0]));
                }
            }
        }
        rn0Var.g(8);
        rn0Var.m(rn0Var.e.size() - 12, 12);
    }

    @Override
    public final void p() {
    }
}
