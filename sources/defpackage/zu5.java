package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class zu5 extends qa9 {
    public final ev5 c;

    public zu5(ev5 ev5Var) {
        this.c = ev5Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        ev5 ev5Var = this.c;
        if (b == ev5Var.r1) {
            if (ev5Var.l1.admin_id != wec.h(ev5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < ev5Var.w1 || b >= ev5Var.x1) {
            if (b >= ev5Var.I1 && b < ev5Var.J1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.M1;
    }

    @Override
    public final int d(int i) {
        ev5 ev5Var = this.c;
        if (i != ev5Var.q1 && i != ev5Var.H1 && i != ev5Var.v1 && i != ev5Var.o1) {
            if (i != ev5Var.r1) {
                if (i < ev5Var.I1 || i >= ev5Var.J1) {
                    if (i < ev5Var.w1 || i >= ev5Var.x1) {
                        if (i != ev5Var.s1 && i != ev5Var.t1) {
                            if (i == ev5Var.B1) {
                                return 3;
                            }
                            if (i == ev5Var.C1) {
                                return 4;
                            }
                            if (i == ev5Var.D1) {
                                return 5;
                            }
                            if (i != 0 && i != ev5Var.E1 && i != ev5Var.F1) {
                                if (i == ev5Var.u1) {
                                    return 7;
                                }
                                if (i == ev5Var.G1) {
                                    return 8;
                                }
                                if (i == ev5Var.p1) {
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
    public final void t(defpackage.ub9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu5.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul4 ul4Var;
        vu5 vu5Var;
        Context context = viewGroup.getContext();
        ev5 ev5Var = this.c;
        switch (i) {
            case 1:
                vu5Var = new cv5(context);
                break;
            case 2:
                int i2 = xrb.a7;
                View kgaVar = new kga(context, xrb.w0(null, i2, false), 0);
                vsb.h(i2, null, kgaVar);
                vu5Var = kgaVar;
                break;
            case 3:
                vu5 vu5Var2 = new vu5(this, context, ev5Var.O1, ev5Var, ev5Var.b2);
                vu5Var2.setDelegate(new yu5(this));
                vu5Var2.setLayoutParams(new gb9(-1, -2));
                vu5Var = vu5Var2;
                break;
            case 4:
                vu5Var = new dv5(ev5Var, context);
                break;
            case 5:
                ul4 ul4Var2 = new ul4(context, null);
                ul4Var2.setIsSingleCell(true);
                ul4Var2.setViewType(10);
                ul4Var2.x = false;
                ul4Var2.setPaddingLeft(hl.M(10.0f));
                ul4Var = ul4Var2;
                vu5Var = ul4Var;
                break;
            case 6:
                ul4Var = new a72(context, (byte) 10);
                vu5Var = ul4Var;
                break;
            case 7:
                vu5Var = new kga(context, (jl9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                vsb.X(textView, xrb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, rwe.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                vu5Var = frameLayout;
                break;
            case 9:
                vu5Var = new bv5(ev5Var, context);
                break;
            default:
                vu5Var = new p75(context, ev5Var.J0);
                break;
        }
        return uv6.h(vu5Var, vu5Var, -1, -2);
    }
}
