package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class xz5 extends bh9 {
    public final c06 c;

    public xz5(c06 c06Var) {
        this.c = c06Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int b = ci9Var.b();
        c06 c06Var = this.c;
        if (b == c06Var.q1) {
            if (c06Var.k1.admin_id != t9f.h(c06Var.a).n) {
                return true;
            }
            return false;
        } else if (b < c06Var.v1 || b >= c06Var.w1) {
            if (b >= c06Var.H1 && b < c06Var.I1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.L1;
    }

    @Override
    public final int d(int i) {
        c06 c06Var = this.c;
        if (i != c06Var.p1 && i != c06Var.G1 && i != c06Var.u1 && i != c06Var.n1) {
            if (i != c06Var.q1) {
                if (i < c06Var.H1 || i >= c06Var.I1) {
                    if (i < c06Var.v1 || i >= c06Var.w1) {
                        if (i != c06Var.r1 && i != c06Var.s1) {
                            if (i == c06Var.A1) {
                                return 3;
                            }
                            if (i == c06Var.B1) {
                                return 4;
                            }
                            if (i == c06Var.C1) {
                                return 5;
                            }
                            if (i != 0 && i != c06Var.D1 && i != c06Var.E1) {
                                if (i == c06Var.t1) {
                                    return 7;
                                }
                                if (i == c06Var.F1) {
                                    return 8;
                                }
                                if (i == c06Var.o1) {
                                    return 9;
                                }
                                return 0;
                            }
                            return 6;
                        }
                        return 2;
                    }
                    return 1;
                }
                return 1;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.ci9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz5.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        lp4 lp4Var;
        Context context = viewGroup.getContext();
        c06 c06Var = this.c;
        switch (i) {
            case 1:
                lp4Var = new a06(context);
                break;
            case 2:
                int i2 = yle.U6;
                View tmaVar = new tma(context, yle.v0(null, i2, false), 0);
                ane.h(i2, null, tmaVar);
                lp4Var = tmaVar;
                break;
            case 3:
                uz5 uz5Var = new uz5(this, context, c06Var.N1, c06Var, c06Var.a2);
                uz5Var.setDelegate(new wz5(this));
                uz5Var.setLayoutParams(new oh9(-1, -2));
                lp4Var = uz5Var;
                break;
            case 4:
                lp4Var = new b06(c06Var, context);
                break;
            case 5:
                lp4 lp4Var2 = new lp4(context, null);
                lp4Var2.setIsSingleCell(true);
                lp4Var2.setViewType(10);
                lp4Var2.x = false;
                lp4Var2.setPaddingLeft(nm.M(10.0f));
                lp4Var = lp4Var2;
                break;
            case 6:
                lp4Var = new h82(context, (byte) 11);
                break;
            case 7:
                lp4Var = new tma(context, (y69) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                ane.X(textView, yle.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, euh.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                lp4Var = frameLayout;
                break;
            case 9:
                lp4Var = new zz5(c06Var, context);
                break;
            default:
                lp4Var = new kd5(context, c06Var.K0);
                break;
        }
        return zt6.i(lp4Var, lp4Var, -1, -2);
    }
}
