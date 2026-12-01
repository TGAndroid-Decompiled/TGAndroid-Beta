package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class yv5 extends sb9 {
    public final dw5 c;

    public yv5(dw5 dw5Var) {
        this.c = dw5Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        dw5 dw5Var = this.c;
        if (b == dw5Var.n1) {
            if (dw5Var.h1.admin_id != bgc.h(dw5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < dw5Var.s1 || b >= dw5Var.t1) {
            if (b >= dw5Var.E1 && b < dw5Var.F1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.I1;
    }

    @Override
    public final int d(int i) {
        dw5 dw5Var = this.c;
        if (i != dw5Var.m1 && i != dw5Var.D1 && i != dw5Var.r1 && i != dw5Var.k1) {
            if (i != dw5Var.n1) {
                if (i < dw5Var.E1 || i >= dw5Var.F1) {
                    if (i < dw5Var.s1 || i >= dw5Var.t1) {
                        if (i != dw5Var.o1 && i != dw5Var.p1) {
                            if (i == dw5Var.x1) {
                                return 3;
                            }
                            if (i == dw5Var.y1) {
                                return 4;
                            }
                            if (i == dw5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != dw5Var.A1 && i != dw5Var.B1) {
                                if (i == dw5Var.q1) {
                                    return 7;
                                }
                                if (i == dw5Var.C1) {
                                    return 8;
                                }
                                if (i == dw5Var.l1) {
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
    public final void t(defpackage.yc9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv5.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm4 sm4Var;
        tv5 tv5Var;
        Context context = viewGroup.getContext();
        dw5 dw5Var = this.c;
        switch (i) {
            case 1:
                tv5Var = new bw5(context);
                break;
            case 2:
                int i2 = ctb.a7;
                View ohaVar = new oha(context, ctb.w0(null, i2, false), 0);
                aub.h(i2, null, ohaVar);
                tv5Var = ohaVar;
                break;
            case 3:
                tv5 tv5Var2 = new tv5(this, context, dw5Var.K1, dw5Var, dw5Var.X1);
                tv5Var2.setDelegate(new xv5(this));
                tv5Var2.setLayoutParams(new kc9(-1, -2));
                tv5Var = tv5Var2;
                break;
            case 4:
                tv5Var = new cw5(dw5Var, context);
                break;
            case 5:
                sm4 sm4Var2 = new sm4(context, null);
                sm4Var2.setIsSingleCell(true);
                sm4Var2.setViewType(10);
                sm4Var2.x = false;
                sm4Var2.setPaddingLeft(gl.M(10.0f));
                sm4Var = sm4Var2;
                tv5Var = sm4Var;
                break;
            case 6:
                sm4Var = new u72(context, (byte) 10);
                tv5Var = sm4Var;
                break;
            case 7:
                tv5Var = new oha(context, (mm9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                aub.X(textView, ctb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, uxe.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                tv5Var = frameLayout;
                break;
            case 9:
                tv5Var = new aw5(dw5Var, context);
                break;
            default:
                tv5Var = new n85(context, dw5Var.H0);
                break;
        }
        return sw6.h(tv5Var, tv5Var, -1, -2);
    }
}
